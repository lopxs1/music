package fatec.com.music.controllers;

import java.util.ArrayList;
import java.time.Duration;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import fatec.com.music.models.Music;

@RestController
@RequestMapping("/music")
public class MusicController {

    private ArrayList<Music> musics = new ArrayList<>();

    public MusicController() {
        // Exemplo 1: Usando minutos e segundos (O mais intuitivo)
        Music m1 = new Music(1L, "Bohemian Rhapsody", "Queen", "A Night at the Opera",
                Duration.ofMinutes(5).plusSeconds(55));

        // Exemplo 2: Usando apenas o total de segundos
        Music m2 = new Music(2L, "Blinding Lights", "The Weeknd", "After Hours", Duration.ofSeconds(200));

        // Exemplo 3: Usando o formato padrão ISO-8601 (PT3M20S = Period of Time: 3
        // Minutes, 20 Seconds)
        Music m3 = new Music(3L, "Shape of You", "Ed Sheeran", "÷ (Divide)", Duration.parse("PT3M53S"));

        musics.add(m1);
        musics.add(m2);
        musics.add(m3);
    }

    @GetMapping("/{id}")
    public Music getProductById(@PathVariable long id) {
        return musics
                .stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @GetMapping
    public ArrayList<Music> getMusics() {
        return musics;
    }

    @PostMapping
    public Music addMusic(@RequestBody Music music) {
        musics.add(music);
        return music;
    }
}
