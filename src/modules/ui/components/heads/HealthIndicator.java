package com.freefire.game.obb.headshot.modules.ui.components;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;

public class HealthIndicator {
    private Engine engine;
    
    public HealthIndicator(Engine engine) { this.engine = engine; }
    
    public void renderHealth(PlayerEntity player) {
        int health = player.getHealth();
        
        String color = health > 60 ? "green" : "red";
        
        engine.getOBbManager().drawHealthText(player.getId(), health, color);
    }
}
