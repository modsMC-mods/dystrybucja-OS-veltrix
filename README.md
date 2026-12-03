# Dystrybucja OS Veltrix

`NovaraOS.java` is a standalone Java Swing desktop demo. It opens on a locked login screen; demo password: `maslo123`.

## Requirements

Install a JDK (Java Development Kit) 8 or newer and make both `java` and `javac` available on `PATH`. No third-party Java libraries are required.

## Run

- **Windows:** double-click `run.bat` or run it from Command Prompt.
- **Linux/macOS:** run `chmod +x run.sh` once, then `./run.sh`.
- **Manual:** `javac -encoding UTF-8 NovaraOS.java` followed by `java NovaraOS`.

The launch scripts compile into the ignored `build/` directory. They also apply a small Swing API compatibility correction to the build copy (`moveToFront` is called on the desktop pane); the tracked `NovaraOS.java` remains unchanged.

## Included

- Demo login and personalized `Witaj, {user}!` welcome after successful login.
- Same demo password required again after locking the desktop.
- Animated login, cursor-following glow, desktop, Start menu, taskbar, and internal windows.
- File manager, restricted local-command terminal, system monitor, notes, in-memory vault, calculator, clipboard, settings, and local diagnostics.

This is a user-space desktop application, not an operating-system replacement. The hard-coded demo password is not production authentication and should not be reused for a real account.
