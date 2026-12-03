class Solution {
    public int longestCommonSubsequence(String text1, String text2) {

    int len1 = text1.length()+1;
    int len2 = text2.length()+1;
    int[][] arr = new int[len1][len2];

    for(int i=0;i<len1-1;i++){
	    for(int j=0;j<len2-1;j++){
		    if(text1.charAt(i) == text2.charAt(j)){
			    arr[i+1][j+1] = Math.max(arr[i][j]+1,arr[i][j+1]);
		    }
		    else{
			    arr[i+1][j+1] = Math.max(arr[i+1][j],arr[i][j+1]);
		    }

	    }

    }

    return arr[len1-1][len2-1];
    }
}

