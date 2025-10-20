import java.io.*;
import java.util.Scanner;

public class CopyBinaryFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập đường dẫn file nguồn: ");
        String sourcePath = scanner.nextLine();
        File sourceFile = new File(sourcePath);

        if (!sourceFile.exists()) {
            System.out.println("File nguồn không tồn tại!");
            return;
        }

        System.out.print("Nhập đường dẫn file đích: ");
        String targetPath = scanner.nextLine();
        File targetFile = new File(targetPath);

        if (targetFile.exists()) {
            System.out.println(" File đích đã tồn tại! Vui lòng nhập tên khác.");
            return;
        }

        // Thực hiện copy file
        try (
                InputStream is = new FileInputStream(sourceFile);
                OutputStream os = new FileOutputStream(targetFile);
        ) {
            byte[] buffer = new byte[1024];
            int length;
            long totalBytes = 0;

            while ((length = is.read(buffer)) > 0) {
                os.write(buffer, 0, length);
                totalBytes += length;
            }

            System.out.println(" Sao chép thành công!");
            System.out.println(" Tổng số byte đã sao chép: " + totalBytes);

        } catch (IOException e) {
            System.out.println(" Lỗi khi sao chép file: " + e.getMessage());
        }
    }
}
