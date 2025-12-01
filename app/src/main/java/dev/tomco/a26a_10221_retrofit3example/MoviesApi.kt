package dev.tomco.a26a_10221_retrofit3example

import retrofit2.http.GET
import retrofit2.http.Path

interface MoviesApi {


    @GET("raw/tY5Q7Bv6")
    suspend fun loadMovies(): List<Movie>

    @GET("raw/{movieId}")
    suspend fun loadMovieById(@Path("movieId", encoded = true) _movieId: String) : Movie?

//    @Headers("Content-Type: application/json")
//    @POST("feature-toggle")
//    fun createFeatureToggle(@Body feature: Feature?): Call<Feature?>?
}