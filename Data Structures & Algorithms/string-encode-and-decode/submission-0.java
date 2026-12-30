class Solution {

    public String encode(List<String> strs) 
    {
        StringBuilder encoded_string  = new StringBuilder();
        for (String s : strs) 
        {
        encoded_string.append(s.length()).append('#').append(s);
        }
               return encoded_string.toString();
    }

    public List<String> decode(String str) {
              List<String> decocded_strs=new ArrayList<>();
              int i=0;
              while (i < str.length()) {
                 int j = i;
              while (str.charAt(j) != '#') 
               {
                 j++;
               }

                 int len = Integer.parseInt(str.substring(i, j));
                 int start = j + 1;
                 int end = start + len;

                 decocded_strs.add(str.substring(start, end));
                i = end;
    }

             return decocded_strs;
    }
}
