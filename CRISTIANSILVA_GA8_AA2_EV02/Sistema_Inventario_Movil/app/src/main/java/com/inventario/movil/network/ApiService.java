package com.inventario.movil.network;

import com.inventario.movil.model.LoginRequest;
import com.inventario.movil.model.LoginResponse;
import com.inventario.movil.model.Producto;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface ApiService {

    @POST("login")
    Call<LoginResponse> iniciarSesion(@Body LoginRequest request);

    @GET("productos")
    Call<List<Producto>> obtenerProductos(@Header("Authorization") String token);

    @POST("productos")
    Call<Producto> registrarProducto(@Header("Authorization") String token, @Body Producto producto);
}
