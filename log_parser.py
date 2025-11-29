import re
import json
import sys

# Regex patterns for PII (emails, phones, credit cards)
EMAIL_REGEX = re.compile(r'[a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\.[a-zA-Z0-9-.]+')
PHONE_REGEX = re.compile(r'\b(?:\+?(\d{1,3}))?[-. (]*(\d{3})?[-. )]*(\d{3})?[-. ]*(\d{4})\b')
CREDIT_CARD_REGEX = re.compile(r'\b(?:\d[ -]*?){13,16}\b')  # Simple; use more robust in prod

def parse_logs(log_file):
    suspicious_events = []
    with open(log_file, 'r') as f:
        for line in f:
            parts = line.strip().split(',')
            if len(parts) != 5:
                continue
            timestamp, event_type, details, hashed_pii, reason = parts

            # Check details for PII (app logs metadata, but if any text slips, detect)
            pii_found = []
            if EMAIL_REGEX.search(details):
                pii_found.append("Email")
            if PHONE_REGEX.search(details):
                pii_found.append("Phone")
            if CREDIT_CARD_REGEX.search(details):
                pii_found.append("Credit Card")

            if pii_found:
                suspicious_events.append({
                    "timestamp": timestamp,
                    "type": event_type,
                    "details": details,  # Still metadata; no raw PII assumed
                    "hashed_pii": hashed_pii,
                    "reason": reason + " | PII: " + ", ".join(pii_found)
                })

    return suspicious_events

if __name__ == "__main__":
    if len(sys.argv) < 2:
        print("Usage: python log_parser.py <log_file.csv>")
        sys.exit(1)

    log_file = sys.argv[1]
    events = parse_logs(log_file)
    print(json.dumps(events, indent=4))
    # Save to file: with open('suspicious.json', 'w') as f: json.dump(events, f)