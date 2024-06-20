package org.woowz.woowzplugin;

import org.bukkit.GameMode;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class RandomEventsWorld {
    static List<Consumer<Player>> FunctionsListPlayer = new ArrayList<>();
    static List<Consumer<Block>> FunctionsListBlock = new ArrayList<>();
    static List<Consumer<ItemStack>> FunctionsListItem = new ArrayList<>();

    static List<String> RandomStrings = Arrays.asList("Моча караул","Всем привет с вами модератор и сегодня мы будем смотреть компьютер игрока %n!!!",
            "У вас дома найден труп.", "Виндовс мелениум хочет вас убить, разрешить?",
            "%i, %px, %py, %pz я иду за тобой %n", "Бегите глупцы Woowz11 идёт вас карать, и начнём мы пожалуй с %n",
            "Я твой анус тебе в рот запихаю!!!!!!!!!! УРОД!!!! ", "Лучше ответь %i %i %i %px, %py, %pz ",
            "Умри", "%i", "Копро %i процентное соотношение айпи адрес иду тебя убивать", "Ребята!!!! Майнкрафт 2 уже вышел успейте купить по скидке!!!",
            "Nazarik1337 особо опасный преступник выбрался из тюрьмы!", "У вас дома анархия",
            "%n = %i, %px %py, %pz", "Обоссали %n пока он ходил на улице", "Осторожно! Скоро начнётся литература",
            "О боже это что скидки на товары!? Я не поверил успейте купить BloodRaw 2 по цене одного!", "Скоро анархия готовьтесь",
            "%n когда блуд ай 5","Это сериал побел сезон 6?", "ТВАРЬ МРАЗЬ УБЛЮДОК ЧСВ!!!!!","Оповещение всех жителей красной нерехты!",
            "Только на сайте https://woowz11.github.io/woowzsite/random","я конч","За тобой гонятся фбр", "ты падла", "Мармок играл тут сто проц",
            ":)",":(","У тебя завтра операция", "%n ты падла полная", "кастрация", "падла", "Через 5 минут рестарт сервера");

    static List<String> SmolRandomStrings = Arrays.asList("гидро-педро-метро","морж","сок","у","тебя","дома","цезий","плутон","нептуний","уран","гачимучи","выигрыш","победа","геолокация","координаты","пердёж","цена","негра","за","много","мало","весит","цветное","серое","канализация","воняет","левокумское","самара","нерехта","бетон","цемент","камень","рублей","500","долларов","загрузка","🚽","туалет","унитаз","бутылка","документ","алкаш","капец","не","найдено","аэс","автомобиль","мод","папка","кодит","программист","моды","модинг","сишарп","лайфай","вайфай","они","он","охуел","охуеть","пиздец","еба","нахуй","ебать","мыло","альтернатив","доппельгангер","кот","философия","извините","пардон","золото","бензин","ЭТОТ-САЙТ-БУДЕТ-ЗАБЛОКИРОВАН-ЧЕРЕЗ-5-МИНУТ","пидары","пидор","блять","сука","илюминаты","хойка","умер","курить","блок","найдено","правда","фейк","дей","нейро","илон-маск","нано","атомная","ядерная","чернобль","сверсекретная","cum","папка","тюрьма","мистер-бист","ютуб","есть","любит","майнкрафт","роблокс","дискорд","мясо","ховлер","пикчес","рубли","рубль","сперма","хуй","марихуана","мет","убийца","героин","книга","бункер","взрывы","взрыв","террорист","теракт","телефон","номер","курва","америка","китай","европа","ООН","ирак","иран","казахстан","белорусь","сша","украли","новости","нефть","блендер","хак","циркум-флекс","волгоград","стим","моргенштерн","разработка","секретная","джобайден","цвета","макака","инфустация","бубонная","майкрасофт","технологии","негроид","омагад","здохли","семён","он","мама","биткоин","бизнес","доллар","попал","бекрумс","в","я","шоке","гитлер","гатлер","понять","шмаль","фурри","умрите","пацан","понять","слить","💀","шмель","ты","woowz","lol","tommorow","self","your","now","eye","blood","hate","hi","hitler","kill","yes","no","i","sex","понос","бесплатно","платно","скажу","вам","зайду","пустите","ООН","зима","мрак","что",".","?","!",",","окно","ВУВЗ-ИДИ-ТЫ-К-ЧЁРТУ-ЗА-ЭТОТ-САЙТ","сайфай","в","сдох","здох","дром","дексон","нечто","ужас","страшилка","пугалка","пиздец","верю","не","ага","багач","сша","америка","<br>","забанили","тебя","что-бы","хочу","же","как","вчера","сегодня","завтра","гаррисмод","бомба",",","дичь","егэ","завтра","огэ","впр","собака","скинволкер","!","?","порно","вотабус","легальным","призедент","украины","украина","россия","ест","жрать","вкусно","убить","человек","ребёнок","подвале","детей","людей","есть","ты","я","ослеп","ненавижу","расчленить","смерть","вувз","не","верит","в","этот","беспредел","и","считает","что","это","фейк","реально","а","вы","согласны","ли","со","мною","или","нет","да","павел","секс");

    static List<String> TextTags = Arrays.asList("§0","§1","§2","§3","§4","§5","§6","§7","§8","§9","§a","§b","§c","§d","§e","§f","§g","§h","§i","§j","§m","§n","§p","§q","§s","§t","§u","§k","§l","§m","§n","§o","§r");

    public static String GetRandomString(Player plr) {
        return GetRandomString(plr,false);
    }
    public static String GetRandomString(Player plr, boolean onlyshort){
        if (Functions.BRandom(50) || onlyshort){
            String result = "";
            for(int i = 0; i < Functions.RRandom(1,5); i++){
                result = (Functions.BRandom(30)?TextTags.get(Functions.RRandom(0,TextTags.size())):"") + SmolRandomStrings.get(Functions.RRandom(0,SmolRandomStrings.size())) + " " + result;
            }
            return result;
        }else{
            String result = RandomStrings.get(Functions.RRandom(0,RandomStrings.size()));
            result = Functions.ReplaceString(result,"%n",plr.getDisplayName());
            result = Functions.ReplaceString(result,"%px",Functions.ToString(Math.round(plr.getLocation().getX())));
            result = Functions.ReplaceString(result,"%py",Functions.ToString(Math.round(plr.getLocation().getY())));
            result = Functions.ReplaceString(result,"%pz",Functions.ToString(Math.round(plr.getLocation().getZ())));
            result = Functions.ReplaceString(result,"%i",plr.getUniqueId().toString());
            if (Functions.BRandom(30)){
                result = result + " " + SmolRandomStrings.get(Functions.RRandom(0,SmolRandomStrings.size()));
            }
            if (Functions.BRandom(30)){
                result = SmolRandomStrings.get(Functions.RRandom(0,SmolRandomStrings.size())) + " " + result;
            }
            return (Functions.BRandom(10)?TextTags.get(Functions.RRandom(0,TextTags.size())):"") + result;
        }
    }

    public static void LoadFunctions(){
        Consumer<Player> fp1 = (Player plr) -> {
            Functions.SendTitle(plr,RandomEventsWorld.GetRandomString(plr), (Functions.BRandom(50)?RandomEventsWorld.GetRandomString(plr):""));
        };
        FunctionsListPlayer.add(fp1);
        Consumer<Player> fp2 = (Player plr) -> {
            plr.playNote(plr.getLocation(), (byte)Functions.RRandom(0,15), (byte)Functions.RRandom(0,12));
        };
        FunctionsListPlayer.add(fp2);
        Consumer<Player> fp3 = (Player plr) -> {
            Functions.DamageEntity(plr,(double)Functions.Random(0,4));
        };
        FunctionsListPlayer.add(fp3);
        Consumer<Player> fp4 = (Player plr) -> {
            plr.setDisplayName(RandomEventsWorld.GetRandomString(plr,true));
        };
        FunctionsListPlayer.add(fp4);
        Consumer<Player> fp5 = (Player plr) -> {
            plr.setFireTicks(Functions.RRandom(1,40));
        };
        FunctionsListPlayer.add(fp5);
        Consumer<Player> fp6 = (Player plr) -> {
            plr.setSaturation(Functions.RRandom(0,20));
        };
        FunctionsListPlayer.add(fp6);
        Consumer<Player> fp7 = (Player plr) -> {
            plr.setFoodLevel(Functions.RRandom(0,20));
        };
        FunctionsListPlayer.add(fp7);
        Consumer<Player> fp8 = (Player plr) -> {
            plr.setRotation(Functions.Random(0,360),Functions.Random(0,360));
        };
        FunctionsListPlayer.add(fp8);
    }

    /*Чем больше шанс, тем больше вероятность успеха*/
    public static void RandomEventStart(Player plr, int chance){
        if (plr.getGameMode() == GameMode.ADVENTURE || plr.getGameMode() == GameMode.SURVIVAL) {
            if (Functions.Random(0, 100) < chance) {
                RandomEventsWorld.RandomEvent(plr);
            }
        }
    }

    public static void RandomEvent(Player plr){
        Consumer<Player> result = FunctionsListPlayer.get(Functions.RRandom(0,FunctionsListPlayer.size()));
        result.accept(plr);
    }
}
