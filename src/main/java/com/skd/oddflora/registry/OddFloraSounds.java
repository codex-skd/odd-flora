package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class OddFloraSounds {
    public static final SoundEvent PITCHER_PLANT_BURPS = registerSoundEvents("pitcher_plant_burps");
    public static final SoundEvent MANDRAKE_CRY_1 = registerSoundEvents("mandrake_cry_1");
    public static final SoundEvent MANDRAKE_CRY_2 = registerSoundEvents("mandrake_cry_2");
    public static final SoundEvent MANDRAKE_CRY_3 = registerSoundEvents("mandrake_cry_3");
    public static final SoundEvent MANDRAKE_CRY_4 = registerSoundEvents("mandrake_cry_4");
    public static final SoundEvent MANDRAKE_CRY_5 = registerSoundEvents("mandrake_cry_5");

    private static SoundEvent registerSoundEvents(String name) {
        return Registry.register(BuiltInRegistries.SOUND_EVENT,
                ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, name),
                SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, name)));
    }

    public static void register() {
    }
}
