package com.example.guidstarter;

import java.util.Locale;
import java.util.UUID;

public class GuidService {

    private final GuidProperties properties;

    public GuidService(GuidProperties properties) {
        this.properties = properties;
    }

    public String generate() {
        String uuid = UUID.randomUUID().toString();
        return properties.isUpperCase()
                ? uuid.toUpperCase(Locale.ROOT)
                : uuid;
    }
}
