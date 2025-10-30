package cs5800hw5.proxy;

import java.util.List;

public class Driver {
    public static void main(String[] args) {
        SongService proxy = new SongServiceProxy();
        System.out.println("Search for song 6:");
        Song song = proxy.searchById(6);
        System.out.println(song);
        System.out.println("Search for song 6:");
        song = proxy.searchById(6);
        System.out.println(song);

        System.out.println();
        System.out.println("Search for song Cruel Summer:");
        List<Song> search = proxy.searchByTitle("Cruel Summer");
        System.out.println(search);
        System.out.println("Search for song Cruel Summer:");
        search = proxy.searchByTitle("Cruel Summer");
        System.out.println(search);

        System.out.println();
        System.out.println("Search for album Ye:");
        search = proxy.searchByAlbum("Ye");
        System.out.println(search);
        System.out.println("Search for album Ye:");
        search = proxy.searchByAlbum("Ye");
        System.out.println(search);
    }
}
