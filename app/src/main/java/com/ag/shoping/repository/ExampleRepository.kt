package com.ag.shoping.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ag.shoping.network.ApiRepository
import com.ag.shoping.network.NetworkResult
import com.ag.shoping.network.model.AllProductsResponse
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.count
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.reduce
import kotlinx.coroutines.launch


class ExampleRepository : ViewModel() {


    private val _productList = MutableLiveData<AllProductsResponse>()
    val productList: LiveData<AllProductsResponse> get() = _productList

    private val _counters = MutableStateFlow(10)
    val counters: StateFlow<Int> get() = _counters


    fun incrementCounter() {
        _counters.value++
    }

    fun decrementCounter() {
        _counters.value--
    }


   /* val counter = flow {
        var counterVal = 10
        delay(1000L)
        while (counterVal > 0) {
            emit(counterVal)
            delay(1000L)
            counterVal--
        }
    }*/

    val listFlow = flow {
        val names = listOf(
            "Anish",
            "Aadvik",
            "Anvika",
            "Prachi",
            "Arnab",
            "Harsha",
            "Hanika",
            "Saroj",
            "Bishwanath"
        )
        var nameSize = 0
        delay(1000L)
        while (nameSize < names.size) {
            emit(names[nameSize])
            nameSize++
        }
    }


    init {
        listFlow.onEach {
            delay(500L)
            println("Name: $it")
        }.launchIn(viewModelScope)
    }


    fun getProductList() {
        viewModelScope.launch {
            when (val result = ApiRepository().getProducts()) {
                is NetworkResult.Success -> {
                    _productList.value = result.data
                }

                is NetworkResult.Error -> {

                }

                else -> {
                    println("Some exception occurred, please try again.")
                }
            }
        }
    }

    /*private fun collectFlowValues() {
        viewModelScope.launch {
            counter
                .filter {
                    it % 2 == 0
                }
                .map {
                    it * it
                }
                .onEach { po ->
                    po * 2
                    println("Counter value: $po * 2")
                }
                .collect {
                    delay(1000L)
                    println("Counter value: $it")
                }
        }
    }*/


    init {
        //collectFlowValues()
        /* counter.map {
             it * 2
         }.onEach {
             println("Counter value: $it")
         }.launchIn(scope = viewModelScope)*/
    }


    private fun countFlow() {
        viewModelScope.launch {
            val counting = listFlow.count {
                it.lowercase().startsWith("a")
            }

            println("Counting: $counting")
        }
    }

    init {
        countFlow()
    }


    /*private fun reduceFlow() {
        viewModelScope.launch {
            val reducedResult = counter.reduce { accumulator, value ->
                accumulator + value
            }.also {
                println("Reduced value: $it")
            }

            println("Reduced value: $reducedResult")

        }
    }*/


   /* init {
        reduceFlow()
    }*/
}
