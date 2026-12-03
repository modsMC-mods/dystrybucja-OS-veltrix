# Dystrybucja OS Veltrix

`NovaraOS.java` is a standalone Java Swing desktop demo with:

- locked login screen shown immediately at startup,
- demo password: `maslo123`,
- personalized `Witaj, {user}!` welcome after successful login,
- the same password required again after locking the desktop,
- animated login card, drifting particles and cursor-following hue glow,
- desktop, Start menu, taskbar and animated internal windows,
- file browser, local terminal built-ins, system monitor, notes, in-memory vault, calculator, clipboard, settings, and local diagnostics.

This is a user-space desktop application, not an operating system replacement. The password is hard-coded for this local demo and does not provide production-grade security or authenticate a host account. The terminal intentionally supports only built-in local commands; the diagnostics tool does not scan remote hosts.

## Run

```sh
javac NovaraOS.java
java NovaraOS
```

Requires Java 8 or later.
