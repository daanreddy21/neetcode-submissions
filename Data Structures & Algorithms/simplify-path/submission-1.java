class Solution {
    public String simplifyPath(String path) {
        String []arr=path.split("/");
        String res="/";
        Stack<String>stack= new Stack<>();
        for(String i:arr){
            String temp=i.trim();
            if(temp.isEmpty()||temp.equals(".")) continue;
            if(temp.equals("..")){
                if(!stack.isEmpty()) stack.pop();
            }
            else{
                stack.push(temp);
            }

        }
        for(int i=0; i<stack.size();i++){
            if(i==stack.size()-1){
                res=res+stack.get(i);
            }
            else{
                res=res+stack.get(i)+"/";
            }

        }
        return res;
        
    }
}