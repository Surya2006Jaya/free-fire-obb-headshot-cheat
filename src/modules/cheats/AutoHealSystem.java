package com.freefire.game.obb.headshot.modules.cheats;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class AutoHealSystem {
    private Engine engine;
    private boolean enabled = true;
    
    public AutoHealSystem(Engine engine) { this.engine = engine; }
    
    public void initialize() {
        registerHealthCheckers();
    }
    
    public void autoHeal(PlayerEntity player) {
        if (!enabled || !player.isAlive()) return;
        
        int health = player.getHealth();
        boolean needsHeal = health < 100 && health > 0;
        
        if (needsHeal) {
            engine.getOBbManager().autoHealPlayer(player.getId());
        }
    }
    
    private void registerHealthCheckers() {
        new LowHealthDetection(this);
    }
}
