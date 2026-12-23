class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
       if(s1.length()>s2.length())
       {
        return false;
       }
       for(int i=0;i<=s2.length()-s1.length();i++)
       {
         String a=s2.substring(i,i+s1.length());
         if(s1.length()==a.length())
         {
            char x[]=s1.toCharArray();
            char y[]=a.toCharArray();
            Arrays.sort(x);
            Arrays.sort(y);
            if(Arrays.equals(x,y))
            {
                return true;
            }
         }
       }
        return false;
    }
}