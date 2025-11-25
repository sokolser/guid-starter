package com.example.guidstarter;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "guid.service")
public class GuidProperties {

    /**
     * Делать ли GUID верхним регистром.
     */
    private boolean upperCase = true;

    public boolean isUpperCase() {
        return upperCase;
    }

    public void setUpperCase(boolean upperCase) {
        this.upperCase = upperCase;
    }
}
