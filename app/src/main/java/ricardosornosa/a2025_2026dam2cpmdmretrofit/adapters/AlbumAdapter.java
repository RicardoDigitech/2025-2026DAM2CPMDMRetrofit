package ricardosornosa.a2025_2026dam2cpmdmretrofit.adapters;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.PhotoActivity;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.R;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.connections.ApiConnections;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.connections.RetrofitObject;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.models.AlbumModel;

public class AlbumAdapter extends RecyclerView.Adapter<AlbumAdapter.AlbumVH> {
    private Context context;
    private List<AlbumModel> objects;
    private int resource;

    public AlbumAdapter(Context context, List<AlbumModel> objects, int resource) {
        this.context = context;
        this.objects = objects;
        this.resource = resource;
    }

    @NonNull
    @Override
    public AlbumVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View albumView = LayoutInflater.from(context).inflate(resource, null);
        albumView.setLayoutParams(new RecyclerView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        return new AlbumVH(albumView);
    }

    @Override
    public void onBindViewHolder(@NonNull AlbumVH holder, int position) {
        AlbumModel a = objects.get(position);
        holder.lblTitulo.setText(a.getTitulo());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, PhotoActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("ALBUM_ID", String.valueOf(a.getId()));
                intent.putExtras(bundle);
                context.startActivity(intent);
            }
        });
        holder.btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Retrofit retrofit = RetrofitObject.getConexion();
                ApiConnections api = retrofit.create(ApiConnections.class);
                Call<AlbumModel> doDelete = api.deleteAlbum(String.valueOf(a.getId()));
                doDelete.enqueue(new Callback<AlbumModel>() {
                    @Override
                    public void onResponse(Call<AlbumModel> call, Response<AlbumModel> response) {
                        if (response.code() == HttpsURLConnection.HTTP_OK) {
                            objects.remove(a);
                            notifyItemRemoved(holder.getBindingAdapterPosition());
                        }
                    }

                    @Override
                    public void onFailure(Call<AlbumModel> call, Throwable t) {
                    }
                });
            }
        });
    }

    @Override
    public int getItemCount() {
        return objects.size();
    }

    public class AlbumVH extends RecyclerView.ViewHolder {
        TextView lblTitulo;
        ImageButton btnEliminar;

        public AlbumVH(@NonNull View itemView) {
            super(itemView);
            lblTitulo = itemView.findViewById(R.id.lblTituloAlbumViewModel);
            btnEliminar = itemView.findViewById(R.id.btnEliminarAlbumViewModel);
        }
    }
}
