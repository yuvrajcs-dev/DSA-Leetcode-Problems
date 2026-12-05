class Solution {
    public String resultingString(String s) {
        Stack<Character> str =new Stack<>();
        for(char ch : s.toCharArray()){
            if(!str.isEmpty()){
                char top=str.peek();
                if(Math.abs(top-ch)==1 || Math.abs(top-ch)==25){
                    str.pop();
                    continue;
                }

            }
            str.push(ch);
        }
        StringBuilder ans=new StringBuilder();
        for(char ch : str){
            ans.append(ch);
        }
        return ans.toString();
    }
}