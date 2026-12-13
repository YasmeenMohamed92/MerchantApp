
package com.example.merchantapp.domain.usecase

import androidx.paging.PagingData
import com.example.merchantapp.domain.model.Product
import com.example.merchantapp.domain.repository.MerchantUserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: MerchantUserRepository
) {

    operator fun invoke(): Flow<PagingData<Product>> {
        return repository.getProducts()
    }
}
