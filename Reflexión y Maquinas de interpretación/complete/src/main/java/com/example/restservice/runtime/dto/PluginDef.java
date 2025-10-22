// com/example/restservice/runtime/dto/PluginDef.java
package com.example.restservice.runtime.dto;

public class PluginDef {
    private String name;
    private String language; // "groovy"
    private String source;   // código
    private String sha256;   // opcional

    public String getName() { return name; }
    public String getLanguage() { return language; }
    public String getSource() { return source; }
    public String getSha256() { return sha256; }

    public void setName(String name) { this.name = name; }
    public void setLanguage(String language) { this.language = language; }
    public void setSource(String source) { this.source = source; }
    public void setSha256(String sha256) { this.sha256 = sha256; }
}