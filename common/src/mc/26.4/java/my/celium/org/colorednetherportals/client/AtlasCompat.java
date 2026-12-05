package my.celium.org.colorednetherportals.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.data.AtlasIds;

/** Finding the block atlas, which differs between Minecraft lines (this copy: 26.4, atlases live in the AtlasManager). */
final class AtlasCompat {
    private AtlasCompat() {
    }

    /** The block atlas, or {@code null} if it is not loaded. */
    static TextureAtlas blocks(Minecraft minecraft) {
        try {
            return minecraft.getAtlasManager().getAtlasOrThrow(AtlasIds.BLOCKS);
        } catch (IllegalStateException | IllegalArgumentException e) {
            return null;
        }
    }
}
