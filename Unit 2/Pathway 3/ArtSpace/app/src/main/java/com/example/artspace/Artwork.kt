package com.example.artspace

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Artwork(
    @DrawableRes val imageResourceId: Int,
    @StringRes val title: Int,
    @StringRes val author: Int,
    @StringRes val yearCreated: Int
){
    fun getTitle() {

    }
}

fun getArtwork(id: Int): Artwork {
    return when (id) {
        1 -> Artwork(
            R.drawable.mona_lisa__by_leonardo_da_vinci__from_c2rmf_retouched_jpg,
            R.string.title_mona_lisa,
            R.string.author_leonardo_da_vinci,
            R.string.year_mona_lisa)
        2 -> Artwork(
            R.drawable.van_gogh___starry_night___google_art_project,
            R.string.title_starry_night,
            R.string.author_van_gogh,
            R.string.year_starry_night,
        )
        else -> Artwork(
            R.drawable.piet_mondriaan__1930___mondrian_composition_ii_in_red__blue__and_yellow,
            R.string.title_composition_ii_in_red__blue__and_yellow,
            R.string.author_piet_mondriaan,
            R.string.year_1930,
        )
    }
}