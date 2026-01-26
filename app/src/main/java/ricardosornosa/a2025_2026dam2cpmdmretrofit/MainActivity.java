package ricardosornosa.a2025_2026dam2cpmdmretrofit;

import android.content.DialogInterface;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;

import javax.net.ssl.HttpsURLConnection;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.adapters.AlbumAdapter;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.connections.ApiConnections;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.connections.RetrofitObject;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.databinding.ActivityMainBinding;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.models.AlbumModel;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    private ArrayList<AlbumModel> albumList;
    private AlbumAdapter adapter;
    private RecyclerView.LayoutManager lm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        albumList = new ArrayList<>();
        adapter = new AlbumAdapter(this, albumList,
                R.layout.album_view_model);
        lm = new LinearLayoutManager(this);

        binding.contentMain.contenedorMain.setAdapter(adapter);
        binding.contentMain.contenedorMain.setLayoutManager(lm);

        doGetAlbums();

        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                insertarAlbum().show();
            }
        });
    }

    private AlertDialog insertarAlbum() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Insertar álbum");
        EditText txtTitulo = new EditText(this);
        builder.setView(txtTitulo);
        builder.setCancelable(false);
        builder.setNegativeButton("CANCELAR", null);
        builder.setPositiveButton("INSERTAR", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String titulo = txtTitulo.getText().toString();
                if (titulo.isEmpty()) {
                    return;
                }
                AlbumModel a = new AlbumModel();
                a.setTitulo(titulo);
                a.setUserId(1);
                doPostAlbum(a);
                //doPostAlbumForm(1, titulo);
            }
        });
        return builder.create();
    }

    private void doPostAlbumForm(int i, String titulo) {
        Retrofit retrofit = RetrofitObject.getConexion();
        ApiConnections api = retrofit.create(ApiConnections.class);
        Call<AlbumModel> postAlbum = api.postAlbumForm(i, titulo);
        postAlbum.enqueue(new Callback<AlbumModel>() {
            @Override
            public void onResponse(Call<AlbumModel> call, Response<AlbumModel> response) {
                if (response.code() == HttpsURLConnection.HTTP_CREATED) {
                    albumList.add(0, response.body());
                    adapter.notifyItemInserted(0);
                }
            }

            @Override
            public void onFailure(Call<AlbumModel> call, Throwable t) {
            }
        });
    }

    private void doPostAlbum(AlbumModel a) {
        Retrofit retrofit = RetrofitObject.getConexion();
        ApiConnections api = retrofit.create(ApiConnections.class);
        Call<AlbumModel> postAlbum = api.postAlbum(a);
        postAlbum.enqueue(new Callback<AlbumModel>() {
            @Override
            public void onResponse(Call<AlbumModel> call, Response<AlbumModel> response) {
                if (response.code() == HttpsURLConnection.HTTP_CREATED) {
                    albumList.add(0, response.body());
                    adapter.notifyItemInserted(0);
                }
            }

            @Override
            public void onFailure(Call<AlbumModel> call, Throwable t) {
            }
        });
    }

    private void doGetAlbums() {
        Retrofit retrofit = RetrofitObject.getConexion();
        ApiConnections api = retrofit.create(ApiConnections.class);
        Call<ArrayList<AlbumModel>> getAlbums = api.getAlbums();
        getAlbums.enqueue(new Callback<ArrayList<AlbumModel>>() {
            @Override
            public void onResponse(Call<ArrayList<AlbumModel>> call, Response<ArrayList<AlbumModel>> response) {
                if (response.code() == HttpsURLConnection.HTTP_OK) {
                    ArrayList<AlbumModel> temp = response.body();
                    albumList.addAll(temp);
                    adapter.notifyItemRangeInserted(0, temp.size());
                } else {
                    Toast.makeText(MainActivity.this, response.message(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ArrayList<AlbumModel>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "No hay acceso a Internet.", Toast.LENGTH_SHORT).show();
                Log.e("ERROR", t.getLocalizedMessage());
            }
        });
    }
}