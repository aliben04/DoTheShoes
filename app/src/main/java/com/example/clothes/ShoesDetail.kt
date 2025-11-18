package com.example.clothes

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.clothes.classes.Shoes
import com.example.clothes.databinding.ShoesDetailActivityBinding
import com.example.clothes.service.ShoesService
import com.google.android.material.appbar.MaterialToolbar

class ShoesDetail: AppCompatActivity() {
    private lateinit var binding: ShoesDetailActivityBinding
    private lateinit var image: ImageView
    private lateinit var name: TextView
    private lateinit var brand: TextView
    private lateinit var categor: TextView
    private lateinit var materiel: TextView
    private lateinit var description: TextView
    lateinit var shoes: ShoesService
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        binding = ShoesDetailActivityBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Shoe Details"

        image=findViewById(R.id.shoes_image_d)
        name=findViewById(R.id.shoes_name_d)
        brand=findViewById(R.id.shoes_brande_d)
        description=findViewById(R.id.description_d)
        categor=findViewById(R.id.catego_d)
        materiel=findViewById(R.id.mater_d)

        val intent= intent
        shoes= ShoesService.instance!!
        val idString = intent.getStringExtra("id")

        val s: Shoes? =
            if (!idString.isNullOrEmpty()) {
                try {
                    shoes.findById_shoes(idString.toInt())
                } catch (e: NumberFormatException) {
                    null
                }
            } else {
                null
            }

        if (s != null) {
            image.setImageResource(s.photo)
            name.text = s.name
            brand.text = s.brand
            description.text = s.description
            categor.text = s.category
            materiel.text = s.material

            supportActionBar?.title = s.name
        } else {
            Toast.makeText(this, "Shoe not found", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.shoes_menu, menu)
        return true
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.share -> {
                shareApp()
                true
            }
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
    private fun shareApp() {
        val shoeName = name.text.toString()
        val msg = "Check out these amazing $shoeName shoes! 👟\n\n" +
                "Perfect for your collection! Download the app now."

        val intent = Intent(Intent.ACTION_SEND)
        intent.type = "text/plain"
        intent.putExtra(Intent.EXTRA_SUBJECT, "Amazing Shoes: $shoeName")
        intent.putExtra(Intent.EXTRA_TEXT, msg)
        startActivity(Intent.createChooser(intent, "Share Shoe Details"))
    }
}