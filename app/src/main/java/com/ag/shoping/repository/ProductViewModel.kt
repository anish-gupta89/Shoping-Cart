package com.ag.shoping.repository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ag.shoping.network.ApiRepository
import com.ag.shoping.network.NetworkResult
import com.ag.shoping.network.model.AllProductsResponse
import com.ag.shoping.network.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel: ViewModel() {

    private val _productListState = MutableStateFlow<AllProductsResponse?>(null)
    val productListState: StateFlow<AllProductsResponse?> get() = _productListState.asStateFlow() as StateFlow<AllProductsResponse?>


    fun getProductList() {
        viewModelScope.launch {
            when (val result = ApiRepository().getProducts()) {
                is NetworkResult.Success -> {
                    _productListState.value = result.data
                }

                is NetworkResult.Error -> {
                    _productListState.value?.copy(
                        code = result.code!!,
                        message = result.message
                    )
                }

                is NetworkResult.Loading -> {
                    _productListState.value = null!!
                }

                else -> {
                    println("Some exception occurred, please try again.")
                }
            }
        }
    }

}