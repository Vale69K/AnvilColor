# AnvilColor

AnvilColor is a Paper plugin that lets you use color codes in anvil renames.

## Features

- `§` codes, such as `§c` and `§l`
- `&` codes, such as `&c` and `&l`
- Hex colors, such as `&#FF5555` and `&x&F&F&5&5&5&5`
- MiniMessage, such as `<red>` and `<gradient:red:blue>`
- One jar for Paper 1.21 to 1.21.11 and 26.4.1

## Example

Rename an item to `&cRed Sword`. The item name is red.

## Requirements

- Paper server (not Spigot)
- Minecraft 1.21 to 1.21.11 or 26.4.1
- Java 21 or newer

## Build

```bash
mvn clean package
```

The jar is written to `target/AnvilColor-1.0.0.jar`.

The build compiles against the oldest supported API (`paper-api` 1.21) with Java 21. That is why one jar runs on all versions from 1.21 to 26.4.1.

## Notes

- Normal anvil costs still apply.
- No configuration file is needed.
