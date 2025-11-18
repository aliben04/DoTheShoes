package com.example.clothes.adapter

import android.app.Activity
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.*
import com.example.clothes.classes.Shoes
import com.example.clothes.R

class ShoesAdapter(activity: Activity, shoes_s: List<Shoes>): BaseAdapter() {
    private val shoes: List<Shoes>
    private val inflater: LayoutInflater
    init {
        this.shoes= shoes_s
        inflater= activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
    }
    override fun getCount(): Int {
        return shoes.size
    }
    override fun getItem(i: Int): Any{
        return shoes[i]
    }
    override fun getItemId(p0: Int): Long {
        return shoes[p0].id.toLong()
    }
    override fun getView(i: Int, convertView: View?, parent: ViewGroup): View{
        // val inflater: LayoutInflater= LayoutInflater.from(context)

        val view: View= inflater.inflate(R.layout.item_shoes,null);
        val nom = view.findViewById<TextView>(R.id.shoe_name)
        val color= view.findViewById<TextView>(R.id.available_colors)
        val size = view.findViewById<TextView>(R.id.shoe_size)
        val price = view.findViewById<TextView>(R.id.shoe_price)
        val image = view.findViewById<ImageView>(R.id.shoe_image)
        val id = view.findViewById<TextView>(R.id.id)

        id.text= shoes[i].id.toString()
        nom.text= shoes[i].name
        color.text= shoes[i].availableColors.toString()
        size.text= shoes[i].size.toString()
        price.text= "$${shoes[i].price.toString()}"
        image.setImageResource(shoes[i].photo)
        return view
    }
}


