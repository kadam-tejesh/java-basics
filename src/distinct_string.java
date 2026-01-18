import java.util.*;
public class distinct_string {
    public static int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int[][] a = new int[nums1.length][nums1[0].length];

        for (int i = 0,x=0; i < nums1.length; i++) {
            for (int j = 0,y=0; j < nums1[0].length; j++) {
                if (nums1[i][j] == nums2[i][j]) {
                    int b = nums1[i][j + 1] + nums2[i][j + 1];
                    a[x][y++] = nums1[i][i];
                    a[x++][y++] = b;

                    break;
                }
                if(nums1[i][j]<nums2[i][j]){
                    a[x][y++]=nums1[i][i];
                    a[x++][y++]=nums1[i][j];
                    break;
                }
            }
break;
        }
        System.out.println(Arrays.deepToString(a));

        return a;
    }

    public static void main(String[] args) {
        int[][] nums1={{1,2},{2,3},{4,5}};
        int[][] nums2={{1,4},{3,2},{4,1}};
        System.out.println(mergeArrays(nums1,nums2));
    }
}
