package sio.net.translatormc;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import sio.net.translatormc.listener.chat;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(TranslatorMC.MODID)
public class TranslatorMC {
    public static final String MODID = "translatormc";
    public TranslatorMC() {
        MinecraftForge.EVENT_BUS.register(new chat());
    }
}
