package ricardosornosa.a2025_2026dam2cpmdmretrofit.connections;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.CallAdapter;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.models.AlbumModel;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.models.PhotoModel;

public interface ApiConnections {
    @GET("/albums")
    Call<ArrayList<AlbumModel>> getAlbums();

    @GET("/photos?")
    Call<ArrayList<PhotoModel>> getPhotosAlbum(@Query("albumId") String albumId);

    @GET("/albums/{albumId}/photos")
    Call<ArrayList<PhotoModel>> getPhotosAlbumPath(@Path("albumId") String albumId);

    @POST("/albums")
    Call<AlbumModel> postAlbum(@Body AlbumModel a);

    @FormUrlEncoded
    @POST("/albums")
    Call<AlbumModel> postAlbumForm(
            @Field("userId") int userId,
            @Field("title") String title
    );

    @DELETE("/albums/{id}")
    Call<AlbumModel> deleteAlbum(@Path("id") String id);
}
