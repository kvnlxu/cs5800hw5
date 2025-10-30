package cs5800hw5.proxy;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;
import static org.junit.Assert.assertTrue;

public class TestSongServiceProxy {
    @Test
    public void testSearchById(){
        SongService songService = new SongServiceProxy();
        assertEquals(1, songService.searchById(1).getId());
        assertEquals(2, songService.searchById(2).getId());
        assertNull(songService.searchById(99999));
    }

    @Test
    public void testSearchByTitle(){
        SongService songService = new SongServiceProxy();
        List<Song> searchResult = songService.searchByTitle("Test");
        for  (Song song : searchResult) {
            assertTrue(song.getTitle().contains("Test"));
        }
        searchResult = songService.searchByTitle("Ghost");
        for  (Song song : searchResult) {
            assertTrue(song.getTitle().contains("Ghost"));
        }
    }

    @Test
    public void testSearchByAlbum(){
        SongService songService = new SongServiceProxy();
        List<Song> searchResult = songService.searchByAlbum("Test");
        for  (Song song : searchResult) {
            assertTrue(song.getAlbum().contains("Test"));
        }
        searchResult = songService.searchByAlbum("Ye");
        for  (Song song : searchResult) {
            assertTrue(song.getAlbum().contains("Ye"));
        }
    }
}
