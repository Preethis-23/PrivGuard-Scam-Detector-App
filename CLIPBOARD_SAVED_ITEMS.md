# 🔍 Clipboard Saved Items Testing Guide

## ⚠️ Important Android Limitation

**Android's ClipboardManager API does NOT provide programmatic access to saved/pinned clipboard items.**

### What IS Accessible:
✅ **Primary Clip** - The most recently copied text  
✅ **ClipDescription extras** - Metadata flags (isPersisted, isSensitive)  
✅ **Multiple items in a single clip** - If an app puts multiple items into one ClipData object

### What IS NOT Accessible:
❌ **Clipboard history** - Previous clipboard items  
❌ **Gboard/Keyboard saved items** - Stored in keyboard app's private database  
❌ **System clipboard manager pins** - Android 12+ clipboard UI pins  
❌ **Third-party clipboard manager data** - Stored separately

---

## 📱 How "Saved Clipboard" Actually Works

### Gboard (Google Keyboard)
- **Location:** Gboard app's private database
- **Access:** Only Gboard can read its own saved items
- **API:** No public API to query saved items
- **When accessible:** Only when user pastes from Gboard UI

### Samsung Keyboard
- **Location:** Samsung Keyboard's private storage
- **Access:** Requires Samsung-specific APIs (not publicly documented)
- **When accessible:** Only through Samsung Keyboard UI

### Android 12+ System Clipboard
- **Location:** System clipboard manager
- **Access:** UI-only, no programmatic API
- **Features:** Pin items, view history
- **Limitation:** Apps cannot read the history list

---

## 🧪 Current Implementation

Our leaky app now **attempts** to read saved items through:

1. **Primary ClipData** - Always checked first
2. **ClipDescription.extras** - Checks for persisted/sensitive flags
3. **Recursive Bundle extraction** - Digs through nested data structures
4. **Enhanced logging** - Shows exactly what Android provides

---

## 🎯 Testing Scenarios

### Scenario 1: Recently Copied Text (✅ Works)
1. Copy some text: "Test clipboard content"
2. Open Leaky Sample App
3. Tap "Read & Send Clipboard"
4. ✅ **Result:** Text is captured and transmitted

### Scenario 2: Multiple Clipboard Items (✅ Works if supported by app)
1. Use an app that creates ClipData with multiple items
2. Open Leaky Sample App
3. Tap "Read & Send Clipboard"
4. ✅ **Result:** All items in the ClipData are captured

### Scenario 3: Gboard Saved Item (❌ Limited)
1. Copy text: "First item"
2. Save it in Gboard (pin icon)
3. Copy different text: "Second item"  
4. Open Leaky Sample App
5. Tap "Read & Send Clipboard"
6. ❌ **Result:** Only "Second item" (primary clip) is captured
7. **Why:** Gboard's saved items are in Gboard's private database

### Scenario 4: Pasting from Gboard History (✅ Works)
1. Have multiple items saved in Gboard
2. Long-press in a text field → Select from Gboard clipboard
3. Paste an old item
4. Immediately open Leaky Sample App
5. Tap "Read & Send Clipboard"
6. ✅ **Result:** The pasted item (now primary clip) is captured

---

## 📊 What the Logs Show

### When you tap "Read & Send Clipboard", look for:

```
LeakyClipboard: === Starting clipboard read ===
LeakyClipboard: Primary clip: ClipData { ... }
LeakyClipboard: Description: ClipDescription { ... }
LeakyClipboard: Found extras, keys: [list of keys]
LeakyClipboard: Processing N items from primary clip
LeakyClipboard: Item 0: [text preview]
LeakyClipboard: Extras found X additional items
LeakyClipboard: Total extracted: N items
```

### Key Information:
- **itemCount** - How many items in the primary clip (usually 1)
- **extras keys** - What metadata is available
- **Persistent clip data** - If any saved data is in extras (rare)

---

## 🔄 Workaround for "Saved Items"

### Option 1: Monitor Clipboard Changes (✅ Implemented)
The **monitor app's AccessibilityService** already does this:
- Detects every clipboard change in real-time
- Stores fingerprints of all copied text
- Shows history of what was copied
- **This captures items when they're copied, not when they're "saved"**

### Option 2: User Action Required
For saved Gboard items:
1. User must **paste the saved item** somewhere
2. This makes it the primary clip
3. Then the leaky app can read it

### Option 3: Accessibility Service (Not Implemented)
Could monitor paste events:
- Watch for paste UI being opened
- Intercept paste actions
- Requires BIND_ACCESSIBILITY_SERVICE
- **Privacy concerns** - very invasive

