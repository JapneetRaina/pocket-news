package com.personal.pocketnews.data.repository

import com.personal.pocketnews.data.model.MainNews
import com.personal.pocketnews.data.remote.NewsApi
import com.personal.pocketnews.utils.Resource
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BaseRepository @Inject constructor(val newsApi: NewsApi) {

    suspend fun getHeadlines(country: String, page: Int, pageSize: Int): Resource<MainNews> {
        return try {
            val response = newsApi.getHeadlines(country, page, pageSize)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Resource.Success(body)
                } else {
                    Resource.Error("Empty response body", response.code())
                }
            } else {
                Resource.Error("HTTP ${response.code()}", response.code())
            }
        } catch (e: IOException) {
            Resource.NoInternet
        } catch (e: HttpException) {
            Resource.Error("HTTP exception", e.code())
        } catch (e: Exception) {
            Resource.Error("Unexpected error: ${e.localizedMessage}", null)
        } as Resource<MainNews>
    }
}