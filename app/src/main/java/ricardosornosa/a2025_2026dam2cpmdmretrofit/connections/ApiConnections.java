package ricardosornosa.a2025_2026dam2cpmdmretrofit.connections;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.models.AlbumModel;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.models.PhotoModel;

public interface ApiConnections {
    @GET("/albums")
    Call<ArrayList<AlbumModel>> getAlbums();

    @GET("/photos?")
    Call<ArrayList<PhotoModel>> getPhotosAlbum(@Query("albumId") String albumId);
}
