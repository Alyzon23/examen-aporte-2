package com.techsolutions.alyzon.client;

import com.techsolutions.alyzon.dto.ApellidoResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "egas")
public interface EgasClient {

    @GetMapping("/apellidos/{id}")
    ApellidoResponseDTO getApellidoById(@PathVariable Long id);
}
