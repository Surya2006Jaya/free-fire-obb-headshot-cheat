package com.freefire.game.obb.headshot.modules.ui.api;

import java.util.List;
import com.freefire.game.obb.headshot.Engine;

public class UiApi {
    private Engine engine;
    
    public UiApi(Engine engine) { this.engine = engine; }
    
    public void initialize() {
        registerEndpoints();
    }
    
    public List<String> getAvailableCommands() { return engine.getOBbManager().getCommandList(); }
    public String executeCommand(String command) { return engine.executeCommand(command); }
    public boolean isFeatureEnabled(String featureName) { return engine.isFeatureEnabled(featureName); }
    public void toggleFeature(String featureName, boolean enabled) { 
        if (enabled) engine.getOBbManager().enableFeature(featureName);
        else engine.getOBbManager().disableFeature(featureName);
    }
    
    private void registerEndpoints() {
        new CommandEndpoint(this);
        new FeatureToggleEndpoint(this);
        new StatusEndpoint(this);
    }
}
