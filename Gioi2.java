import java.util.Scanner;
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    float width, height, area, perimeter;
    System.out.print("Nhap chieu rong (width): ");
    width = scanner.nextFloat();
    System.out.print("Nhap chieu cao (height): ");
    height = scanner.nextFloat();
    area = width * height;
    perimeter = 2 * (width + height);
    System.out.printf("Dien tich : %.2f\n", area);
    System.out.printf("Chu vi : %.2f\n", perimeter);
    scanner.close();
}
