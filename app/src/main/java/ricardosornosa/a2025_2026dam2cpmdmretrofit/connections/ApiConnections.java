package ricardosornosa.a2025_2026dam2cpmdmretrofit.connections;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.http.GET;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.models.AlbumModel;

public interface ApiConnections {
    @GET("/albums")
    Call<ArrayList<AlbumModel>> getAlbums();
}
