package com.freefire.game.obb.headshot.core.aimbot;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class AimbotManager {
    private Engine engine;
    private List<TargetingStrategy> strategies;
    
    public AimbotManager(Engine engine) {
        this.engine = engine;
        this.strategies = new ArrayList<>();
    }
    
    public void initialize() {
        this.strategies.add(new CrosshairBasedTargeting(this));
        this.strategies.add(new BoneBasedTargeting(this));
        this.strategies.add(new HeadshotPrediction(this));
    }
    
    public void detectPlayers() {
        for (PlayerEntity player : engine.getPlayers()) {
            if (player.isHostile()) {
                strategies.forEach(strategy -> strategy.onPlayerDetected(player));
            }
        }
    }
    
    public void calculateTargeting() {
        List<PlayerEntity> validTargets = getValidTargets();
        
        for (PlayerEntity target : validTargets) {
            strategies.forEach(strategy -> 
                strategy.applyAim(target, engine.getRecoilControl())
            );
        }
    }
    
    public List<PlayerEntity> getValidTargets() {
        return engine.getPlayers().stream()
            .filter(p -> p.isHostile() && p.isInRange(50))
            .collect(java.util.stream.Collectors.toList());
    }
}
