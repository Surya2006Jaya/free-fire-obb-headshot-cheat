package com.freefire.game.obb.headshot.core.aimbot.targeting.strategies;

import java.util.List;
import java.util.Map;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class HeadshotPrediction {
    private Engine engine;
    private int predictionFrames = 5;
    private Map<PlayerEntity, PlayerMovementData> movementCache;
    
    public HeadshotPrediction(Engine engine) { this.engine = engine; }
    
    public void onPlayerDetected(PlayerEntity player) {
        PlayerMovementData data = getMovementData(player);
        
        double predictedAngle = predictHeadshotAngle(data);
        
        if (Math.abs(predictedAngle - crosshairX) < 0.1 && 
            Math.abs(predictedAngle - crosshairY) < 0.1) {
            engine.getOBbManager().modifyAimVector();
        }
    }
    
    private PlayerMovementData getMovementData(PlayerEntity player) {
        return movementCache.computeIfAbsent(player, p -> new PlayerMovementData());
    }
    
    private double predictHeadshotAngle(PlayerMovementData data) {
        return data.lastPosition.x - this.crosshairX;
    }
}
