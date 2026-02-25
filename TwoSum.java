public class Main {
    public static void main(String[] args) {
        int[] arr = {12, 4, 7, 0, 9, 9, 9, 3, 56, 78, 22, 68, 32};
        int target = 100;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (target == arr[i] + arr[j]) {
                    System.out.println("there are numbers that add up on indices" + i + "and " + j);
                    found = true;
                    break;
                }
            }
        }
        if(!found)
            System.out.println("there are no such combination");
    }
}
