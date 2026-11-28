// package learn.data_structure;
package repeat;

import java.util.ArrayList;
import java.util.HashMap;

// 插入、删除和获取随机元素O(1)时间的结构
public class InsertDeleteRandom {

    // 测试链接 : https://leetcode.cn/problems/insert-delete-getrandom-o1/
    class RandomizedSet {

        // hashmap用于：1.去重(key)；2.记录元素位置(value)
        public HashMap<Integer, Integer> map;

        // 用于存放集合元素
        public ArrayList<Integer> arr;

        public RandomizedSet() {
            map = new HashMap<>();
            arr = new ArrayList<>();
        }

        public boolean insert(int val) {
            if (map.containsKey(val)) {
                return false;
            }
            map.put(val, arr.size());
            arr.add(val);
            return true;
        }

        public boolean remove(int val) {
            if (!map.containsKey(val)) {
                return false;
            }
            int valIndex = map.get(val); // 要删除的val在arr中的位置
            int endValue = arr.get(arr.size() - 1); // arr最后一个元素

            // 用arr末位元素覆盖val
            map.put(endValue, valIndex); // 在hashmap中更改原arr末位元素在arr的位置
            arr.set(valIndex, endValue);
            map.remove(val);
            arr.remove(arr.size() - 1);
            return true;
        }

        public int getRandom() {
            return arr.get((int) (Math.random() * (arr.size())));
        }

    }
}
