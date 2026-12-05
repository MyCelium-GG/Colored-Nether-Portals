package my.celium.org.colorednetherportals.client;

import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;

/** Particle provider lookup, which differs between Minecraft lines (this copy: 26.1 to 26.3). */
final class ParticleCompat {
    private ParticleCompat() {
    }

    /** The providers: vanilla's map by registry number, or Forge's and NeoForge's map by id. */
    static Object providers(ParticleResources resources) {
        return resources.getProviders();
    }

    /** The portal particle's key in a provider map that is not keyed by number. */
    static Object portalKey() {
        return BuiltInRegistries.PARTICLE_TYPE.getKey(ParticleTypes.PORTAL);
    }
}
