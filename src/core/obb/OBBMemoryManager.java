package com.freefire.game.obb.headshot.core.obb;

import java.util.Map;
import java.util.List;
import com.freefire.game.obb.headshot.Engine;

public class OBBMemoryManager {
    private Engine engine;
    private Map<String, Long> memoryAddresses;
    
    public OBBMemoryManager(Engine engine) { 
        this.engine = engine;
        this.memoryAddresses = new HashMap<>();
    }
    
    public void initialize() {
        readGameAddresses();
        registerAddressCallbacks();
    }
    
    public void readGameState() {
        if (memoryAddresses.isEmpty()) return;
        
        List<String> playerIds = engine.getAimbotManager().getValidTargets();
        
        for (String playerId : playerIds) {
            readPlayerState(playerId);
        }
    }
    
    public boolean canModifyPlayer(String playerId) {
        return memoryAddresses.containsKey(playerId);
    }
    
    private void registerAddressCallbacks() {
        engine.getOBbManager().registerCallback("player_health", this::onHealthChange);
        engine.getOBbManager().registerCallback("player_pos_x", this::updatePlayerPositionX);
        engine.getOBbManager().registerCallback("player_pos_y", this::updatePlayerPositionY);
    }
    
    private void onHealthChange(String playerId, long health) {
        if (health < 0 || health > 100) {
            memoryAddresses.remove(playerId);
        } else {
            memoryAddresses.put(playerId, health);
        }
    }
}
