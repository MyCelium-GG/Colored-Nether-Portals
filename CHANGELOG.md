# Changelog

All notable changes to Colored Nether Portals are documented here.
The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).
It runs on Minecraft 26.4 (Fabric only for now), 26.3, 26.2 and 26.1 (Fabric + Forge + NeoForge, Java 25) and requires
[Mycel](https://github.com/MyCelium-GG/MyCel-Lib) (`my.celium.org`).

## [1.2.4] - 2026-12-18

### Changed
- NeoForge and Forge: also for Minecraft 26.4.1.
- Requires Mycel 1.9.2 or newer.

### Fixed
- Forge 26.4: no more crash at startup on Forge 26.4-67.0.6 and newer, which includes Forge for 26.4.1 (Forge removed the call the mod used to add its settings screen).

## [1.2.3] - 2026-12-17

### Changed
- Fabric: also for Minecraft 26.4.1 (the 26.4 jar runs on it unchanged).
- Requires Mycel 1.9.1 or newer.

## [1.2.2] - 2026-12-11

### Added
- Forge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.2 or newer.

## [1.2.1] - 2026-12-09

### Added
- NeoForge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.1 or newer.

## [1.2.0] - 2026-12-08

### Added
- Minecraft 26.4 support on Fabric. Forge and NeoForge follow as soon as they support 26.4.

### Changed
- Requires Mycel 1.8.0 or newer.

### Fixed
- The server accepts at most one portal color change per player every 0.2 seconds. Each change is saved and sent to every player, so a modified client sending them nonstop could lag the server.

## [1.1.0] - 2026-11-19

### Added
- In 11 languages: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese and Simplified Chinese.
- Installed without Mycel, the game still starts: Colored Nether Portals stays off and tells players in chat that Mycel is missing, with a download link.

### Changed
- Needs Mycel 1.7.0.

## [1.0.2] - 2026-11-04

### Changed
- Built for Mycel 1.6.1: chat messages get the new MyCelium look, and Mycel can share anonymous stats if you agree. What is sent: https://wiki.mycelium-gg.org/privacy#mycel-stats

### Added
- Anonymous stats (how many portals get colored and how) so we know what to improve. They follow your answer on Mycel's stats screen; nothing else is asked. What is sent: https://wiki.mycelium-gg.org/privacy#stats-colorednetherportals

## [1.0.1] - 2026-11-02

### Changed
- Settings screen: on/off settings now show their real state when it opens (fixed in Mycel).
- Built against the newest Fabric API, Forge and NeoForge, including the first stable NeoForge for 26.3.

## [1.0.0] - 2026-10-29

### Added

- Runs on Minecraft 26.3, 26.2 and 26.1 (26.1, 26.1.1, 26.1.2): one set of
  Fabric, Forge and NeoForge jars per Minecraft line. Requires Mycel 1.5.1.
- Sneak and right-click a Nether portal with an empty hand to open the color
  menu: Vanilla, Solid, Gradient, Rainbow, Color cycle and Pulse, with slow,
  normal and fast speeds for the animated ones, and a live preview of the portal.
- Gradients and pulses take 2 to 16 colors; 16 dye colors plus 8 extras, a
  color picker and a hex field.
- Right-click a portal with a dye to color it, also for players without the mod.
- Smooth gradients across the whole portal, colored portal particles, and the
  screen swirl and loading screen take the portal's color while you travel.
- Servers with the mod save colors with the world and show them to every player
  with the mod; on servers without it colors stay on your computer.
- Config in `config/colorednetherportals.json` (`enabled`, `allowAnimated`,
  `dyeColoring`, `consumeDye`, `debug`).
- Built on Mycel 1.4.0.
