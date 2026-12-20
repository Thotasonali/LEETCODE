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
        
        StringBuilder sb = new StringBuilder( );
        for (String dir : stack) {
            sb.append('/').append(dir);
        }
        return sb.toString();
        //return "/"+String.join("/",stack);
    }  
}
    
// we can use string builder instead of join it makes faster
