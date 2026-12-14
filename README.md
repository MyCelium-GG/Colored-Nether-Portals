![Colored Nether Portals](docs/img/page/title.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/colored-nether-portal"><img src="https://img.shields.io/curseforge/dt/1765995?style=flat-square&logo=curseforge&logoColor=white&label=downloads&color=F16436" alt="CurseForge downloads"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/colored-nether-portal/files"><img src="https://img.shields.io/badge/Minecraft-26.1%20--%2026.4-62B47A?style=flat-square" alt="Minecraft 26.1 to 26.4"></a>
  <img src="https://img.shields.io/badge/loaders-Fabric%2C%20Forge%2C%20NeoForge-1E88E5?style=flat-square" alt="Fabric, Forge, NeoForge">
  <img src="https://img.shields.io/badge/side-client%20%2B%20server-8E44AD?style=flat-square" alt="Client and server">
  <img src="https://img.shields.io/badge/Java-25-E76F00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 25">
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="https://img.shields.io/badge/requires-Mycel-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="Requires Mycel"></a>
  <a href="https://wiki.mycelium-gg.org/colorednetherportals/"><img src="https://img.shields.io/badge/docs-wiki-0A7BBB?style=flat-square" alt="Docs on the wiki"></a>
  <a href="https://github.com/MyCelium-GG/Colored-Nether-Portals/blob/main/LICENSE"><img src="https://img.shields.io/github/license/MyCelium-GG/Colored-Nether-Portals?style=flat-square&color=F2C14E" alt="License"></a>
</p>

<p align="center">
  <a href="https://wiki.mycelium-gg.org/colorednetherportals/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![Two Nether portals colored with gradients, with particles in matching colors](docs/img/page/gradients.png)

![What it does](docs/img/page/h-what-it-does.png)

Every Nether portal is the same purple. With this mod you give each one its own color: blue for your ice base, red for the fortress, or a rainbow for the spawn. That looks good, and you can tell your portals apart at a glance.

![How to color a portal](docs/img/page/h-how-to-color-a-portal.png)

Right-click the portal with any dye, and it takes that color. For everything else, sneak and right-click it with an empty hand. That opens the color menu.

In the menu you can use the 16 dyes, 8 extra colors, a color picker or a hex code.

![Styles](docs/img/page/h-styles.png)

- **Solid**: one color
- **Gradient**: 2 to 16 colors that fade from the bottom to the top
- **Rainbow**: all colors at once
- **Cycle**: the portal slowly changes through all colors
- **Pulse**: it fades between your colors and back

The moving ones have three speeds. The particles and the swirl on your screen while you travel match the color.

![On servers](docs/img/page/h-on-servers.png)

Colors are saved with the world, and every player with the mod sees them. Players without it can join as usual and see normal purple portals. On a server without the mod you can still color portals, but only you see it.

![How to install](docs/img/page/h-how-to-install.png)

Put Colored Nether Portals and Mycel, the small library all our mods use, into your mods folder. On Fabric you also need Fabric API. To share your colors on a server, install it there and in your own game.

- **Minecraft**: 26.1 to 26.4
- **Loaders**: Fabric, Forge and NeoForge
- **Java**: 25
- **Languages**: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese, Simplified Chinese

![Settings](docs/img/page/h-settings.png)

The settings are in `config/colorednetherportals.json`. You can also change them in game: from the mod list, on Fabric with Mod Menu, or with `/mycel set colorednetherportals`.

| Key | Default | What it does |
| --- | --- | --- |
| `enabled` | `true` | Whether the mod does anything at all. |
| `allowAnimated` | `true` | Allow rainbow, color cycle and pulse portals. |
| `dyeColoring` | `true` | Right-clicking a portal with a dye colors it. |
| `consumeDye` | `true` | Coloring with a dye uses it up (never in creative). |
| `debug` | `false` | Log color changes and syncing to the game log. |

![Anonymous stats](docs/img/page/h-anonymous-stats.png)

Colored Nether Portals can send anonymous stats and errors in its own code. In your own game a screen asks you first, and nothing is sent before you agree. On servers it is on unless the owner sets `shareStats` and `shareErrors` to `false` in `config/mycel.json`. Nothing is sent on the very first start. [What is sent](https://wiki.mycelium-gg.org/privacy#stats-colorednetherportals)

Every detail is on the wiki.

<p align="center">
  <a href="https://wiki.mycelium-gg.org/colorednetherportals/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![More from MyCelium](docs/img/page/h-more-from-mycelium.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/more-beacon-colors"><img src="docs/img/page/b-more-beacon-colors.png" alt="More Beacon Colors" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-pets"><img src="docs/img/page/b-better-pets.png" alt="Better Pets" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-armorstands"><img src="docs/img/page/b-better-armorstands.png" alt="Better Armorstands" height="45"></a>
</p>
