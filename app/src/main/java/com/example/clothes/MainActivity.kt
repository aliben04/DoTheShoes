package com.example.clothes

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.clothes.adapter.ShoesAdapter
import com.example.clothes.classes.Shoes
import com.example.clothes.service.ShoesService
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity(), AdapterView.OnItemClickListener {
    private lateinit var fs: ShoesService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        fs=ShoesService.instance!!
        val liste=findViewById<ListView>(R.id.listView)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        fs.add_shoes(
            Shoes(
                "RUNNING SNEAKERS",
                "SportBrand",
                42.0,
                4,
                89.99,
                R.drawable.running,
                "Mesh and Rubber",
                "Comfortable running shoes for daily exercise and sports activities",
                "Running Shoes"
            )
        )
        fs.add_shoes(
            Shoes(
                "AIR JORDAN 1",
                "Jordan",
                43.0,
                6,
                129.99,
                R.drawable.jordan,

                "Leather and Rubber",
                "Classic basketball shoes with iconic design and superior ankle support",
                "Basketball Shoes"
            )
        )

// 3. Casual Sneakers
        fs.add_shoes(
            Shoes(
                "CLASSIC CANVAS",
                "Converse",
                41.0,
                8,
                49.99,
                R.drawable.converse,
                "Canvas and Rubber",
                "Timeless casual sneakers perfect for everyday wear",
                "Casual Shoes"
            )
        )

// 4. Formal Shoes
        fs.add_shoes(
            Shoes(
                "LEATHER OXFORD",
                "Clarks",
                42.5,
                3,
                149.99,
                R.drawable.clarks,

                "Genuine Leather",
                "Elegant formal shoes for business and special occasions",
                "Formal Shoes"
            )
        )

// 5. Hiking Boots
        fs.add_shoes(
            Shoes(
                "TRAIL EXPLORER",
                "Salomon",
                44.0,
                5,
                119.99,
                R.drawable.salomon,

                "Suede and Rubber",
                "Waterproof hiking boots with excellent grip for outdoor adventures",
                "Hiking Boots"
            )
        )

// 6. Sandals
        fs.add_shoes(
            Shoes(
                "COMFORT SANDALS",
                "Birkenstock",
                43.0,
                7,
                79.99,
                R.drawable.birkenstock,

                "Suede and Cork",
                "Comfortable sandals with orthopedic footbed for all-day wear",
                "Sandals"
            )
        )

// 7. Soccer Cleats
        fs.add_shoes(
            Shoes(
                "SPEED MERcurIAL",
                "Adidas",
                42.5,
                4,
                159.99,
                R.drawable.adidas,

                "Synthetic Leather",
                "Professional soccer cleats with enhanced ball control and speed",
                "Soccer Cleats"
            )
        )

// 8. Skate Shoes
        fs.add_shoes(
            Shoes(
                "SKATE PRO VANS",
                "Vans",
                42.0,
                6,
                69.99,
                R.drawable.vans,

                "Suede and Canvas",
                "Durable skate shoes with reinforced toe cap for skateboarding",
                "Skate Shoes"
            )
        )

// 9. High Heels
        fs.add_shoes(
            Shoes(
                "SAMBA CLASSIC",
                "Adidas",
                42.0,
                6,
                89.99,
                R.drawable.samba,
                "Leather and Rubber",
                "Iconic indoor football shoes now street style staple",
                "Lifestyle Sneakers"
            )
        )


// 10. Winter Boots
        fs.add_shoes(
            Shoes(
                "ARCTIC WARMTH",
                "Timberland",
                43.0,
                3,
                179.99,
                R.drawable.timberland,

                "Leather and Wool",
                "Insulated winter boots with superior warmth for cold weather",
                "Winter Boots"
            )
        )

//        Log.d("Liste Shoes",fs.findAll_shoes().toString());
        liste.adapter= ShoesAdapter(this, fs.findAll_shoes())
        liste.onItemClickListener= this
    }
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.shoes_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val intent = Intent(Intent.ACTION_SEND)
        intent.type = "text/plain"
        intent.putExtra(Intent.EXTRA_SUBJECT, "👟 Discover Amazing Shoes Collection!")
        intent.putExtra(Intent.EXTRA_TEXT, "Check out this awesome shoes app with the latest collections and brands! 🎯\n\nDownload now and get 10% off your first order! 🛍️")
        startActivity(Intent.createChooser(intent, "Share this App"))
        return super.onOptionsItemSelected(item)
    }

    override fun onItemClick(adapterView: AdapterView<*>?, view: View, position: Int, l: Long) {
            val shoesList = fs.findAll_shoes()
            if (position < shoesList.size) {
                val selectedShoe = shoesList[position]
                val intent = Intent(this, ShoesDetail::class.java)
                intent.putExtra("id", selectedShoe.id.toString())
                startActivity(intent)

            } else {
                Toast.makeText(this, "Error: Shoe not found", Toast.LENGTH_SHORT).show()
            }
    }
}