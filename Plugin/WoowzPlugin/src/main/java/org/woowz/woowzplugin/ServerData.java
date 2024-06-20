package org.woowz.woowzplugin;

import java.util.Map;
import java.util.HashMap;

public class ServerData {
    public Map<String, Map<String, Object>> PlayersData;

    public void LoadData(){
        Functions.PrintConsole("Server data loaded!");
        PlayersData = new HashMap<>();
    }
    public void UnloadData(){

    }
}
