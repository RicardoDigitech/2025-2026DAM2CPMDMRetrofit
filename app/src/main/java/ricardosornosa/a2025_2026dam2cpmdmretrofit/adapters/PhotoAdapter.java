package ricardosornosa.a2025_2026dam2cpmdmretrofit.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.List;

import ricardosornosa.a2025_2026dam2cpmdmretrofit.R;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.models.PhotoModel;

public class PhotoAdapter extends RecyclerView.Adapter<PhotoAdapter.PhotoVH> {
    private List<PhotoModel> objects;
    private int resource;
    private Context context;

    public PhotoAdapter(List<PhotoModel> objects, int resource, Context context) {
        this.objects = objects;
        this.resource = resource;
        this.context = context;
    }

    @NonNull
    @Override
    public PhotoVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new PhotoVH(LayoutInflater.from(context).inflate(resource, null));
    }

    @Override
    public void onBindViewHolder(@NonNull PhotoVH holder, int position) {
        PhotoModel p = objects.get(position);
        holder.lblTitulo.setText(p.getTitle());
        Picasso.get()
                .load(p.getThumbnailUrl())
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_foreground)
                .into(holder.imgImagen);
    }

    @Override
    public int getItemCount() {
        return objects.size();
    }

    public class PhotoVH extends RecyclerView.ViewHolder {
        private ImageView imgImagen;
        private TextView lblTitulo;

        public PhotoVH(@NonNull View itemView) {
            super(itemView);
            imgImagen = itemView.findViewById(R.id.imgImagenPhotoViewModel);
            lblTitulo = itemView.findViewById(R.id.lblTituloPhotoViewModel);
        }
    }
}
