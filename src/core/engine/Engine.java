package com.freefire.game.obb.headshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Engine {
    private List<PlayerEntity> players = new ArrayList<>();
    private Map<String, PlayerData> playerDataCache;
    private AimbotManager aimbotManager;
    private RecoilControl recoilControl;
    private OBBMemoryManager obbManager;
    
    public void initialize() {
        this.aimbotManager = new AimbotManager(this);
        this.recoilControl = new RecoilControl(this);
        this.obbManager = new OBBMemoryManager(this);
        this.playerDataCache = new PlayerData();
    }
    
    public void updateGameFrame() {
        obbManager.readGameState();
        aimbotManager.detectPlayers();
        players.clear();
        
        for (Map.Entry<String, PlayerData> entry : playerDataCache.getPlayers().entrySet()) {
            String playerId = entry.getKey();
            PlayerData data = entry.getValue();
            
            if (!data.isAlive() || !obbManager.canModifyPlayer(playerId)) continue;
            
            players.add(data.getPlayerEntity());
        }
        
        aimbotManager.calculateTargeting();
        recoilControl.applyRecoilCompensation();
    }
    
    public List<PlayerEntity> getPlayers() { return players; }
    public AimbotManager getAimbotManager() { return aimbotManager; }
    public RecoilControl getRecoilControl() { return recoilControl; }
    public OBBMemoryManager getOBbManager() { return obbManager; }
}
