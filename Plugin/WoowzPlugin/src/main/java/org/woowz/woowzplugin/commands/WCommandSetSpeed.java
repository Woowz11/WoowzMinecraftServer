package org.woowz.woowzplugin.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.Default;
import co.aikar.commands.annotation.Description;
import co.aikar.commands.annotation.Syntax;
import co.aikar.commands.annotation.Optional;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@CommandAlias("w_setwalkspeed")
public class WCommandSetSpeed extends BaseCommand {
    @Default
    @Description("Change entity walk speed")
    @Syntax("[entity] <speed>")
    public void onMyCommand(CommandSender sender, @Optional Player plr, @Default("0.2") double speed) {
        if (plr == null && sender instanceof Player) {
            plr = (Player) sender;
        }
        
        sender.sendMessage("У ["+plr.getDisplayName()+"] изменена скорость ходьбы на ["+speed+"]");
        plr.setWalkSpeed((float)speed);
    }
}
