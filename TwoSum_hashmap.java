import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        int[] arr = {12, 4, 7, 0, 9, 9, 9, 3, 56, 78, 22, 68, 32};
        int target = 100;
        boolean found = false;
        HashMap<Integer,Integer> foundno = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if(foundno.containsKey(complement)){

                    System.out.println("there are numbers that add up to target(" +target+ ") on indices " + i + " and " +foundno.get(complement) );
                System.out.println(("The numbers are "+ arr[i] + " and "+ complement));
                    found = true;
                    break;
                }
            foundno.put(arr[i],i);
            }
        if(!found)
            System.out.println("there are no such combination");
        }

    }

