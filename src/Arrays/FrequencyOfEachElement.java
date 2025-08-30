package Arrays;

public class FrequencyOfEachElement {
    public static void main(String[] args) {
        int[] arr = {4, 6, 2, 4, 6, 7, 2, 8, 4, 7, 6, 9}; // new numbers
        boolean[] visited = new boolean[arr.length];

        System.out.println("Frequency of each Unique element: ");
        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) continue;

            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }
            System.out.println("Frequency of " + arr[i] + " : " + count);
        }
    }
}
