# FullVoiceRadius

**FullVoiceRadius** is a client-side addon for **Plasmo Voice** that removes distance-based volume attenuation. No more muffled voices when your friends are far away — hear them at full volume no matter where they are on the map.

## Why use this mod?

Plasmo Voice is a fantastic proximity voice chat mod, but its distance-based attenuation can be inconvenient in certain situations:
- **Large maps & RPG servers** — you want to hear your party members clearly even when separated.
- **Team games & PvP** — clear communication matters more than realism.
- **Streaming & content creation** — no more "can you repeat that?" moments.
- **Accessibility** — players with hearing difficulties can enjoy voice chat without straining.

FullVoiceRadius solves this by disabling the volume falloff entirely, so every voice is heard at 100% volume across the entire voice range.

## Features

- 🔇 **Removes distance-based attenuation** — hear voices at 100% volume within the voice radius.
- ⚙️ **In-game settings** — adds a dedicated tab to the Plasmo Voice settings screen to configure the radius and toggle the mod.
- 🧩 **Client-side only** — works on any server that has Plasmo Voice installed; no server-side installation required.
- ⚡ **Lightweight & simple** — no complicated external configs, everything is in the game UI.
- 🔄 **Compatible with Plasmo Voice** — designed as a seamless addon.

## Requirements

- **Minecraft:** 1.21.11
- **Loader:** Fabric
- **Dependencies:** [Plasmo Voice](https://modrinth.com/mod/plasmo-voice) (version 2.1.13 or higher) and [Fabric API](https://modrinth.com/mod/fabric-api).

## Installation

1. Install **Fabric Loader** and **Fabric API**.
2. Install **Plasmo Voice** (and its dependencies).
3. Download **FullVoiceRadius** and place it in your `mods` folder.
4. Launch Minecraft and enjoy clear voice chat at any distance.

## Compatibility & Notes

FullVoiceRadius hooks into Plasmo Voice's audio pipeline and overrides the distance-based volume calculation, ensuring the volume stays at maximum regardless of how far the speaker is. It does not alter the voice range itself — it only removes the gradual volume reduction within that range.

This is a client-side mod. Server owners do not need to install it. It does not bypass Plasmo Voice's server-side range limits — it only removes the volume falloff within the allowed range. Works alongside other Plasmo Voice addons (e.g., priority, whisper) unless they explicitly override volume behavior.

## Links

- **Modrinth Page:** [FullVoiceRadius](https://modrinth.com/mod/fullvoiceradius)
- **Telegram (News & Support):** [mehikopGIT](https://t.me/mehikopGIT)

## License

This project is licensed under the **LGPL-3.0 License**. It uses and modifies code from [Plasmo Voice](https://github.com/plasmoapp/plasmo-voice), which is also licensed under LGPL-3.0.
