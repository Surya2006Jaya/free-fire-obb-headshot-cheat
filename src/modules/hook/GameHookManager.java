package com.freefire.game.obb.headshot.modules.hook;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import com.freefire.game.obb.headshot.Engine;

public class GameHookManager {
    private Engine engine;
    private List<String> activeHooks;
    
    public GameHookManager(Engine engine) { this.engine = engine; }
    
    public void initialize() {
        registerDefaultHooks();
    }
    
    public boolean isHookActive(String hookName) { return activeHooks.contains(hookName); }
    
    public void activateHook(String hookName) { 
        if (!activeHooks.contains(hookName)) {
            activeHooks.add(hookName);
            engine.getOBbManager().applyGameHook(hookName);
        }
    }
    
    public void deactivateHook(String hookName) { 
        if (activeHooks.contains(hookName)) {
            activeHooks.remove(hookName);
            engine.getOBbManager().removeGameHook(hookName);
        }
    }
    
    private void registerDefaultHooks() {
        new PlayerPositionHook(this);
        new CrosshairPositionHook(this);
        new WeaponStateHook(this);
        new HealthStateHook(this);
    }
}
