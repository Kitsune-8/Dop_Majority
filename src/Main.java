import java.util.Scanner;

class MajorityElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        int n = scanner.nextInt();
        System.out.println("Заполните массив: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        findMajorityEl(arr);
    }

    public static void findMajorityEl(int[] nums) {
        if (nums.length == 0) {
            System.out.println(-1);
            return;
        }

        int candidate = nums[0];
        int count = 1;

        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
                count = 1;
            } else if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        count = 0;
        for (int num : nums) {
            if (num == candidate) {
                count++;
            }
        }

        if (count > nums.length / 2) {
            System.out.println("Мажоритарное число: " + candidate);
        } else {
            System.out.println("Мажоритарного числа нет");
        }
    }
}