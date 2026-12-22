
class Solution {
    public String toGoatLatin(String sentence) {

        String[] words = sentence.split(" ");
        int count = 0;

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            String word = words[i];

            char ch = word.charAt(0);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' ||
                ch == 'O' || ch == 'U') {

                sb.append(word);

            } else {
                sb.append(word.substring(1));
                sb.append(ch);
            }

            sb.append("ma");

            for (int j = 0; j <= count; j++) {
                sb.append("a");
            }

            if (i != words.length - 1) {
                sb.append(" ");
            }

            count++;
        }

        return sb.toString();
    }
}
