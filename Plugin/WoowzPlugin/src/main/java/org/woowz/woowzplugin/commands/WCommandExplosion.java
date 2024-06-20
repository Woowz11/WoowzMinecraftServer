package org.woowz.woowzplugin.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.Default;
import co.aikar.commands.annotation.Description;
import co.aikar.commands.annotation.Syntax;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;

@CommandAlias("w_explosion")
public class WCommandExplosion extends BaseCommand {
    @Default
    @Description("Create explosion with position, explosion power, broke blocks, with fire")
    @Syntax("[pos] <power> {has fire} {broke blocks}")
    public void onMyCommand(CommandSender sender, Location pos, @Default("3.0") double explosionpower, @Default("false") boolean withfire, @Default("true") boolean brokeblocks) {
        sender.sendMessage("Создан взрыв на координатах ["+pos.getX()+","+pos.getY()+","+pos.getZ()+"] с силой ["+explosionpower+"] и создаёт огонь ["+withfire+"] и разрушает блоки ["+brokeblocks+"]");
        pos.getWorld().createExplosion(pos,(float)explosionpower,withfire,brokeblocks);
    }
}
