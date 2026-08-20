package cc.abbie.oldpotions.neoforge;

import cc.abbie.oldpotions.common.OldPotionsCommon;
import cc.abbie.oldpotions.common.OldPotionsConfig;
import cc.abbie.oldpotions.common.OldPotionsConfigScreen;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(OldPotionsCommon.MOD_ID)
public class OldPotions {
    public OldPotions(ModContainer container) {
        OldPotionsCommon.config = new OldPotionsConfig(FMLPaths.CONFIGDIR.get());
        container.registerExtensionPoint(
                IConfigScreenFactory.class,
                (client, parent) -> new OldPotionsConfigScreen(parent)
        );
    }
}