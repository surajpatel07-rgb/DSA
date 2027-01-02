
class Solution {
    public String decodeString(String s) {

        Deque<StringBuilder> stringstack = new ArrayDeque<>();
        Deque<Integer> countstack = new ArrayDeque<>();

        int num = 0;
        StringBuilder str = new StringBuilder();

        for(char ch : s.toCharArray()) {

            if(Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }

            else if(ch == '[') {
                countstack.push(num);
                stringstack.push(str);

                num = 0;
                str = new StringBuilder();
            }

            else if(ch == ']') {

                int repeat = countstack.pop();
                StringBuilder prev = stringstack.pop();

                for(int i = 0; i < repeat; i++) {
                    prev.append(str);
                }

                str = prev;
            }

            else {
                str.append(ch);
            }
        }

        return str.toString();
    }
}
