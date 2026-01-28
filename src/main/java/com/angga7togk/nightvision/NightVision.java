package com.angga7togk.nightvision;

import cn.nukkit.Player;
import cn.nukkit.command.Command;
import cn.nukkit.command.CommandSender;
import cn.nukkit.plugin.PluginBase;
import cn.nukkit.potion.Effect;

public class NightVision extends PluginBase {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Command ini hanya bisa digunakan oleh player.");
            return true;
        }

        Player player = (Player) sender;

        if (command.getName().equalsIgnoreCase("nightvision")) {

            Effect nightVision = Effect.getEffect(Effect.NIGHT_VISION).setDuration(Integer.MAX_VALUE).setVisible(false);

            if (player.hasEffect(Effect.NIGHT_VISION)) {
                player.removeEffect(Effect.NIGHT_VISION);
                player.sendMessage("§cNight Vision disabled");
            } else {
                player.addEffect(nightVision);
                player.sendMessage("§aNight Vision enabled.");
            }

            return true;
        }

        return false;
    }
}
