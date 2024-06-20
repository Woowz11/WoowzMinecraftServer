package org.woowz.woowzplugin;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.damage.DamageSource;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginDescriptionFile;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.bukkit.entity.Entity;

public class Functions {
    public static PluginDescriptionFile PluginDescription;

    /*Превратить что-то в строку*/
    public static String ToString(float f){
        return ""+f;
    }
    public static String ToString(double f){
        return ""+f;
    }

    /*Заменить строки в строке*/
    public static String ReplaceString(String base, String that, String tothat){
        return base.replace(that,tothat);
    }

    /*Получить случайное число от 0 до 1*/
    public static float Random(){
        return (float)Math.random();
    }

    /*Рандом с шансем (случ число от 0 до 100 больше заданого?)*/
    public static boolean BRandom(float f){
        return (Functions.Random(0,100)<f?true:false);
    }

    /*Получить случайное дробное число*/
    public static float Random(float min, float max){
        return Functions.Random()*max-min;
    }
    public static double Random(double min, double max){
        return Functions.Random()*max-min;
    }

    /*Получить случайное целое число*/
    public static int RRandom(int min, int max){
        return (int)Math.floor(Functions.Random(min,max));
    }

    /*Отправление ошибки*/
    public static void Error(String error){
        Functions.PrintConsole("ERROR: "+error);
    }

    /*Отправить сообщение в консоль*/
    public static void PrintConsole(String text){
        System.out.println("[WoowzPlugin] "+text);
    }

    /*Получить версию этого плагина*/
    public static String GetPluginVersion(){
        return PluginDescription.getVersion();
    }

    /*Телепортировать игрока в другое измерение*/
    public static void TeleportToAnotherWorld(Player plr, String world){
        Functions.ExecuteCommand("world teleport "+plr.getPlayer().getDisplayName()+" "+world);
        Functions.PrintConsole("Player ["+plr.getPlayer().getDisplayName()+"] teleported to ["+world+"]");
    }

    /*Нанести урон игроку*/
    public static void DamageEntity(Player plr, Double damage){
        plr.damage(damage);
    }

    /*Выполнить команду title игроку*/
    public static void SendTitle(Player plr, String title, String subtitle){
        plr.sendTitle(title,subtitle);
    }

    /*Отправляет игрока в лобби*/
    public static void GoToLobby(Player plr){
        Functions.TeleportToAnotherWorld(plr,"lobby");
        Functions.SetPlayerGamemode(plr,GameMode.ADVENTURE);
    }

    /*Создать файл по пути*/
    public static void CreateFile(String path, String text){
        Functions.PrintConsole("test "+path);
        File file = new File(path);
        Functions.PrintConsole("File ["+file.getPath()+"] created!");
        try {
            file.createNewFile();
            if (text != "") {
                Functions.SetFileText(path, text);
            }
        } catch (IOException e){
            Functions.Error(e.getMessage()+" CreateFile('"+path+"','"+text+"')");
        }
    }

    /*Записать данные в файл*/
    public static void SetFileText(String path, String text){
        try {
            FileOutputStream fos = new FileOutputStream(path);
            fos.write(text.getBytes());
            fos.close();
        } catch (FileNotFoundException e) {
            Functions.Error("File ["+path+"] not found! SetFileText('"+path+"','"+text+"')");
        } catch (IOException e) {
            Functions.Error(e.getMessage()+" SetFileText('"+path+"','"+text+"')");
        }
    }

    /*Установить игровой режим*/
    public static void SetPlayerGamemode(Player plr, GameMode gm){
        plr.setGameMode(gm);
    }

    /*Выполнить команду*/
    public static Boolean ExecuteCommand(String command){
        return Bukkit.getServer().dispatchCommand(Bukkit.getServer().getConsoleSender(),command);
    }
}
