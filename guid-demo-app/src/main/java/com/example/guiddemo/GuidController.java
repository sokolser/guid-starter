package com.example.guiddemo;

import com.example.guidstarter.GuidService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GuidController {

    private final GuidService guidService;

    public GuidController(GuidService guidService) {
        this.guidService = guidService;
    }

    @GetMapping("/guid")
    public ResponseEntity<String> generateGuid() {
        return ResponseEntity.ok(guidService.generate());
    }
}
