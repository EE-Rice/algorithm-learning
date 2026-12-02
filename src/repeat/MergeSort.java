// package learn.sort.merge;
package repeat;

import java.io.*;

// 归并排序：acm风格
// https://www.nowcoder.com/practice/bc25055fb97e4a0bb564cb4b214ffa92
// 提交以下的code，提交时请把类名改成"Main"，可以直接通过
// 输入输出处理效率很高的写法
public class MergeSort {
    public static int MAXN = 501;

    public static int[] arr = new int[MAXN];

    public static int[] help = new int[MAXN];

    public static int n;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
        while (in.nextToken() != StreamTokenizer.TT_EOF) {
            n = (int) in.nval;
            for (int i = 0; i < n; i++) {
                in.nextToken();
                arr[i] = (int) in.nval;
            }

            // mergeSort1：递归方法
            // mergeSort2：非递归方法
            // 用哪个都可以
            mergeSort1(0, n-1);
            // mergeSort2();
            out.print(arr[0]); // 注意不是println()
            for (int i = 1; i < n; i++) { // i从1开始（arr[0]已经读进去了）
                out.print(" " + arr[i]);
            }
        }
        out.flush();
        out.close();
        br.close();
    }

    /// 归并排序递归版
    // l...r，共n个数
    // T(n) = 2*T(n/2) + O(n)
    // a = 2, b = 2, c = 1
    // 根据master公式，时间复杂度O(n * logn)
    // 空间复杂度O(n)
    public static void mergeSort1(int l, int r) {
        if (l == r) {
            return;
        }
        int m = (l + r) >> 1;
        mergeSort1(l, m);
        mergeSort1(m + 1, r);
        merge(l, m, r);
    }

    /// 归并排序非递归版
    // 时间复杂度O(n*logn)
    // 空间复杂度O(n)
    public static void mergeSort2() {
        // 一共发生O(logn)次
        for (int l, m, r, step = 1; step < n; step <<= 1) {
            // 内部分组merge，时间复杂度O(n)，2*step个数字做merge
            l = 0;
            while (l < n) {
                m = l + step - 1;
                if (m + 1 >= n) { // 已经没有右侧了，即数组已经排序完成
                    break;
                }
                // 有右侧，求右侧的右边界
                r = Math.min(l + (step << 1) - 1, n - 1);
                merge(l, m, r);
                // 1...m m+1...r
                //               l...m m+1...r
                //                             l...m m+1...r
                l = r + 1;
            }
        }
    }



    // l...r 共n个数
    // O(n)
    public static void merge(int l, int m, int r) {
        int i = l; // 辅助数组下标，负责拷贝
        int a = l;
        int b = m + 1;

        while (a <= m && b <= r) {
            help[i++] = arr[a] <= arr[b] ? arr[a++] : arr[b++];
        }
        // 左右指针，必定一个越界、另一个不越界
        // 下面两个while只有一个会运行
        while (a <= m) {
            help[i++] = arr[a++];
        }
        while (b <= r) {
            help[i++] = arr[b++];
        }
        for (i = l; i <= r; i++) {
            arr[i] = help[i];
        }

    }
}
