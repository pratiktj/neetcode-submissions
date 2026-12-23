class Solution {
    public boolean isPalindrome(String s) {
        char str1[]=s.toCharArray();
        int i=0;int mid = str1.length / 2;
        int j=str1.length-1;
    
        
        while(i<j)
        {
               if(!Character.isLetterOrDigit(str1[i]))
               {
                i++;
                continue;
               }
               if(!Character.isLetterOrDigit(str1[j]))
               { 
                j--;
                 continue;
               }
                if(Character.toLowerCase(str1[i]) != Character.toLowerCase(str1[j]))
                {
                    return false;
                }
             

            i++;
            j--;
            
        }
        return true;
    }
}
