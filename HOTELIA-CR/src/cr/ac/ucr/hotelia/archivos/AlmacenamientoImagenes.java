// HOTELIA - AlmacenamientoImagenes.java
// Valida y copia imágenes en recursos/imagenes/habitaciones.
 
package cr.ac.ucr.hotelia.archivos;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.*;
import java.util.UUID;
import javax.imageio.ImageIO;
public final class AlmacenamientoImagenes {
    private static final Path BASE=Paths.get("recursos","imagenes","habitaciones").toAbsolutePath().normalize();
    private AlmacenamientoImagenes() {
    }
    // Método guardar: realiza una responsabilidad de esta clase.
    public static String guardar(int id,Path origen) throws IOException {
        if(id<=0)throw new IllegalArgumentException("Primero registre la habitación.");
        if(origen==null||!Files.isRegularFile(origen))throw new IOException("Archivo no encontrado.");
        BufferedImage img=ImageIO.read(origen.toFile());
        if(img==null)throw new IOException("Imagen inválida.");
        String n=origen.getFileName().toString().toLowerCase();
        String ext;
        if(n.endsWith(".png"))ext=".png";
        else if(n.endsWith(".jpg")||n.endsWith(".jpeg"))ext=".jpg";
        else throw new IOException("Solo JPG y PNG.");
        Path carpeta=BASE.resolve(String.valueOf(id));
        Files.createDirectories(carpeta);
        String nombre=UUID.randomUUID()+ext;
        Files.copy(origen,carpeta.resolve(nombre));
        return Paths.get("recursos","imagenes","habitaciones",String.valueOf(id),nombre).toString().replace('\\','/');
    }
    // Método obtenerRuta: realiza una responsabilidad de esta clase.
    public static Path obtenerRuta(String ruta) {
        if(ruta==null)throw new IllegalArgumentException("Ruta vacía.");
        Path p=Paths.get(ruta).toAbsolutePath().normalize();
        if(!p.startsWith(BASE))throw new IllegalArgumentException("Ruta fuera de la carpeta permitida.");
        return p;
    }
    // Método eliminarArchivo: realiza una responsabilidad de esta clase.
    public static void eliminarArchivo(String ruta) throws IOException {
        Files.deleteIfExists(obtenerRuta(ruta));
    }
}
