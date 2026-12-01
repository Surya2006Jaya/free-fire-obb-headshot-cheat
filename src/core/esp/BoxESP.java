package com.freefire.game.obb.headshot.core.esp;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.PlayerEntity;

public class BoxESP {
    private Engine engine;
    
    public BoxESP(Engine engine) { this.engine = engine; }
    
    public void renderPlayerBox(PlayerEntity player, boolean visible) {
        if (!visible) return;
        
        int x = (int)player.getX();
        int y = (int)player.getY();
        int z = (int)player.getZ();
        
        int width = 100;
        int height = 50;
        int depth = 30;
        
        engine.getOBbManager().drawBox(x, y, z, width, height, depth);
    }
}
