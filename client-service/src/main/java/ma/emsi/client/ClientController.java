package ma.emsi.client;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientRepository repository;
    private final VoitureClient voitureClient;

    public ClientController(ClientRepository repository, VoitureClient voitureClient) {
        this.repository = repository;
        this.voitureClient = voitureClient;
    }

    @GetMapping
    public List<Client> all() {
        return repository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Client create(@RequestBody Client client) {
        return repository.save(client);
    }

    @GetMapping("/{id}/voiture")
    public Map<String, Object> voitureDuClient(@PathVariable Long id) {
        Client client = repository.findById(id).orElseThrow();
        return Map.of("client", client.getNom() + " " + client.getPrenom(),
                "voiture", voitureClient.voiture(client.getVoitureId()));
    }
}