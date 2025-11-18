package com.example.clothes.service

import com.example.clothes.classes.Shoes
import com.example.clothes.dao.IDao

class ShoesService: IDao<Shoes> {
        private val shoes_s: MutableList<Shoes>
        init {
            shoes_s = ArrayList()
        }

    override fun add_shoes(o: Shoes): Boolean {
        return shoes_s.add(o)
    }

    override fun delete_shoes(o: Shoes): Boolean {
        return shoes_s.remove(o)
    }

    override fun findById_shoes(id: Int): Shoes? {
        shoes_s.forEach {
            if(it.id==id){
                return it
            }
        }
        return null
    }

    override fun findAll_shoes(): List<Shoes> {
        return shoes_s
    }

    override fun update_shoes(o: Shoes): Boolean {
        shoes_s.forEach {
            if(it==o){
                it.size=o.size
                it.name=o.name
                it.rating=o.rating
                it.price=o.price
                it.description=o.description
                it.availableColors=o.availableColors
                it.brand=o.brand
                it.photo=o.photo
                it.category=o.category
                it.material=o.material
                it.inStock=o.inStock
                return true
            }
        }
        return false
    }
    companion object{
        var instance: ShoesService? = null
        get() {
            if (field== null) field= ShoesService()
            return field
        }
        private set
    }
}