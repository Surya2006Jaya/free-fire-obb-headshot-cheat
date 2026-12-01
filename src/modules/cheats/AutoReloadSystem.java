package com.freefire.game.obb.headshot.modules.cheats;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class AutoReloadSystem {
    private Engine engine;
    private boolean enabled = true;
    private float reloadSpeedMultiplier = 1.0f;
    
    public AutoReloadSystem(Engine engine) { this.engine = engine; }
    
    public void initialize() {
        registerReloadCallbacks();
    }
    
    public void autoReload(PlayerEntity player, String weaponId) {
        if (!enabled || !player.hasWeapon()) return;
        
        int currentAmmo = player.getCurrentAmmo(weaponId);
        int magSize = player.getMagazineSize(weaponId);
        
        if (currentAmmo <= 0 && magSize > 0) {
            engine.getOBbManager().forceFullReload(player.getId());
        } else {
            engine.getOBbManager().addAmmoToCurrentWeapon(player.getId(), weaponId, currentAmmo + magSize);
        }
    }
    
    private void registerReloadCallbacks() {
        new AutoReload(this);
    }
}
