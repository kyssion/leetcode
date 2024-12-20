package leetcode.num2900_2950;

import java.util.ArrayList;
import java.util.List;

public class code2933_高访问员工 {
    public List<String> findHighAccessEmployees(List<List<String>> access_times) {
        access_times.sort((o1, o2) -> {
            return o1.get(1).compareTo(o2.get(1));
        });
        List<String> ans = new ArrayList<>();
        for (int i = 0, accessTimesSize = access_times.size(); i < accessTimesSize; i++) {
            List<String> access_time = access_times.get(i);

        }



        return ans;
    }

}
