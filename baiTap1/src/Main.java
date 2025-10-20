import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Tìm kiếm sản phẩm theo mã");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập mã sản phẩm: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập tên sản phẩm: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập giá: ");
                    double price = Double.parseDouble(sc.nextLine());
                    System.out.print("Nhập hãng sản xuất: ");
                    String manufacturer = sc.nextLine();
                    System.out.print("Nhập mô tả: ");
                    String description = sc.nextLine();

                    Product newProduct = new Product(id, name, price, manufacturer, description);
                    ProductManager.addProduct(newProduct);
                    System.out.println("Thêm thành công!");
                    break;
                case 2:
                    ProductManager.displayProducts();
                    break;
                case 3:
                    System.out.print("Nhập mã sản phẩm cần tìm: ");
                    String searchId = sc.nextLine();
                    ProductManager.searchById(searchId);
                    break;
                case 0:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}
