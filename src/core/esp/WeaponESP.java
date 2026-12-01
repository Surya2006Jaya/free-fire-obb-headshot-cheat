package com.freefire.game.obb.headshot.core.esp;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class WeaponESP {
    private Engine engine;
    
    public WeaponESP(Engine engine) { this.engine = engine; }
    
    public void renderPlayerBox(PlayerEntity player, boolean visible) {
        if (!visible || !player.hasWeapon()) return;
        
        int x = (int)player.getX();
        int y = (int)player.getY();
        int z = (int)player.getZ();
        
        String weaponName = player.getWeapon().getName();
        int iconSize = 40;
        
        engine.getOBbManager().drawWeaponIcon(x, y - 20, z, weaponName, iconSize);
    }
}
