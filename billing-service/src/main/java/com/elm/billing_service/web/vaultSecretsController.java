package com.elm.billing_service.web;

import com.elm.billing_service.config.vaultConfig;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor
@RestController
public class vaultSecretsController {
    private vaultConfig vaultConfig;

    @GetMapping("/vault-data")
    public Map<String,String> getVaultData() {
        Map<String,String> map=new HashMap<>();
        map.put("apiKey",vaultConfig.getSecret());
        return map;
    }
}
