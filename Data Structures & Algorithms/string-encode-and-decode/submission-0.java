class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();
        for (String s : strs) {
            encoded.append(s.length())
                   .append("#")
                   .append(s);
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int start = 0;

        while (start < str.length()) {
            int delimiter = str.indexOf("#", start);
            int wordLength = Integer.parseInt(str.substring(start, delimiter));
            int wordStart = delimiter + 1;
            int wordEnd = wordStart + wordLength;

            result.add(str.substring(wordStart, wordEnd));
            start = wordEnd;
        }

        return result;
    }
}