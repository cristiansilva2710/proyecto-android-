package com.inventario.movil.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.inventario.movil.R;
import com.inventario.movil.model.Producto;
import com.inventario.movil.network.RetrofitClient;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InventarioActivity extends AppCompatActivity {

    private EditText etCodigo, etNombre, etCategoria, etCantidad, etPrecio;
    private Button btnGuardar, btnConsultar;
    private TextView tvListado;
    private String token;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventario);

        token = "Bearer " + getIntent().getStringExtra("TOKEN");

        etCodigo = findViewById(R.id.etCodigo);
        etNombre = findViewById(R.id.etNombre);
        etCategoria = findViewById(R.id.etCategoria);
        etCantidad = findViewById(R.id.etCantidad);
        etPrecio = findViewById(R.id.etPrecio);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnConsultar = findViewById(R.id.btnConsultar);
        tvListado = findViewById(R.id.tvListado);

        btnGuardar.setOnClickListener(v -> guardarProducto());
        btnConsultar.setOnClickListener(v -> consultarProductos());
    }

    private void guardarProducto() {
        Producto p = new Producto(
                etCodigo.getText().toString().trim(),
                etNombre.getText().toString().trim(),
                etCategoria.getText().toString().trim(),
                Integer.parseInt(etCantidad.getText().toString().trim()),
                Double.parseDouble(etPrecio.getText().toString().trim())
        );

        RetrofitClient.getApiService().registrarProducto(token, p).enqueue(new Callback<Producto>() {
            @Override
            public void onResponse(Call<Producto> call, Response<Producto> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(InventarioActivity.this, "Producto registrado en API", Toast.LENGTH_SHORT).show();
                    consultarProductos();
                }
            }

            @Override
            public void onFailure(Call<Producto> call, Throwable t) {
                Toast.makeText(InventarioActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void consultarProductos() {
        RetrofitClient.getApiService().obtenerProductos(token).enqueue(new Callback<List<Producto>>() {
            @Override
            public void onResponse(Call<List<Producto>> call, Response<List<Producto>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    StringBuilder sb = new StringBuilder();
                    for (Producto prod : response.body()) {
                        sb.append(prod.getCodigo()).append(" - ")
                          .append(prod.getNombre()).append(" (Stock: ")
                          .append(prod.getCantidad()).append(")\n");
                    }
                    tvListado.setText(sb.toString());
                }
            }

            @Override
            public void onFailure(Call<List<Producto>> call, Throwable t) {
                Toast.makeText(InventarioActivity.this, "Error al consultar", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
