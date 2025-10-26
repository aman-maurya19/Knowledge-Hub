package aman.first.firstproject

import android.os.Bundle
import android.webkit.WebView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Artificial_intelligence : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_artificial_intelligence)
        
        val artificialintelligence = findViewById<WebView>(R.id.Artificial_intelligence)
        artificialintelligence.loadUrl("https://www.geeksforgeeks.org/artificial-intelligence/what-is-artificial-intelligence-ai/")


        
        

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun WebView(context: Int) {}
}

private fun Boolean.loadUrl(string: String) {}
