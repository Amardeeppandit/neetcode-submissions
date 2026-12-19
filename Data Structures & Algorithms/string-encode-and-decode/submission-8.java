class Solution {

    public String encode(List<String> strs) {
        String encoded = "" ;
        for(String str : strs){
            encoded = encoded + str;
            encoded = encoded + "₹";
        }
        return encoded;
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        String str1 = "";
        for(int i = 0 ; i < str.length() ; i++){
            if(str.charAt(i) == '₹'){
                list.add(str1);
                str1 = "";
                continue;
            }
            str1 = str1 + str.charAt(i);      
        }
        return list;
    }
}
