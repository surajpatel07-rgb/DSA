
class Solution {
    public String simplifyPath(String path) {

        Deque<String> st = new ArrayDeque<>();
       // ye seperate  krta h words and sybols ko
        String[] parts = path.split("/");

        for(String part : parts) {

            if(part.isEmpty() || part.equals(".")) {
                continue;
            }

            if(part.equals("..")) {

                if(!st.isEmpty()) {
                    st.pop();
                }

            }
            else {
                st.push(part);
            }
        }

        if(st.isEmpty()) {
            return "/";
        }

        StringBuilder str = new StringBuilder();

        while(!st.isEmpty()) {
            str.append("/");
            str.append(st.removeLast());
        }

        return str.toString();
    }
}
