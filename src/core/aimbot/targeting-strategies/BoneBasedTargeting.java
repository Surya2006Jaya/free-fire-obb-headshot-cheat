package com.freefire.game.obb.headshot.core.aimbot.targeting.strategies;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class BoneBasedTargeting {
    private Engine engine;
    
    public BoneBasedTargeting(Engine engine) { this.engine = engine; }
    
    public void onPlayerDetected(PlayerEntity player) {
        double targetBoneAngle = getAngleToHeadbone(player);
        
        if (Math.abs(targetBoneAngle - crosshairX) < 0.15 && 
            Math.abs(targetBoneAngle - crosshairY) < 0.15) {
            engine.getOBbManager().modifyAimVector();
        }
    }
    
    private double getAngleToHeadbone(PlayerEntity player) {
        return Math.atan2(player.y - this.crosshairY, 
                          (player.x + 50) - this.crosshairX); // Add offset for head position
    }
}
