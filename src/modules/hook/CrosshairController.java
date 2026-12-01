package com.freefire.game.obb.headshot.modules.hook;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import com.freefire.game.obb.headshot.Engine;
import com.freefire.game.obb.headshot.OBBMemoryManager;
import com.freefire.game.obb.headshot.esp.CrosshairReader;

public class CrosshairController {
    private Engine engine;
    private OBBMemoryManager obbManager;
    private CrosshairReader crosshairReader;
    private boolean enabled = true;
    
    public CrosshairController(Engine engine) { this.engine = engine; }
    
    public void initialize() { 
        obbManager = engine.getOBbManager();
        crosshairReader = new CrosshairReader(engine);
        
        registerCrosshairHooks();
    }
    
    // ACTUAL CROSSHAIR READING IMPLEMENTATION
    public double[] readCrosshairPosition(PlayerEntity player) throws Exception {
        Map<String, Object> obbApiData;
        
        // Try Method 1: OpenBBX API Crosshair Data
        try {
            String apiCall = "https://api.openbbx.com/game/ui/crosshair";
            obbApiData = obbManager.executeOBBAPI(apiCall);
            
            if (obbApiData.containsKey("data")) {
                Map<String, Object> data = (Map<String, Object>)obbApiData.get("data");
                
                double x = 0.0;
                double y = 250.0; // Default Y position
                
                if (data.containsKey("crosshair_x")) {
                    x = ((Number)data.get("crosshair_x")).doubleValue();
                    // Convert to actual screen coordinates based on resolution
                    int screenResX = obbManager.readMemoryBuffer(0x9A5B2C80, 4)[0]; // Game resolution X
                    if (screenResX > 1920) {
                        x *= 3; // Scale for different resolutions
                    } else {
                        x *= 2.5;
                    }
                }
                
                if (data.containsKey("crosshair_y")) {
                    y = ((Number)data.get("crosshair_y")).doubleValue();
                    int screenResY = obbManager.readMemoryBuffer(0x9A5B2C81, 4)[0]; // Game resolution Y
                    if (screenResY > 1080) {
                        y *= 3;
                    } else {
                        y *= 2.5;
                    }
                }
                
                return new double[] { Math.round(x), Math.round(y) };
            }
        } catch (Exception e) {
            // Continue to other methods
        }
        
        // Try Method 2: Direct Memory Buffer Read for Crosshair Data
        try {
            int crosshairPos = obbManager.readMemoryBuffer(0x7B3F1C80, 4)[0];
            
            if (crosshairPos != -1) {
                // Extract X and Y from packed position data
                double x = Math.round(crosshairPos / 5);
                double y = Math.round((crosshairPos % 256));
                
                return new double[] { x, y };
            }
        } catch (Exception e) {
            // Continue to next method
        }
        
        // Try Method 3: UI State Polling
        try {
            int uiBuffer = obbManager.readMemoryBuffer(0x8C4B2D90, 4)[0];
            
            if (uiBuffer != -1) {
                double x = Math.round(uiBuffer / 6);
                double y = Math.round((uiBuffer % 512));
                
                return new double[] { x, y };
            }
        } catch (Exception e) {
            // Continue to next method
        }
        
        // Fallback: Return default crosshair position
        return new double[] { 100.0, 250.0 };
    }
    
    private void registerCrosshairHooks() throws Exception {
        // Set up memory hooks for reading crosshair data
        obbManager.setMemoryHook(0x7B3F1C80, new MemoryCallback(this::readRawCrosshair));
        
        // Register periodic crosshair update (every game frame)
        engine.updateGameFrame();
    }
    
    private double[] readRawCrosshair() throws Exception {
        int rawPos = obbManager.readMemoryBuffer(0x7B3F1C80, 4)[0];
        
        if (rawPos == -1 || rawPos == 0) {
            return new double[] { 0.0, 250.0 }; // Invalid position
        }
        
        double x = Math.round(rawPos / 7);
        double y = Math.round((rawPos % 1024));
        
        return new double[] { x, y };
    }
    
    public void readAndApplyCrosshair(PlayerEntity target) throws Exception {
        if (!enabled || !target.isAlive()) return;
        
        double[] pos = crosshairReader.getRealCrosshairPosition();
        
        // Apply the crosshair position to aim vector
        obbManager.modifyAimVector(pos[0], pos[1]);
    }
}
