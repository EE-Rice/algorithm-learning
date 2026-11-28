// package learn.data_structure;
package repeat;

import java.util.HashMap;

public class LRU {

    // 测试链接 : https://leetcode.cn/problems/lru-cache/

    class LRUCache  {

        class DoubleNode {
            public int key;
            public int val;
            public DoubleNode last;
            public DoubleNode next;

            public DoubleNode(int k, int v) {
                key = k;
                val = v;
            }
        }

        // 双向链表：类及对应操作函数
        class DoubleList {
            public DoubleNode head;
            public DoubleNode tail;

            public DoubleList() {
                head = null;
                tail = null;
            }

            // 新进一个节点
            public void addNode(DoubleNode newNode) {
                if (newNode == null) {
                    return;
                }
                if (head == null) { // 链表为空的情况
                    head = tail = newNode;
                } else  {
                    tail.next = newNode;
                    newNode.last = tail;
                    tail = newNode;
                }
            }

            // 节点被访问，将节点移到尾部、变成新tail
            public void moveNodeToTail(DoubleNode node) {
                if (tail == node) {
                    return;
                }
                if (head == node) { // 头节点移到尾部
                    head = node.next;
                    head.last = null;
                } else { // 中间节点：调整前后连接关系
                    node.last.next = node.next;
                    node.next.last = node.last;
                }
                node.last = tail;
                node.next = null;
                tail.next = node;
                tail = node;
            }

            // 返回头节点，比如链表Cache已满，新节点进入需要remove链表头节点
            public DoubleNode removeHead() {
                if (head == null) {
                    return null;
                }
                DoubleNode ans = head;
                if (head == tail) {
                    head = null;
                    tail = null;
                } else  {
                    head = head.next;
                    ans.next = null;
                    head.last = null;
                }
                return ans;
            }

        }

        // 大类LRUCache的属性
        private HashMap<Integer, DoubleNode> keyNodeMap; // 哈希表：是否存在节点
        private DoubleList nodeList; // 双向链表
        private final int capacity;

        // 析构函数
        public LRUCache(int cap) {
            keyNodeMap = new HashMap<>();
            nodeList = new DoubleList();
            capacity = cap;
        }

        public int get(int key) {
            if (keyNodeMap.containsKey(key)) {
                DoubleNode ans = keyNodeMap.get(key);
                nodeList.moveNodeToTail(ans);// 访问了就要更新
                return ans.val;
            }
            return -1;
        }

        public void put(int key, int value) {
            if (keyNodeMap.containsKey(key)) { // 节点已在链表中，更新值
                DoubleNode node = keyNodeMap.get(key);
                node.val = value;
                nodeList.moveNodeToTail(node);
            } else {
                if (keyNodeMap.size() == capacity) { // Cache链表已满，移除链表头节点
                    keyNodeMap.remove(nodeList.removeHead().key); // hashmap根据key键remove
                }
                DoubleNode newNode = new DoubleNode(key, value);
                keyNodeMap.put(key, newNode);
                nodeList.addNode(newNode);
            }
        }
    }
}
