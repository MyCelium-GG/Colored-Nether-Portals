package my.celium.org.colorednetherportals.client;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.particles.ParticleTypes;

/**
 * Particle provider lookup, which differs between Minecraft lines (this copy: 26.4, where
 * providers sit in a private map keyed by particle type, rebuilt on resource reload).
 */
final class ParticleCompat {
    private static Field providersField;

    private ParticleCompat() {
    }

    /** The providers map, swapped for a mutable copy the first time so entries can be replaced. */
    static Object providers(ParticleResources resources) throws ReflectiveOperationException {
        if (providersField == null) {
            Field field = ParticleResources.class.getDeclaredField("providers");
            field.setAccessible(true);
            providersField = field;
        }
        Map<?, ?> map = (Map<?, ?>) providersField.get(resources);
        if (!(map instanceof HashMap<?, ?>)) {
            map = new HashMap<>(map);
            providersField.set(resources, map);
        }
        return map;
    }

    /** The portal particle's key in the provider map. */
    static Object portalKey() {
        return ParticleTypes.PORTAL;
    }
}
