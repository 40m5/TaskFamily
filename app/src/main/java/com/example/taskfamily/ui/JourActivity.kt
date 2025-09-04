package com.example.taskfamily.ui

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.taskfamily.R
import com.example.taskfamily.adapter.JourPagerAdapter
import java.util.*

class JourActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var buttonRetourAccueil: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_jour_viewpager)

        // Initialisation du ViewPager avec la liste des jours directement
        viewPager = findViewById(R.id.viewPagerJour)
        viewPager.adapter = JourPagerAdapter(
            this,
            listOf("lundi", "mardi", "mercredi", "jeudi", "vendredi", "samedi", "dimanche")
        )

        // Détermination de l'index du jour actuel
        val indexJour = when (Calendar.getInstance().get(Calendar.DAY_OF_WEEK)) {
            Calendar.MONDAY -> 0
            Calendar.TUESDAY -> 1
            Calendar.WEDNESDAY -> 2
            Calendar.THURSDAY -> 3
            Calendar.FRIDAY -> 4
            Calendar.SATURDAY -> 5
            Calendar.SUNDAY -> 6
            else -> 0
        }

        // Afficher automatiquement le jour actuel
        viewPager.currentItem = indexJour

        // Gestion du bouton retour à l'accueil
        buttonRetourAccueil = findViewById(R.id.buttonRetourAccueil)
        buttonRetourAccueil.setOnClickListener {
            finish()
        }
    }
}

