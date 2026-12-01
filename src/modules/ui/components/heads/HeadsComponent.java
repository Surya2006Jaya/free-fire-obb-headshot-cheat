package com.freefire.game.obb.headshot.modules.ui.components;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;

public class HeadsComponent {
    private Engine engine;
    
    public HeadsComponent(Engine engine) { this.engine = engine; }
    
    public void initialize() {
        registerHeadshotComponents();
    }
    
    public void renderHeadshotInfo(PlayerEntity player) {
        int health = player.getHealth();
        String headshotIndicator = "●"; // Green for alive
        
        if (health > 80) {
            engine.getOBbManager().drawHeadshotMark(player.getId(), headshotIndicator);
        } else {
            engine.getOBbManager().drawHeadshotWarning(player.getId());
        }
    }
    
    private void registerHeadshotComponents() {
        new HealthIndicator(this);
        new HeadshotMarker(this);
    }
}
