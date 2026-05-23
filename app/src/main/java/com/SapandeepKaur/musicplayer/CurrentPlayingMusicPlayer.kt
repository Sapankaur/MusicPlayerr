package com.SapandeepKaur.musicplayer

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class CurrentPlayingMusicPlayer : AppCompatActivity() {
    private var mediaPlayer: MediaPlayer? = null
    private lateinit var seekBar: SeekBar
    private lateinit var btnPlayPause: ImageView
    private lateinit var songTitle: TextView


    private var isPlaying = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.current_playing_music_player)

        btnPlayPause = findViewById(R.id.btnPlayPause)
        songTitle = findViewById(R.id.songTitle)
        seekBar = findViewById(R.id.seekBar)

        val copyrightText = intent.getStringExtra("copyright")
        val cCopyright: TextView = findViewById(R.id.cCopyright)
        cCopyright.text = copyrightText ?: ""

        val title = intent.getStringExtra("title")
        val btnBack: ImageView = findViewById(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }

        val resId = intent.getIntExtra("resId", -1)
        if (resId == -1) {
            Toast.makeText(this, "No song selected", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        songTitle.text = title

        mediaPlayer = MediaPlayer.create(this, resId)

        seekBar.max = mediaPlayer?.duration ?: 0

        btnPlayPause.setOnClickListener {
            if (isPlaying) {
                pauseSong()
            } else {
                playSong()
            }
        }

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) mediaPlayer?.seekTo(progress)
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        val btnNext: ImageView = findViewById(R.id.btnNext)
        val btnPrevious: ImageView = findViewById(R.id.btnPrevious)

        btnNext.setOnClickListener {
            Toast.makeText(this, "Next feature coming soon", Toast.LENGTH_SHORT).show()
        }

        btnPrevious.setOnClickListener {
            Toast.makeText(this, "Previous feature coming soon", Toast.LENGTH_SHORT).show()
        }
    }



    private fun playSong() {
        mediaPlayer?.start()
        isPlaying = true
        btnPlayPause.setImageResource(R.drawable.pause_button)
    }

    private fun pauseSong() {
        mediaPlayer?.pause()
        isPlaying = false
        btnPlayPause.setImageResource(R.drawable.ic_play)
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
    }