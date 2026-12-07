package ma.emsi.voiture;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/voitures")
public class VoitureController {

    private final VoitureRepository repository;

    public VoitureController(VoitureRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Voiture> all() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Voiture one(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Voiture create(@RequestBody Voiture voiture) {
        return repository.save(voiture);
    }
}