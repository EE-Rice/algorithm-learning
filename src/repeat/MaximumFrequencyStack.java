// package learn.data_structure;

package repeat;

import java.util.ArrayList;
import java.util.HashMap;

// 最大频率栈
public class MaximumFrequencyStack {

    // 测试链接 : https://leetcode.cn/problems/maximum-frequency-stack/
    class FreqStack{

        // 最大词频
        private int topTimes;
        // 每层节点(hash用来标识1,2,3...层，key层的val是存放数字的动态数组）
        private HashMap<Integer, ArrayList<Integer>> cntValues = new HashMap<>();
        // 词频表：数字，每个数字出现了几次
        private HashMap<Integer, Integer> valueTimes = new HashMap<>();

        public void push(int val) {
            valueTimes.put(val, valueTimes.getOrDefault(val, 0) + 1); // 更新入栈的数字的词频
            int curTopTimes = valueTimes.get(val); // 得到栈的待进层数
            if (!cntValues.containsKey(curTopTimes)) { // 需要新开一层的情况（从0开始or新建一层最高层）
                cntValues.put(curTopTimes, new ArrayList<>());
            }
            ArrayList<Integer> curTimeValues = cntValues.get(curTopTimes);
            curTimeValues.add(val);
            topTimes = Math.max(topTimes, curTopTimes);
        }

        public int pop() {
            ArrayList<Integer> topTimesValues = cntValues.get(topTimes);
            int ans = topTimesValues.remove(topTimesValues.size() - 1); // 移除链表末位元素（靠近栈顶）
            if (topTimesValues.isEmpty()) { // 最高层空了
                cntValues.remove(topTimes--);
            }
            int times = valueTimes.get(ans); // pop出的数字的词频
            if (times == 1) {
                valueTimes.remove(ans); // pop后，没有留在栈里的相同数字
            } else {
                valueTimes.put(ans, times - 1); // 更新ans的词频
            }
            return ans;
        }
    }

}
