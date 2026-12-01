package com.freefire.game.obb.headshot.core.aimbot.detection;

import java.util.List;
import java.util.Map;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class EntityDetection {
    private Engine engine;
    private Map<String, DetectionResult> detectionCache;
    
    public EntityDetection(Engine engine) { this.engine = engine; }
    
    public void initialize() {
        registerDetectors();
    }
    
    public List<PlayerEntity> detectAllPlayers() {
        return engine.getAimbotManager().detectAllEntities();
    }
    
    private void registerDetectors() {
        new PlayerDetection(this);
        new WeaponDetection(this);
        new CrosshairPositionDetection(this);
        new DistanceCalculationDetection(this);
    }
}
