// com/example/restservice/runtime/dto/PluginCatalog.java
package com.example.restservice.runtime.dto;
import java.util.List;

public class PluginCatalog {
    private List<PluginDef> plugins;
    public List<PluginDef> getPlugins() { return plugins; }
    public void setPlugins(List<PluginDef> plugins) { this.plugins = plugins; }
}


