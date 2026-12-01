package com.freefire.game.obb.headshot.modules.core;

import java.util.List;
import java.util.ArrayList;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class AutoFireSystem {
    private Engine engine;
    private boolean enabled = true;
    private float fireRateMultiplier = 1.0f;
    private int fireIntervalMs = 50;
    
    public AutoFireSystem(Engine engine) { this.engine = engine; }
    
    public void initialize() {
        registerFireCallbacks();
    }
    
    public void autoFire(PlayerEntity target, String weaponId) {
        if (!enabled || !target.isAlive()) return;
        
        int currentAmmo = getCurrentAmmo(target.getId(), weaponId);
        int magSize = getMagazineSize(weaponId);
        
        if (currentAmmo <= 0 && magSize > 0) {
            engine.getOBbManager().forceFullReload(target.getId());
        } else {
            fireWeapon(target.getId(), weaponId, currentAmmo + magSize);
        }
    }
    
    private void registerFireCallbacks() {
        new AutoFire(this);
    }
}
