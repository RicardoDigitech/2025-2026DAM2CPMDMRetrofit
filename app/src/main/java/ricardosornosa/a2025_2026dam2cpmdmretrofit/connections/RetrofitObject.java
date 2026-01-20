package ricardosornosa.a2025_2026dam2cpmdmretrofit.connections;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import ricardosornosa.a2025_2026dam2cpmdmretrofit.constants.Constantes;

public class RetrofitObject {
    public static Retrofit getConexion(){
        return new Retrofit.Builder()
                .baseUrl(Constantes.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }
}
