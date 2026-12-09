package com.fao.addon;

import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Modules;
import com.fao.addon.modules.FAOAutoSand;
import com.fao.addon.modules.FAOAutoOre;

public class FAOAddon extends MeteorAddon {
    @Override
    public void onInitialize() {
        Modules.get().add(new FAOAutoSand());
        Modules.get().add(new FAOAutoOre());
    }

    @Override
    public String getPackage() {
        return "com.fao.addon";
    }
}
