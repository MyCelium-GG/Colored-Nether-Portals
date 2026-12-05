package my.celium.org.colorednetherportals.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlas;

/** Finding the block atlas, which differs between Minecraft lines (this copy: 26.1 to 26.3). */
final class AtlasCompat {
    private AtlasCompat() {
    }

    /** The block atlas, or {@code null} if it is not loaded. */
    static TextureAtlas blocks(Minecraft minecraft) {
        return minecraft.getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS) instanceof TextureAtlas atlas ? atlas : null;
    }
}
