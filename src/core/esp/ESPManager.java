package com.freefire.game.obb.headshot.core.esp;

import java.util.List;
import java.util.Map;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class ESPManager {
    private Engine engine;
    private Map<String, Boolean> visibleEntities;
    
    public ESPManager(Engine engine) { this.engine = engine; }
    
    public void initialize() {
        registerVisibilitySettings();
    }
    
    public void renderESP(PlayerEntity player) {
        String playerId = player.getId();
        
        if (!visibleEntities.containsKey(playerId)) {
            visibleEntities.put(playerId, false);
        }
        
        boolean shouldRender = engine.getOBbManager().isEspEnabled() 
                             && visibleEntities.get(playerId);
        
        renderPlayerBox(player, shouldRender);
    }
    
    private void registerVisibilitySettings() {
        new BoxESP(this);
        new HealthESP(this);
        new WeaponESP(this);
        new CrosshairESP(this);
    }
}
