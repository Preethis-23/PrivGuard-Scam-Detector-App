import requests, time, json
url = "https://webhook.site/ea3d84e8-bbf6-4c4a-99b5-52412ca668ed"
data = {
    "type": "contacts_test",
    "app_package": "com.example.testapp",
    "device": "test-device-1",
    "timestamp": int(time.time()*1000),
    "payload": [
        {"name": "Alice Tester", "phone": "+911234567890"},
        {"name": "Bob Tester", "phone": "+919876543210"}
    ]
}
r = requests.post(url, json=data, timeout=10)
print("status:", r.status_code)
print("response:", r.text)
