package com.SapandeepKaur.musicplayer

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ArrayAdapter
import android.widget.ListView
import android.content.Intent


class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    data class Song(
        val title: String,
        val resId: Int,
        val copyright: String,
    )
    private val songList = listOf(
        Song("Luke-Berg-Tropical-Soul.mp3", R.raw.song1, "Tropical Soul by Luke Bergs | https://soundcloud.com/bergscloud/\n" +
                "Music promoted by https://www.chosic.com/free-music/all/\n" +
                "Creative Commons CC BY-SA 3.0\n" +
                "https://creativecommons.org/licenses/by-sa/3.0/\n"),
        Song("Maxkomusic-Heroism.mp3", R.raw.song2, "Heroism by MaxKoMusic | https://maxkomusic.com/\n" +
                "Music promoted by https://www.chosic.com/free-music/all/\n" +
                "Creative Commons Attribution-ShareAlike 3.0 Unported\n" +
                "https://creativecommons.org/licenses/by-sa/3.0/deed.en_US "),
        Song("Powerful-Trap.mp3", R.raw.song3, "Powerful Trap Beat | Strong by Alex-Productions | https://onsound.eu/\n" +
                "Music promoted by https://www.chosic.com/free-music/all/\n" +
                "Creative Commons CC BY 3.0\n" +
                "https://creativecommons.org/licenses/by/3.0/\n" +
                " ")
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.songListView)

        val songTitles = songList.map {it.title}

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            songTitles
        )

        listView.adapter = adapter

       listView.setOnItemClickListener { _, _, position, _ ->
           val selectedSong = songList[position]
           val intent = Intent(this@MainActivity, CurrentPlayingMusicPlayer::class.java)
           intent.putExtra("title", selectedSong.title)
           intent.putExtra("resId", selectedSong.resId)
           intent.putExtra("copyright", selectedSong.copyright)

           startActivity(intent)
       }
    }
}