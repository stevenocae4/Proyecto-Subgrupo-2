
package entrega_1;

import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;
public class Entrega_1 {

 /**
 * Clase Entrega_1
 *
 * Primera entrega del proyecto:
 * Programa que genera archivos planos pseudoaleatorios para servir como
 * entrada al sistema principal que organizará los datos.
 *
 * Archivos generados:
 * - products.csv        -> IDProducto;NombreProducto;PrecioPorUnidad
 * - salesmen_info.csv   -> TipoDocumento;NúmeroDocumento;Nombres;Apellidos
 * - sales/vendedor.csv -> Archivo con ventas de cada vendedor
 *
 * Autores: Subgrupo 02
 */
private static final String OUTPUT_DIR = "generated_data";
    private static final String PRODUCTS_FILE = "products.csv";
    private static final String SALESMEN_FILE = "salesmen_info.csv";
    private static final String SALES_DIR = "sales";

    private static final String[] NAMES = {"Andres", "Laura", "Carlos", "Sofia", "Diego"};
    private static final String[] LASTNAMES = {"Gonzalez", "Perez", "Lopez", "Martinez", "Diaz"};
    private static final String[] DOC_TYPES = {"CC", "TI", "CE"};

    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        try {
            Path root = Paths.get(OUTPUT_DIR);
            Path salesDir = root.resolve(SALES_DIR);
            Files.createDirectories(salesDir);

            // Generar archivo de productos
            createProductsFile(root.resolve(PRODUCTS_FILE), 10);

            // Generar archivo de vendedores
            createSalesManInfoFile(root.resolve(SALESMEN_FILE), 5);

            // Generar archivos de ventas de cada vendedor
            for (int i = 1; i <= 5; i++) {
                createSalesMenFile(10, "Vendedor" + i, 1000 + i,
                        salesDir.resolve("ventas_" + i + ".csv"), 10);
            }

            System.out.println("Archivos generados exitosamente en: " + root.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("Error generando archivos: " + e.getMessage());
        }
    }

    /** Crea archivo de productos */
    public static void createProductsFile(Path file, int productsCount) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            for (int i = 1; i <= productsCount; i++) {
                BigDecimal price = new BigDecimal(10 + RANDOM.nextInt(90))
                        .setScale(2, RoundingMode.HALF_UP);
                w.write(i + ";Producto" + i + ";" + price);
                w.newLine();
            }
        }
    }

    /** Crea archivo de vendedores */
    public static void createSalesManInfoFile(Path file, int count) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            for (int i = 0; i < count; i++) {
                String docType = DOC_TYPES[RANDOM.nextInt(DOC_TYPES.length)];
                String name = NAMES[RANDOM.nextInt(NAMES.length)];
                String last = LASTNAMES[RANDOM.nextInt(LASTNAMES.length)];
                long docNum = 100000 + RANDOM.nextInt(900000);
                w.write(docType + ";" + docNum + ";" + name + ";" + last);
                w.newLine();
            }
        }
    }

    /** Crea archivo de ventas de un vendedor */
    public static void createSalesMenFile(int salesCount, String name, long id,
                                          Path file, int productsCount) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            String docType = DOC_TYPES[RANDOM.nextInt(DOC_TYPES.length)];
            w.write(docType + ";" + id);
            w.newLine();
            for (int i = 0; i < salesCount; i++) {
                int productId = 1 + RANDOM.nextInt(productsCount);
                int quantity = 1 + RANDOM.nextInt(5);
                w.write(productId + ";" + quantity + ";");
                w.newLine();
            }
        }
    }
}
