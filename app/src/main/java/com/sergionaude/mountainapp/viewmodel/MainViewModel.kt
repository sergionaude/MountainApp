package com.sergionaude.mountainapp.viewmodel

import androidx.annotation.MainThread
import androidx.annotation.StringRes
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.switchMap
import com.sergionaude.mountainapp.repository.MainRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject

@HiltViewModel
class MainViewModel
@Inject constructor(private val mainRepository: MainRepository) :  ViewModel() {

        private val _mountainList: MutableLiveData<Boolean> = MutableLiveData(true)
        private val _isLoading: MutableLiveData<Boolean> = MutableLiveData(false)
        private val _displayToast: MutableLiveData<Boolean> = MutableLiveData(false)

    val mountainList = _mountainList.switchMap {
        mainRepository.loadMountains(
            onStart = {
                _isLoading.postValue(true)
                _displayToast.postValue(false)
                _mountainList.postValue(false)
                      },
            onSuccess = {
                _mountainList.postValue(true)
                _isLoading.postValue(false)
                _displayToast.postValue(false)
            },
            onError = {
                _displayToast.postValue(true)
                _isLoading.postValue(false)
                _mountainList.postValue(false)
            }
        ).asLiveData(Dispatchers.IO) }

    val displayToast = _displayToast

    val isLoading = _isLoading

    private val _selectedTab: MutableState<Int> = mutableStateOf(0)
    val selectedTab : State<Int> = _selectedTab

    fun selectTab(@StringRes tab:Int){
        _selectedTab.value = tab
    }


}