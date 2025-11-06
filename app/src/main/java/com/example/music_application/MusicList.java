package com.example.music_application;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

public class MusicList extends AppCompatActivity {

    ListView musicListView;
    TextView musicListTitle;

    // 🎶 Song titles
    String[] songs = {
            "Blinding Lights - The Weeknd",
            "Shape of You - Ed Sheeran",
            "Levitating - Dua Lipa",
            "Stay - Justin Bieber & The Kid LAROI",
            "Peaches - Justin Bieber ft. Daniel Caesar"
    };

    // 🎵 Matching raw resource IDs (Make sure these files exist in res/raw/)
    int[] songResIds = {
            R.raw.music,
            R.raw.shape_of_you,
            R.raw.levitating,
            R.raw.stay,
            R.raw.peaches
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music_list);

        musicListTitle = findViewById(R.id.musicListTitle);
        musicListView = findViewById(R.id.musicListView);

        // 🎧 Adapter for list
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, R.layout.itemsong, R.id.songName, songs
        );
        musicListView.setAdapter(adapter);

        // 🎵 Handle click event
        musicListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedSong = songs[position];
                int selectedResId = songResIds[position];

                Toast.makeText(MusicList.this, "Playing: " + selectedSong, Toast.LENGTH_SHORT).show();

                // 👉 Go to Music Player page (MainActivity)
                Intent intent = new Intent(MusicList.this, MainActivity.class);
                intent.putExtra("songTitle", selectedSong);
                intent.putExtra("songResId", selectedResId);
                startActivity(intent);
            }
        });
    }
}
