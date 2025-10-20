import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private static final String FILE_PATH = "products.dat";

    // danh sách
    public static void writeToFile(List<Product> products) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH));
            oos.writeObject(products);
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Đọc danh sách
    public static List<Product> readFromFile() {
        List<Product> products = new ArrayList<>();
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH));
            products = (List<Product>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            System.out.println("Chưa có dữ liệu sản phẩm!");
        }
        return products;
    }

    // Thêm sản phẩm
    public static void addProduct(Product product) {
        List<Product> products = readFromFile();
        products.add(product);
        writeToFile(products);
    }

    // Hiển thị sản phẩm
    public static void displayProducts() {
        List<Product> products = readFromFile();
        for (Product product : products) {
            System.out.println(product);
        }
    }

    // Tìm kiếm sản phẩm theo mã
    public static void searchById(String id) {
        List<Product> products = readFromFile();
        boolean found = false;
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id)) {
                System.out.println("Tìm thấy: " + product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sản phẩm có mã: " + id);
        }
    }
}
