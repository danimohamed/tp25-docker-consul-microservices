package ma.emsi.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

/** Decouverte de voiture-service via Consul (pas d'URL en dur). */
@FeignClient(name = "voiture-service")
public interface VoitureClient {

    @GetMapping("/api/voitures/{id}")
    Map<String, Object> voiture(@PathVariable("id") Long id);
}