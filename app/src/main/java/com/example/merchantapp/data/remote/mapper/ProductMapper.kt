package com.example.merchantapp.data.remote.mapper

import com.example.merchantapp.data.remote.dto.ProductDto
import com.example.merchantapp.domain.model.Product

fun ProductDto.toDomain(): Product {

    return Product(
        //first id from product and the second from productdto
        id = id,
        title = title,
        description = description,
        category = category,
        price = price,
        rating = rating,
        stock = stock,
        thumbnail = thumbnail
    )
}
// separate data layer from domain layer and when change one of the parameters form api change it from one place