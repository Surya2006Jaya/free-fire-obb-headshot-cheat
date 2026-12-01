package com.freefire.game.obb.headshot.core.recoil;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class RecoilControl {
    private Engine engine;
    private List<RecoilStrategy> strategies;
    
    public RecoilControl(Engine engine) { 
        this.engine = engine;
        this.strategies = new ArrayList<>();
    }
    
    public void initialize() {
        this.strategies.add(new CShapeRecoil(this));
        this.strategies.add(new KickUpRecoil(this));
        this.strategies.add(new PatternBasedRecoil(this));
    }
    
    public void applyRecoilCompensation() {
        List<PlayerEntity> activeTargets = engine.getAimbotManager().getValidTargets();
        
        if (activeTargets.isEmpty()) return;
        
        strategies.forEach(strategy -> 
            strategy.apply(engine, activeTargets)
        );
    }
}
