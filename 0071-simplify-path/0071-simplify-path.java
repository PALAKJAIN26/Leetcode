class Solution {
    public String simplifyPath(String path) {
        String[] parts = path.split("/");
        String[] stack = new String[parts.length];
        int top = 0;

        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];

            if (part.length() == 0 || part.equals(".")) {
                continue;
            } else if (part.equals("..")) {
                if (top > 0) {
                    top--;
                }
            } else {
                stack[top] = part;
                top++;
            }
        }

        if (top == 0) {
            return "/";
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < top; i++) {
            result.append("/");
            result.append(stack[i]);
        }

        return result.toString();
    }
}