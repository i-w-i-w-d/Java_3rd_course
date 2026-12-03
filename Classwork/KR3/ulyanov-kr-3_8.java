import java.util.*;

class Ulyanov3_8 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        int[] numbers = new int[in.nextInt()];
        for (int j = 0; j < numbers.length; j++) {
            numbers[j] = in.nextInt();
        }
        List<Integer> starts = new ArrayList<>();
        int longest = 0;
        int ascending = 1;
        int descending = 1;
        for (int end = 0; end < numbers.length; end++) {
            if (end > 0) {
                ascending = numbers[end] > numbers[end - 1] ? ascending + 1 : 1;
                descending = numbers[end] < numbers[end - 1] ? descending + 1 : 1;
            }
            int length = Math.max(ascending, descending);
            if (length >= longest) {
                if (length > longest) {
                    starts.clear();
                    longest = length;
                }
                starts.add(end - length + 1);
            }
        }
        for (int position : starts) {
            StringJoiner line = new StringJoiner(" ");
            for (int j = position; j < position + longest; j++) {
                line.add(Integer.toString(numbers[j]));
            }
            System.out.println(line);
        }
    }

}
