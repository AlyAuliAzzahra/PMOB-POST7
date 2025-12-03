package com.alya.pmob_post7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.alya.pmob_post7.databinding.ActivityDetailBinding
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title") ?: ""
        val releaseDate = intent.getStringExtra("releaseDate") ?: ""
        val cover = intent.getStringExtra("cover") ?: ""
        val description = intent.getStringExtra("description") ?: ""

        Glide.with(this)
            .load(cover)
            .into(binding.imgCoverDetail)

        binding.txtTitleDetail.text = title
        binding.txtSubtitleDetail.text = title
        binding.txtReleaseDetail.text = releaseDate
        binding.txtDescDetail.text = description
    }
}
