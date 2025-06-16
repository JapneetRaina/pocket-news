package com.personal.pocketnews.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.personal.pocketnews.data.model.MainNews
import com.personal.pocketnews.data.repository.BaseRepository
import com.personal.pocketnews.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewsViewModel @Inject constructor(app: Application, private val repo: BaseRepository) :
    AndroidViewModel(app) {

    var newsState by mutableStateOf<Resource<MainNews>>(Resource.Loading())
        private set

    fun fetchTopHeadlines(country: String, page: Int, pageSize: Int) {
        viewModelScope.launch {
            newsState = Resource.Loading()
            val result = repo.getHeadlines(country, page, pageSize)
            newsState = result
        }
    }
}