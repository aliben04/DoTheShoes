package com.example.clothes.dao

import com.example.clothes.classes.Shoes

interface IDao<T> {
    fun add_shoes(o : T) : Boolean
    fun delete_shoes(o : T) : Boolean
    fun update_shoes (o : T) : Boolean
    fun findById_shoes(id : Int) : Shoes?
    fun findAll_shoes() : List<T>
}