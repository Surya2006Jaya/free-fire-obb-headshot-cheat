package com.freefire.game.obb.headshot.core.esp;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class HealthESP {
    private Engine engine;
    
    public HealthESP(Engine engine) { this.engine = engine; }
    
    public void renderPlayerBox(PlayerEntity player, boolean visible) {
        if (!visible) return;
        
        int x = (int)player.getX();
        int y = (int)player.getY();
        int z = (int)player.getZ();
        
        int health = player.getHealth();
        int barHeight = Math.max(1, health / 2);
        
        engine.getOBbManager().drawHealthBar(x, y - 10, z, 100, barHeight);
    }
}
