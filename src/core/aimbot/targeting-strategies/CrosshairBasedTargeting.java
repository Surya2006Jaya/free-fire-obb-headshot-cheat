package com.freefire.game.obb.headshot.core.aimbot.targeting.strategies;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class CrosshairBasedTargeting {
    private Engine engine;
    private float crosshairX = 0.5f;
    private float crosshairY = 0.5f;
    
    public CrosshairBasedTargeting(Engine engine) { this.engine = engine; }
    
    public void onPlayerDetected(PlayerEntity player) {
        double targetAngle = getAngleToPlayer(player);
        
        if (Math.abs(targetAngle - crosshairX) < 0.1 && 
            Math.abs(targetAngle - crosshairY) < 0.1) {
            engine.getOBbManager().modifyAimVector();
        }
    }
    
    private double getAngleToPlayer(PlayerEntity player) {
        return Math.atan2(player.y - this.crosshairY, 
                          player.x - this.crosshairX);
    }
}
