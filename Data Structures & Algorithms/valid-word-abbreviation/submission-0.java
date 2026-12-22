class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        if(word.equals(abbr))
        return true;

        int n = word.length();
        int n1 = abbr.length();

        int i=0, j=0;

        while(i < n && j < n1){
            if(abbr.charAt(j) == '0')
            return false;

            if(Character.isLetter(abbr.charAt(j))){
            if( word.charAt(i) == abbr.charAt(j)){
                i++;
                j++;
            }
            else
            return false;
            }
            else if(Character.isDigit(abbr.charAt(j))){
                int sublen = 0;
                while(j < n1 && Character.isDigit(abbr.charAt(j))){
                    sublen = sublen * 10 + ((abbr.charAt(j) - '0'));
                    j++;
                }
                i+=sublen;
            }

        }

        return i==n && j == n1;
    }
}