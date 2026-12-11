class Solution {
    public String longestCommonPrefix(String[] strs) {
        int minStrLen=strs[0].length();
        for(int i=1;i<strs.length;i++){
            minStrLen = Math.min( minStrLen , strs[i].length());
        }
        int l=0;
        // O(n^2) double loop: first loop the index of digit, second one the strs index 
        for(;l<minStrLen;l++){
           char s=strs[0].charAt(l);
            for(int j=1;j<strs.length;j++){
                if(!(s==strs[j].charAt(l))){
                    return strs[0].substring(0,l);
                }
            }
        }

        return strs[0].substring(0,l);
    }
}