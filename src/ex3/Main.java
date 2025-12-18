package ex3;

public class Main {
    public static void main(String[] args) {
        final int height = 6;
        final int width = 10;

        for (int i = 0; i < height; ++i) {
            for (int j = 0; j < width; ++j) {
                System.out.print(i == 0 || j == 0 || i == height - 1 || j == width - 1 ? "*" : " ");
            }
            System.out.print("\n");
        }
    }
}
