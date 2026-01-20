package ricardosornosa.a2025_2026dam2cpmdmretrofit.models;

import com.google.gson.annotations.SerializedName;

public class AlbumModel {
    private int userId;
    private int id;
    @SerializedName(value = "title")
    private String titulo;

    public AlbumModel() {
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
