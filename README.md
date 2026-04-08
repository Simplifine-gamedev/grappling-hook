# Grappling Hook

A Minecraft Fabric mod that adds a Grappling Hook item, allowing you to swing through the world like Spider-Man!

## Features

- **Grappling Hook Item** - A throwable hook that attaches to blocks
- **Rapid Pull Mechanic** - Get pulled toward the hook attachment point at high speed
- **Visual Chain** - See the chain connecting you to the hook
- **3 Second Cooldown** - Prevents spam while keeping gameplay fluid
- **Fall Damage Protection** - No fall damage while being pulled

## Screenshots

![Screenshot 1](screenshot-1.png)

![Screenshot 2](screenshot-2.png)

![Screenshot 3](screenshot-3.png)

## Crafting Recipe

```
I   I
  T I
S   S
```

- **I** = Iron Ingot (3)
- **T** = Tripwire Hook (1)
- **S** = String (2)

## How to Use

1. Craft the Grappling Hook using the recipe above
2. Hold the Grappling Hook and right-click to throw it
3. The hook flies forward and attaches to the first block it hits
4. Once attached, you are rapidly pulled toward that point
5. Wait 3 seconds for the cooldown before using again

## Requirements

- Minecraft 1.21.1
- Fabric Loader 0.16.0+
- Fabric API

## Installation

1. Install Fabric for Minecraft 1.21.1
2. Download the mod JAR from the releases
3. Place the JAR in your `mods` folder
4. Launch Minecraft with Fabric

## Building from Source

```bash
git clone https://github.com/Simplifine-gamedev/grappling-hook.git
cd grappling-hook
./gradlew build
```

The built JAR will be in `build/libs/`.

## License

MIT License
