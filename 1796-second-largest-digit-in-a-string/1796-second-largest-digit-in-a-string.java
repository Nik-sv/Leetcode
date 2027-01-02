import java.util.*;

class Solution {
    public int secondHighest(String s) {

        List<Integer> list = new ArrayList<>();

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                list.add(ch - '0');
            }
        }

        Collections.sort(list, Collections.reverseOrder());

        if (list.size() < 2) return -1;

        int largest = list.get(0);

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) != largest) {
                return list.get(i);
            }
        }

        return -1;
    }
}