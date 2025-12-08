package leyva.orlando.thecheezery_leyvaOrlando

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import leyva.orlando.thecheezery_leyvaOrlando.R
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val button: Button = findViewById(R.id.button_get_started) as Button

        button.setOnClickListener {

            var intent: Intent = Intent (this, RegisterActivity::class.java)
            startActivity(intent)


            }

    }

}