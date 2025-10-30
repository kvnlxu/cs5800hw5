package cs5800hw5.proxy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SongServiceProxy implements SongService {
    private final Map<Integer, Song> songById;
    private final Map<String, List<Song>> songsByTitle;
    private final Map<String, List<Song>> songsByAlbum;
    private final SongService songService;

    public SongServiceProxy() {
        songById = new HashMap<>();
        songsByTitle = new HashMap<>();
        songsByAlbum = new HashMap<>();
        songService = new SongServiceImpl();
    }

    public Song searchById(Integer songId) {
        if (!songById.containsKey(songId)) {
            songById.put(songId, songService.searchById(songId));
        }
        return songById.get(songId);
    }

    public List<Song> searchByTitle(String title) {
        if (!songsByTitle.containsKey(title)) {
            songsByTitle.put(title, songService.searchByTitle(title));
        }
        return songsByTitle.get(title);
    }

    public List<Song> searchByAlbum(String album) {
        if (!songsByAlbum.containsKey(album)) {
            songsByAlbum.put(album, songService.searchByAlbum(album));
        }
        return songsByAlbum.get(album);
    }

}
