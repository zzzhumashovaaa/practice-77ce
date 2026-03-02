package com.example.practice7.data.repository

import android.net.http.HttpException
import android.os.Build
import androidx.annotation.RequiresExtension
import com.example.practice7.data.remote.PostDto
import com.example.practice7.data.remote.RetrofitProvider
import java.io.IOException

class PostRepository {

    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    suspend fun fetchPosts(): Result<List<PostDto>> {
        return try {
            val data = RetrofitProvider.api.getPosts()
            Result.success(data)
        } catch (e: IOException) {
            Result.failure(e) // интернет жоқ
        } catch (e: HttpException) {
            Result.failure(e) // 404/500
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}