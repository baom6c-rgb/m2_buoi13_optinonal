import java.util.Arrays;
import java.util.Scanner;

public class RecursiveBinarySearch {

    // Hàm tìm kiếm nhị phân sử dụng đệ quy
    public static int binarySearch(int[] array, int left, int right, int value) {
        if (left > right) {
            return -1; // không tìm thấy
        }

        int middle = (left + right) / 2; // phần tử giữa

        if (array[middle] == value) {
            return middle;
        } else if (array[middle] > value) {
            return binarySearch(array, left, middle - 1, value);
        } else {
            return binarySearch(array, middle + 1, right, value);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = scanner.nextInt();
        int[] array = new int[n];

        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        Arrays.sort(array);
        System.out.println("Mảng sau khi sắp xếp: " + Arrays.toString(array));

        System.out.print("Nhập giá trị cần tìm: ");
        int value = scanner.nextInt();

        int result = binarySearch(array, 0, array.length - 1, value);


        if (result == -1) {
            System.out.println("Không tìm thấy giá trị " + value + " trong mảng.");
        } else {
            System.out.println("Giá trị " + value + " được tìm thấy tại vị trí (index): " + result);
        }
    }
}
