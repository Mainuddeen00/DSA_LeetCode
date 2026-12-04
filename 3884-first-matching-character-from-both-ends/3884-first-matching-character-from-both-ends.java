class Solution {
    public int firstMatchingIndex(String s) {

        int n = s.length();
         
        int i = 0;
        int j = n-1;

        while(i <= j){


            char chr1 = s.charAt(i);
            char chr2 = s.charAt(j);

            if(chr1 == chr2){
                return i;
            }

            i++;
            j--;
        }

        return -1;
        
    }
}