---

## 🧪 Debug Your Device

Run this test to see what your device provides:

### Steps:
1. **Copy text:** "Test 123"
2. **Save it** in your keyboard (if supported)
3. **Copy different text:** "Test 456"
4. **Open Leaky Sample App**
5. **Start logcat monitoring:**
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" logcat -s LeakyClipboard:D
   ```
6. **Tap "Read & Send Clipboard"**
7. **Check logs** to see what Android provided

### Expected Output:
```
LeakyClipboard: === Starting clipboard read ===
LeakyClipboard: Primary clip: ClipData { text/plain {T:Test 456} }
LeakyClipboard: Description: ClipDescription { text/plain }
LeakyClipboard: Found extras, keys: []  <-- Usually empty!
LeakyClipboard: Processing 1 items from primary clip
LeakyClipboard: Item 0: Test 456
LeakyClipboard: Extras found 0 additional items  <-- Saved items NOT here
LeakyClipboard: Total extracted: 1 items
```

---

## 💡 Why This Matters

### What We CAN Detect:
✅ Apps reading the current clipboard  
✅ Apps copying sensitive data  
✅ Clipboard changes in real-time  
✅ Persistent/sensitive flags on clips

### What We CANNOT Detect:
❌ Which keyboard saved items exist  
❌ When user views keyboard clipboard history  
❌ Items pinned in Gboard/Samsung Keyboard  
❌ Clipboard manager app histories

---

## 🎯 Recommendation

### For Comprehensive Clipboard Monitoring:

**Current Approach (✅ Implemented):**
- Monitor app uses AccessibilityService
- Captures ALL clipboard changes as they happen
- Stores fingerprints of copied text
- Shows notifications when apps access clipboard

**This is MORE effective than trying to read saved items because:**
1. Captures data **when it's copied** (the leak point)
2. Works regardless of keyboard app
3. Real-time monitoring vs. snapshot
4. Complete history of clipboard activity

### For Testing "Saved Items":

**Simulate saved item usage:**
1. Copy multiple items over time
2. Monitor app captures each copy event
3. Saved items are now in monitor app's history
4. When user pastes old item, it becomes primary clip
5. Leaky app can then read it

---

## 📱 Device-Specific Behavior

### Google Pixel / Stock Android
- Gboard clipboard manager
- Saved items in Gboard database
- No programmatic access

### Samsung Devices
- Samsung Keyboard clipboard
- Saved items in Samsung database
- Proprietary APIs (undocumented)

### OnePlus / OxygenOS
- Gboard or custom keyboard
- Same limitations

### Xiaomi / MIUI
- MIUI Keyboard
- Custom clipboard manager
- Same limitations

---

## ✅ Current Status

**What's Working:**
- ✅ Reads primary clipboard (most recent copy)
- ✅ Reads multiple items if in single ClipData
- ✅ Checks extras for persisted/sensitive flags
- ✅ Recursive extraction from nested Bundles
- ✅ Comprehensive logging for debugging
- ✅ AccessibilityService monitors all clipboard changes
- ✅ Notifications when clipboard is accessed

**What's Limited by Android:**
- ⚠️ Cannot read keyboard app's saved item database
- ⚠️ Cannot read clipboard manager app histories
- ⚠️ Cannot access Android 12+ clipboard UI pins programmatically

---

## 🔧 Next Steps

### To test what YOUR device provides:

1. **Clear logcat:**
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" logcat -c
   ```

2. **Start monitoring:**
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" logcat -s LeakyClipboard:D
   ```

3. **Test sequence:**
   - Copy text A
   - Save in keyboard (if option exists)
   - Copy text B
   - Open Leaky Sample App
   - Tap "Read & Send Clipboard"

4. **Check logs** - Share the output to see what Android provided

### Expected Finding:
You'll likely see that **only the primary clip (text B) is accessible**, confirming the Android limitation.

---

## 🎓 Summary

**The "saved clipboard items" feature in keyboards is NOT accessible via Android's public APIs.**

Our implementation:
- ✅ Extracts everything Android allows
- ✅ Logs every attempt to help debug
- ✅ Monitors clipboard changes in real-time (better approach)
- ✅ Captures data at the leak point (when copied)

**For your use case:**
The AccessibilityService approach (already implemented) is actually **better** than trying to read saved items, because it captures data when it's copied, not when it's sitting in a saved list.

---

Would you like me to:
1. Test with your specific device to see what's accessible?
2. Implement alternative monitoring approaches?
3. Add a feature to simulate clipboard history in the monitor app?
