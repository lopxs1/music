package fatec.com.music.models;

import java.time.Duration;

public class Music {
    private Long id;
    private String name;
    private String artist;
    private String album;
    private Duration time;

    public Music(){

    }

    public Music(Long id, String name, String artist, String album, Duration time){
        this.id = id;
        this.name = name;
        this.artist = artist;
        this.album = album;
        this.time = time;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getArtist(){
        return artist;
    }

    public void setArtist(String artist){
        this.artist = artist;
    }

    public String getAlbum(){
        return album;
    }

    public void setAlbum(String album){
        this.album = album;
    }

    public Duration getTime(){
        return time;
    }

    public void setTime(Duration time){
        this.time = time;
    }
}
