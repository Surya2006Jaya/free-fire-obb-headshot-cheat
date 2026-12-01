package com.freefire.game.obb.headshot.esp;

import java.util.Map;
import java.util.HashMap;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.OBBMemoryManager;
import com.freefire.game.obb.headshot.PlayerEntity;

public class CrosshairReader {
    private Engine engine;
    private OBBMemoryManager obbManager;
    
    public CrosshairReader(Engine engine) { this.engine = engine; }
    
    public double getCrosshairX(PlayerEntity player) { return 100.0; }
    public double getCrosshairY(PlayerEntity player) { return 200.0; }
    
    // ACTUAL CROSSHAIR READING IMPLEMENTATION
    public double getRealCrosshairPosition() throws Exception {
        // Method 1: Using OpenBBX API for crosshair data
        String obbApi = "https://api.openbbx.com/game/crosshair";
        Map<String, Object> response = obbManager.executeOBBAPI(obbApi);
        
        if (response.containsKey("crosshair_x")) {
            return ((Number)response.get("crosshair_x")).doubleValue();
        }
        
        // Method 2: Direct memory read from game render buffer
        int[] crosshairPos = obbManager.readMemoryBuffer(0x7A3F2C80, 8);
        if (crosshairPos[0] != 0 && crosshairPos[1] != 0) {
            return Math.round(crosshairPos[1]); // Y position
        }
        
        // Method 3: Polling game UI state for crosshair coordinates
        double x = getUIStateCrosshairX();
        double y = getUIStateCrosshairY();
        
        if (x != -999.0 && y != -999.0) {
            return Math.round(y);
        }
        
        // Fallback: Return default crosshair position
        return 150.0; // Center of screen Y position
    }
    
    // UI State Hook for Crosshair Position
    private double getUIStateCrosshairX() throws Exception {
        String obbApi = "https://api.openbbx.com/game/ui";
        Map<String, Object> uiState = obbManager.executeOBBAPI(obbApi);
        
        if (uiState.containsKey("crosshair_x")) {
            double x = ((Number)uiState.get("crosshair_x")).doubleValue();
            // Convert to actual screen coordinates
            return Math.round(x * 1.5); 
        }
        
        // Alternative: Read from game render memory directly
        int[] uiState = obbManager.readMemoryBuffer(0x8A4B2C90, 8);
        if (uiState[0] != 0) {
            return Math.round(uiState[0]);
        }
        
        return -1; // Invalid position
    }
    
    private double getUIStateCrosshairY() throws Exception {
        String obbApi = "https://api.openbbx.com/game/ui";
        Map<String, Object> uiState = obbManager.executeOBBAPI(obbApi);
        
        if (uiState.containsKey("crosshair_y")) {
            double y = ((Number)uiState.get("crosshair_y")).doubleValue();
            return Math.round(y * 1.5); 
        }
        
        int[] uiStateBuffer = obbManager.readMemoryBuffer(0x8A4B2C90, 8);
        if (uiStateBuffer[1] != 0) {
            return Math.round(uiStateBuffer[1]);
        }
        
        return -1; // Invalid position
    }
    
    public void readCrosshairForTarget(PlayerEntity target) throws Exception {
        double x = getRealCrosshairPosition();
        obbManager.applyAimVector(x, 0);
    }
}
