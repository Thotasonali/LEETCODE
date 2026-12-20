class Solution {
    public String simplifyPath(String path) {
        String[] parts=path.split("/");
        //for(String s:parts){
          //  System.out.println(s);
        //}
        //int n =parts.length;
        Deque<String> stack=new ArrayDeque<>();
        for(String s:parts){
            if(s.isEmpty() ||s.equals(".")) continue;
            else if(s.equals("..") ){
                if(!stack.isEmpty()){
                    stack.pollLast();
                }
            }
            else{
                stack.addLast(s);
               // System.out.println("s"+s);
            }


        }
        if(stack.isEmpty()){
            return "/";
        }
        

        return "/"+String.join("/",stack);
    }  
}
    