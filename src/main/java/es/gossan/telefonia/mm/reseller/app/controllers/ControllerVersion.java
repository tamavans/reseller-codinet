package es.gossan.telefonia.mm.reseller.app.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.info.BuildProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerVersion {

    @Autowired
    private BuildProperties buildProperties;

    @GetMapping("/version")
    public Map<String, String> version() {
        Map<String, String> map = new HashMap<String, String>();
        buildProperties.forEach(p -> {
            map.put(p.getKey(), p.getValue());
        });
        return map;

    }

}
