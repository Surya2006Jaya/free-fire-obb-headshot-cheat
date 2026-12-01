package com.freefire.game.obb.headshot.modules.core;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class AimVectorModification {
    private Engine engine;
    private boolean enabled = true;
    
    public AimVectorModification(Engine engine) { this.engine = engine; }
    
    public void initialize() {
        registerAimAdjustments();
    }
    
    public void adjustCrosshair(PlayerEntity target, double crosshairX, double crosshairY) {
        if (!enabled || !target.isAlive()) return;
        
        int x = (int)Math.round(crosshairX);
        int y = (int)Math.round(crosshairY);
        
        engine.getOBbManager().modifyAimVector(x, y);
    }
    
    public void adjustCrosshairForHeadshot(PlayerEntity target) {
        double headPosition = getHeadPosition(target.getX(), target.getY());
        
        adjustCrosshair(target, headPosition, 0);
    }
    
    private void registerAimAdjustments() {
        new AimVector(this);
    }
}
