class Solution {
    public String restoreString(String s, int[] indices) {
        StringBuilder t = new StringBuilder(s);
        for(int i=0;i<indices.length;i++)
        {
            t.setCharAt(indices[i],s.charAt(i));
        }
        return t.toString();
    }
}