package persistencia;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.time.LocalDateTime;

public class InsertarAdmin
{
    public static void main(String[] args)
    {
        MongoConexion conexion = MongoConexion.getInstance();
        MongoDatabase bd = conexion.getBase();
        MongoCollection<Document> col = bd.getCollection("usuarios");

        // genera el siguiente id igual que hace AccesoDatos
        long siguienteId = 9999L;

        Document admin = new Document()
            .append("_id", siguienteId)
            .append("correo", "admin@rizzmeup.com")
            .append("contrasena", "admin123")
            .append("nombre", "Administrador")
            .append("edad", 30)
            .append("profesion", "Administrador del sistema")
            .append("descripcionPersonal", "Cuenta de administrador")
            .append("ciudad", "Ciudad Obregon")
            .append("genero", "Masculino")
            .append("activo", true)
            .append("escuela", "ITSON")
            .append("nivelEstudios", "Universitario")
            .append("signoZodiacal", "Aries")
            .append("redSocialInstagram", "@admin")
            .append("redSocialTiktok", "@admin")
            .append("estacionFavorita", "Primavera")
            .append("videojuegoFavorito", "Ninguno")
            .append("peliculaFavorita", "Ninguna")
            .append("serieFavorita", "Ninguna")
            .append("cancionFavorita", "Ninguna")
            .append("artistaFavorito", "Ninguno")
            .append("comidaFavorita", "Ninguna")
            .append("bebidaFavorita", "Ninguna")
            .append("animalFavorito", "Ninguno")
            .append("colorFavorito", "Ninguno")
            .append("emojiFavorito", "")
            .append("frasePersonal", "Moderando la app")
            .append("planIdealCita", "Ninguno")
            .append("tipoMascota", "Ninguno")
            .append("superpoder", "Ninguno")
            .append("deporteFavorito", "Ninguno")
            .append("lugarSonado", "Ninguno")
            .append("fechaRegistro",
                    LocalDateTime.now().toString())
            .append("generosMusicalFavoritos",
                    java.util.Arrays.asList())
            .append("hobbies",
                    java.util.Arrays.asList())
            .append("materiasFavoritas",
                    java.util.Arrays.asList())
            // campo rol directo en el documento
            .append("rol", "ADMIN");

        try
        {
            // borra admin anterior si existia
            col.deleteOne(new Document("correo", "admin@rizzmeup.com"));
            col.insertOne(admin);
            System.out.println("admin insertado correctamente con id: "
                    + siguienteId);
        }
        catch (Exception e)
        {
            System.out.println("error: " + e.getMessage());
        }
        finally
        {
            conexion.cerrar();
        }
    }
}