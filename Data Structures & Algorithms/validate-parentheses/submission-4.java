class Solution {
    public boolean isValid(String s) {
        char[] arr = s.toCharArray();
        if (arr.length % 2 != 0) {
            return false;
        }

        int top = -1;

        for (int i = 0; i < arr.length; i++) {
            char c = arr[i];

            if (c == '[' || c == '(' || c == '{') {
                top++;
                arr[top] = c;
            } else {
                if (top < 0) {
                    return false;
                }

                char open = arr[top];
                if (c == ']' && open != '[') return false;
                if (c == ')' && open != '(') return false;
                if (c == '}' && open != '{') return false;

                top--;
            }
        }

        return top == -1;
    }
}