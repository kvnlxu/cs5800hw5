package cs5800hw5.proxy;

import java.util.ArrayList;
import java.util.List;

public class SongServiceImpl implements SongService {
    private final List<Song> songs;

    public SongServiceImpl(){
        this.songs = SongData.songs;
    }

    public Song searchById(Integer songId) {
        try {
            Thread.sleep(1000);
        } catch (Exception e) {}

        for (Song song : songs) {
            if (song.getId() == songId) {
                return song;
            }
        }
        return null;
    }

    public List<Song> searchByTitle(String title) {
        try {
            Thread.sleep(1000);
        } catch (Exception e) {}

        List<Song> searchResult = new ArrayList<>();
        for (Song song : songs) {
            if (song.getTitle().contains(title)) {
                searchResult.add(song);
            }
        }
        return searchResult;
    }
    public List<Song> searchByAlbum(String album) {
        try {
            Thread.sleep(1000);
        } catch (Exception e) {}

        List<Song> searchResult = new ArrayList<>();
        for (Song song : songs) {
            if (song.getAlbum().contains(album)) {
                searchResult.add(song);
            }
        }
        return searchResult;
    }
}
