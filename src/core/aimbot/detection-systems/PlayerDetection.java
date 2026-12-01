package com.freefire.game.obb.headshot.core.aimbot.detection;

import java.util.List;
import java.util.Map;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class PlayerDetection {
    private Engine engine;
    private int maxDistance = 100;
    
    public PlayerDetection(Engine engine) { this.engine = engine; }
    
    public void onPlayerDetected(PlayerEntity player) {
        if (player.getDistance() > maxDistance) return;
        
        boolean isAlive = player.isAlive();
        int health = player.getHealth();
        
        DetectionResult result = new DetectionResult(isAlive, health);
        engine.getPlayerDataCache().addPlayer(player.getId(), result);
    }
}
