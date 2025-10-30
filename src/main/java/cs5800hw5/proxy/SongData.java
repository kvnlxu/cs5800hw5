package cs5800hw5.proxy;

import java.util.ArrayList;
import java.util.List;

public class SongData {
    public static final List<Song> songs = new ArrayList<Song>() {{
        add(new Song(1, "I Thought About Killing You", "Kanye West", "Ye", 0));
        add(new Song(2, "Yikes", "Kanye West", "Ye", 0));
        add(new Song(3, "All Mine", "Kanye West", "Ye", 0));
        add(new Song(4, "Wouldn't Leave", "Kanye West", "Ye", 0));
        add(new Song(5, "No Mistakes", "Kanye West", "Ye", 0));
        add(new Song(6, "Ghost Town", "Kanye West", "Ye", 0));
        add(new Song(7, "Violent Crimes", "Kanye West", "Ye", 0));
        add(new Song(8, "Cruel Summer", "Taylor Swift", "Lover", 0));
    }};
}
