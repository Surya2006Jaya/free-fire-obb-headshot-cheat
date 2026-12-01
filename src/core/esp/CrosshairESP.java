package com.freefire.game.obb.headshot.esp;

import java.util.ArrayList;
import java.util.List;
import java.awt.Color;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.OBBMemoryManager;
import com.freefire.game.obb.headshot.PlayerEntity;

public class CrosshairESP {
    private Engine engine;
    private OBBMemoryManager obbManager;
    private boolean enabled = true;
    
    public CrosshairESP(Engine engine) { this.engine = engine; }
    
    public void initialize() { 
        new CrosshairReader(this); 
    }
    
    public void renderCrosshair(PlayerEntity player) {
        if (!enabled || !player.isAlive()) return;
        
        double crosshairX = 100.0, crosshairY = 200.0; // Default position
        
        int x = (int)Math.round(crosshairX);
        int y = (int)Math.round(crosshairY);
        
        obbManager.drawBox(x, y, 30, 5, Color.GREEN, 1.0f);
    }
}
