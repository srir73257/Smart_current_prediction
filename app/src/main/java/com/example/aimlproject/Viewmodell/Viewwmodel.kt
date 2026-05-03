package com.example.aimlproject.Viewmodell

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aimlproject.Backend.Repositry
import com.example.aimlproject.DataconvertfromJSON.SendData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MyViewModel(application: Application) : AndroidViewModel(application){

    private val _result = MutableStateFlow<Double>(0.0)
    val result: StateFlow<Double> = _result


    fun senddataa(temp : Double,hum : Double,hour : Int){

        viewModelScope.launch {
            try {


                val request = SendData(
                    temperature = temp,
                    humidity = hum,
                    hour = hour
                )


                val response = Repositry.api.predictenergy(request)
                Log.e("Success","${response.predicted_energy.toString()}")
                val energy = response.predicted_energy
                _result.value = energy

            }
            catch (e: Exception){
                Log.e("Error","${e.message.toString()}")
            }
        }

    }



}