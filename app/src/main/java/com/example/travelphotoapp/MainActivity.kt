package com.example.travelphotoapp

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    var currentImage= 0
    lateinit var image: ImageView
    var places= arrayOf("France", "North Macedonia", "Montenegro", "Albania", "Estonia")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val next= findViewById<ImageButton>(R.id.btnNext)
        val prev= findViewById<ImageButton>(R.id.btnPrev)
        val placeName= findViewById<TextView>(R.id.tvName)

        next.setOnClickListener {
            var idCurrentImageStrings= "pic$currentImage"

            //I have to get the integer adrees associatedwith each view
            var idCurrentImageInt= this.resources.getIdentifier(idCurrentImageStrings, "id", packageName)
            image= findViewById(idCurrentImageInt)

            image.alpha= 0f

            currentImage= (5+currentImage+1)%5
            var idImageToShowstring= "pic"+currentImage
            var idImageToShowString= this.resources.getIdentifier(idImageToShowstring, "id", packageName)
            image= findViewById(idImageToShowString)
            image.alpha= 1f

            placeName.text= places[currentImage]

        }


        prev.setOnClickListener {
            var idCurrentImageStrings= "pic$currentImage"

            //I have to get the integer adrees associatedwith each view
            var idCurrentImageInt= this.resources.getIdentifier(idCurrentImageStrings, "id", packageName)
            image= findViewById(idCurrentImageInt)

            image.alpha= 0f

            currentImage= (5+currentImage-1)%5
            var idImageToShowstring= "pic"+currentImage
            var idImageToShowString= this.resources.getIdentifier(idImageToShowstring, "id", packageName)
            image= findViewById(idImageToShowString)
            image.alpha= 1f

        }
    }
}