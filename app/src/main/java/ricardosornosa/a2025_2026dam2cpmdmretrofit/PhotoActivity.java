package ricardosornosa.a2025_2026dam2cpmdmretrofit;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.adapters.PhotoAdapter;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.connections.ApiConnections;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.connections.RetrofitObject;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.models.AlbumModel;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.models.PhotoModel;

public class PhotoActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private List<PhotoModel> photoList;
    private PhotoAdapter adapter;
    private RecyclerView.LayoutManager lm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo);

        recyclerView = findViewById(R.id.contenedorPhotos);
        photoList = new ArrayList<>();
        adapter = new PhotoAdapter(photoList,
                R.layout.photo_view_model, this);
        lm = new LinearLayoutManager(this,
                LinearLayoutManager.HORIZONTAL, false);

        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(lm);

        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();
        String albumId = bundle.getString("ALBUM_ID");
        if (albumId != null) {
            doGetPhotos(albumId);
        }
    }

    private void doGetPhotos(String albumId) {
        Retrofit retrofit = RetrofitObject.getConexion();
        ApiConnections api = retrofit.create(ApiConnections.class);
        Call<ArrayList<PhotoModel>> getPhotos = api.getPhotosAlbum(albumId);
        getPhotos.enqueue(new Callback<ArrayList<PhotoModel>>() {
            @Override
            public void onResponse(Call<ArrayList<PhotoModel>> call, Response<ArrayList<PhotoModel>> response) {
                if (response.code() == HttpsURLConnection.HTTP_OK) {
                    photoList.addAll(response.body());
                    adapter.notifyItemRangeInserted(0, photoList.size());
                } else {
                    Toast.makeText(PhotoActivity.this, response.message(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ArrayList<PhotoModel>> call, Throwable t) {
                Toast.makeText(PhotoActivity.this, "No hay acceso a Internet.", Toast.LENGTH_SHORT).show();
                Log.e("ERROR", t.getLocalizedMessage());
            }
        });
    }
}