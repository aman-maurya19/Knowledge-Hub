package aman.first.firstproject

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.compose.material3.Button
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    @SuppressLint("WrongViewCast")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

         val button = findViewById<Button>(R.id.call)
         val appdevelopment = findViewById<CardView>(R.id.app)
         val webdevelopment = findViewById<CardView>(R.id.web)
         val iosdevelopment = findViewById<CardView>(R.id.IOS)
         val machinelearning = findViewById<CardView>(R.id.ML)
         val artificialintelligence = findViewById<CardView>(R.id.Ai)
         val softwaredevelopment = findViewById<CardView>(R.id.Software)


        button.setOnClickListener {
            Intent(Intent.ACTION_CALL).apply {
                data = Uri.parse("tel:956519635")
                startActivity(this)
            }

        }

        appdevelopment.setOnClickListener {
            val intent = Intent(this, Android_development::class.java)
            startActivity(intent)

        }

        webdevelopment.setOnClickListener {
            val intent = Intent(this, Web_development::class.java)
            startActivity(intent)


        }

        iosdevelopment.setOnClickListener {
            val intent = Intent(this, IOS_development::class.java)
            startActivity(intent)


        }

        machinelearning.setOnClickListener {
            val intent = Intent(this, Machine_Learninng::class.java)
            startActivity(intent)


        }

        artificialintelligence.setOnClickListener {
            val intent = Intent(this, Artificial_intelligence::class.java)
            startActivity(intent)

        }

        softwaredevelopment.setOnClickListener {
            val intent = Intent(this, Softwere_development::class.java)
            startActivity(intent)

        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}