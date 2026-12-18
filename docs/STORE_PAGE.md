# Store page text (same on Modrinth and CurseForge)

**Title:** Deep Freeze Info (Jade Addon)

**Summary:** Jade tooltips for 26.4: brittle ice cracks, icicles about to fall, and the jukebox playlist.

**Categories:** Utility, Game Mechanics (Modrinth: Utility + Decoration is not right, use Utility only if unsure)

**Loaders:** Fabric, Quilt (through Fabric), NeoForge
**Versions:** 26.4, 26.4.1
**Environment (Modrinth):** Client required, server optional. The jukebox playlist line needs the mod and Jade on the server too.
**Dependencies:** Jade (required). Fabric API (required on Fabric, because Jade needs it).

---

## Description

Never fall through brittle ice again. **Deep Freeze Info** adds the new Deep Freeze blocks to [Jade](https://modrinth.com/mod/jade), so the box you see when you look at a block tells you what matters.

*(screenshot or GIF here: looking at cracked brittle ice)*

### What it shows

- **Brittle ice:** how many cracks it has, from 0 to 3. At 3 it warns you that the next step breaks it.
- **Icicles:** how long the icicle is and how bright it is at its base. Icicles melt when the block light goes above 4, and a hanging one then falls on whoever stands under it. Deep Freeze Info warns you before that happens.
- **Jukebox playlists:** put a chest on a jukebox and it plays the discs inside as a playlist. Look at the jukebox to see how many discs are queued and what plays next.

Every line has its own switch in Jade's settings (Plugins tab).

### Requirements

- Minecraft 26.4 or 26.4.1
- Jade 26.4.1 or newer
- Fabric Loader + Fabric API, or NeoForge

### FAQ

**Client or server?** Install it on the client. Brittle ice and icicles work on any server. The jukebox playlist line also needs Jade and Deep Freeze Info on the server, because the playlist chest's contents live there.

**Does it work with WTHIT?** Not yet. Jade only for now.

**Can I use it in my modpack?** Yes.

### License and source

MIT. Made by MohgWorks.
