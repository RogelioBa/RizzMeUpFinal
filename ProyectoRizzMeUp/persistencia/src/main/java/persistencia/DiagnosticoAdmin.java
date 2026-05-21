package persistencia;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.time.LocalDateTime;

/**
 * Ejecutar este main para diagnosticar y corregir el admin en MongoDB.
 */
public class DiagnosticoAdmin {

    public static void main(String[] args) {
        MongoConexion conexion = MongoConexion.getInstance();
        MongoDatabase bd = conexion.getBase();
        MongoCollection<Document> col = bd.getCollection("usuarios");

        System.out.println("=== DIAGNOSTICO DE ADMIN ===");
        System.out.println("Base de datos: " + bd.getName());
        System.out.println("Total documentos en 'usuarios': " + col.countDocuments());
        System.out.println();

        // Buscar cualquier documento con rol ADMIN
        System.out.println("--- Documentos con rol ADMIN ---");
        col.find(new Document("rol", "ADMIN")).forEach(doc -> {
            System.out.println("ID: " + doc.get("_id"));
            System.out.println("Correo (raw): '" + doc.getString("correo") + "'");
            System.out.println("Correo bytes: " + bytesOf(doc.getString("correo")));
            System.out.println("Nombre: " + doc.getString("nombre"));
            System.out.println("Activo: " + doc.getBoolean("activo"));
            System.out.println("---");
        });

        // Buscar específicamente por correo admin
        System.out.println();
        System.out.println("--- Búsqueda directa por correo 'admin@rizzmeup.com' ---");
        Document adminDoc = col.find(new Document("correo", "admin@rizzmeup.com")).first();
        if (adminDoc != null) {
            System.out.println("ENCONTRADO: " + adminDoc.toJson());
        } else {
            System.out.println("NO ENCONTRADO con ese correo exacto.");
        }

        // Mostrar primeros 5 correos para comparar
        System.out.println();
        System.out.println("--- Primeros 5 correos en la BD ---");
        col.find().limit(5).forEach(doc -> {
            String c = doc.getString("correo");
            System.out.println("  '" + c + "' (bytes: " + bytesOf(c) + ")");
        });

        // Preguntar si re-insertar
        System.out.println();
        System.out.println("=== RE-INSERTANDO ADMIN LIMPIO ===");
        
        // Borra cualquier admin existente
        long eliminados = col.deleteMany(new Document("rol", "ADMIN")).getDeletedCount();
        System.out.println("Admins eliminados: " + eliminados);

        // Inserta admin fresco con id 9999
        Document nuevoAdmin = new Document()
            .append("_id", 9999L)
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
            .append("fechaRegistro", LocalDateTime.now().toString())
            .append("generosMusicalFavoritos", java.util.Arrays.asList())
            .append("hobbies", java.util.Arrays.asList())
            .append("materiasFavoritas", java.util.Arrays.asList())
            .append("rol", "ADMIN");

        try {
            col.insertOne(nuevoAdmin);
            System.out.println("Admin insertado exitosamente.");
            System.out.println("Correo: 'admin@rizzmeup.com'");
            System.out.println("Contrasena: 'admin123'");
        } catch (Exception e) {
            System.out.println("Error al insertar: " + e.getMessage());
        } finally {
            conexion.cerrar();
        }
    }

    private static String bytesOf(String s) {
        if (s == null) return "null";
        StringBuilder sb = new StringBuilder("[");
        for (byte b : s.getBytes(java.nio.charset.StandardCharsets.UTF_8)) {
            sb.append((int) b).append(",");
        }
        if (sb.length() > 1) sb.deleteCharAt(sb.length() - 1);
        sb.append("]");
        return sb.toString();
    }
}
