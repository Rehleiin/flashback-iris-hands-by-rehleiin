# Flashback Iris Hands

A tiny client-side Fabric mod that brings back your **first-person hands and held items** when you spectate a player in a [Flashback](https://modrinth.com/mod/flashback) replay **with [Iris](https://modrinth.com/mod/iris) shaders enabled**.

Without it, the hands show up in replays without shaders, but disappear as soon as a shader pack is active, which makes first-person shots look empty.

## Requirements

| | Version |
|---|---|
| Minecraft | 26.3 |
| Fabric Loader | 0.16.0 or newer |
| Flashback | 0.50.0 or newer |
| Iris | any build for 26.3 |

No Fabric API needed. No config, just drop it into your `mods` folder.

## How to use

1. Install the mod next to Flashback and Iris.
2. In Flashback, enable **Preferences → Recording → Record First Person** (recommended) and set **First-person Updates** to your export framerate for smooth camera movement.
3. Open a replay, spectate a player and turn on your shaders. Your hands are back.

## Good to know

- The mod only does something while you are spectating a player inside a Flashback replay. Normal gameplay is not affected.
- If Flashback ever changes its API, the mod simply switches itself off instead of crashing.
- Hands still missing? Check that you didn't press **F6** in Flashback. It hides the whole player body, and with it the hands. Press F6 again to bring them back.
- If you use [Flashback Essentials](https://www.curseforge.com/minecraft/mc-mods/flashback-essentials) on a version that already includes this fix, you don't need this mod.

## Credits

The idea comes from the spectator hands fix in **Flashback Essentials** by Ceohh. Thanks to Moulberry for Flashback and the IrisShaders team for Iris.

## Building

```
./gradlew build
```

The jar ends up in `build/libs/`.

## License

[MIT](LICENSE)
