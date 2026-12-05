#!/usr/bin/env python3
"""One-time set-up for Episode 37 on the Android emulator: a screen-lock PIN and one enrolled fingerprint.
Uses only adb (run it before Appium starts). On your own emulator you can do the same by hand:
Settings > Security > Fingerprint, then "adb -e emu finger touch 1" each time it asks for a touch."""
import re, subprocess, sys, time

def adb(*a, out=False):
    r = subprocess.run(["adb", *a], capture_output=True, text=True)
    return r.stdout if out else r.returncode

def screen():
    return adb("exec-out", "uiautomator", "dump", "/dev/tty", out=True)

def tap_text(xml, pattern):
    for m in re.finditer(r'<node [^>]*?text="([^"]*)"[^>]*?bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"', xml):
        if re.fullmatch(pattern, m.group(1), re.I):
            x = (int(m.group(2)) + int(m.group(4))) // 2; y = (int(m.group(3)) + int(m.group(5))) // 2
            adb("shell", "input", "tap", str(x), str(y)); print("tap:", m.group(1)); return True
    return False

adb("shell", "locksettings", "set-pin", "1111")
adb("shell", "am", "start", "-a", "android.settings.FINGERPRINT_ENROLL")
for i in range(60):
    time.sleep(2)
    xml = screen()
    if re.search(r'Fingerprint added|text="Done"', xml):
        tap_text(xml, "Done"); print("Fingerprint enrolled"); sys.exit(0)
    if re.search(r'(Re-enter|Confirm|Enter) your (device )?PIN|password_entry|pin_entry', xml, re.I):
        adb("shell", "input", "text", "1111"); adb("shell", "input", "keyevent", "66"); print("PIN entered"); continue
    if tap_text(xml, r"I agree|Agree|More|Next|Start|Continue|Got it"):
        continue
    adb("-e", "emu", "finger", "touch", "1"); print("finger touch")
print("Could not finish the fingerprint set-up"); print(screen()[:3000]); sys.exit(1)
