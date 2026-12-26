class Solution {
    public void rotate(int[][] arr) {
        
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<i; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        for(int i=0; i<arr.length; i++){
            int st=0;
            int en=arr.length-1;
            while(st < en){
                int temp = arr[i][st];
                arr[i][st] = arr[i][en];
                arr[i][en] = temp;
                st++;
                en--;
            }
        }
    }
}