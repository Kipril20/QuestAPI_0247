package com.example.mydatasiswa.apiservice

import com.example.mydatasiswa.modeldata.DataSiswa
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ServiceApiSiswa {
    @GET("bacateman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa): Response<ResponseBody>

    @GET( "baca1Teman.php/{id}")
    suspend fun getSatuSiswa(@Query( value = "id") id: Int): DataSiswa

    @PUT( "editTM.php/{id}")
    suspend fun editSatuSiswa(@Query( value = "id") id:Int,@Body dataSiswa: DataSiswa):retrofit2.Response<Void>

    @DELETE( "deleteTM.php/{id}")
    suspend fun hapusSatuSiswa(@Query( value = "id") id: Int):retrofit2.Response<Void>
}