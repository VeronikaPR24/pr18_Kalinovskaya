package com.example.pr19

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun onClick(view: View) {
        Snackbar.make(view, "Вы нажали кнопку", Snackbar.LENGTH_LONG).show()
    }

    fun onClick2(view: View) {
        var snackbar = Snackbar.make(view, "Hello Android", Snackbar.LENGTH_LONG);
        snackbar.setAction("Next...", View.OnClickListener() {
            Snackbar.make(view, "clicked!", Snackbar.LENGTH_LONG).show()
        })
        snackbar.setActionTextColor(Color.BLUE);
    }
}