import java.util.*;

class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {

        ArrayList<Integer> map = new ArrayList<>();

        for(int i = left; i <= right; i++) {

            int num = i;
            boolean flag = true;

            while(num > 0) {

                int temp = num % 10;

                // Digit cannot be zero
                if(temp == 0 || i % temp != 0) {
                    flag = false;
                    break;
                }

                num = num / 10;
            }

            if(flag == true) {
                map.add(i);
            }
        }

        return map;
    }
}