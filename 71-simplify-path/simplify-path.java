class Solution {
    public String simplifyPath(String path) {
        
        Stack<String> stack = new Stack<>();

        for (String i : path.split("/")) {

            if (i.equals("") || i.equals(".")) {
                continue;
            }

            else if (i.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }

            else {
                stack.push(i);
            }
        }

        return "/" + String.join("/", stack);
    }
}