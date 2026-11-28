// package learn.data_structure;
package repeat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

// 插入、删除和获取随机元素O(1)时间且允许有重复数字的结构
// 删除重复元素时只删除其中一个
public class InsertDeleteRandomDuplicatesAllowed {

    // 测试链接 :https://leetcode.cn/problems/insert-delete-getrandom-o1-duplicates-allowed/
    class RandomizedCollection {

        public HashMap<Integer, HashSet<Integer>> map;
        public ArrayList<Integer> arr;

        public RandomizedCollection() {
            map = new HashMap<>();
            arr = new ArrayList<>();
        }

        public boolean insert(int val) {
            arr.add(val);
            HashSet<Integer> set = map.getOrDefault(val, new HashSet<>());
            set.add(arr.size() - 1);
            map.put(val, set);
            return set.size() == 1; // 返回true->第一次插入；返回false->重复插入
        }

        public boolean remove(int val) {
            if (!map.containsKey(val)) {
                return false;
            }
            HashSet<Integer> valSet = map.get(val);
            int valAnyIndex = valSet.iterator().next();
            int endValue = arr.get(arr.size() - 1);
            if (val == endValue) { // 移除最后一个元素
                valSet.remove(arr.size() - 1);
            } else {
                arr.set(valAnyIndex, endValue);

                HashSet<Integer> endValueSet = map.get(endValue);
                endValueSet.add(valAnyIndex);
                endValueSet.remove(arr.size() - 1);

                valSet.remove(valAnyIndex);
            }
            arr.remove(arr.size() - 1);
            if (valSet.isEmpty()) {
                map.remove(val);
            }
            return true;
        }

        public int getRandom() {
            return arr.get((int) (Math.random() * arr.size()));
        }
    }
}
