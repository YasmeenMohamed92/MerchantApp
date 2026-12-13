
package com.example.merchantapp.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.merchantapp.domain.usecase.GetProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ProductsViewModel @Inject constructor(
    getProductsUseCase: GetProductsUseCase
) : ViewModel() {

    val products = getProductsUseCase()
        .cachedIn(viewModelScope)
}
