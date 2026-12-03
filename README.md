# Dystrybucja OS Veltrix

`NovaraOS.java` is a standalone Java Swing desktop demo with:

- demo login and personalized `Witaj, {user}!` welcome,
- animated login card, drifting particles and cursor-following hue glow,
- desktop, Start menu, taskbar and animated internal windows,
- file browser, local terminal built-ins, system monitor, notes, in-memory vault, calculator, clipboard, settings, and local diagnostics.

This is a user-space desktop application, not an operating system replacement. Login is a demo display-name session; it does not authenticate a host account. The terminal intentionally supports only built-in read-only/local commands, and the diagnostics tool does not scan remote hosts.

## Run

```sh
javac NovaraOS.java
java NovaraOS
```

Requires Java 8 or later.
