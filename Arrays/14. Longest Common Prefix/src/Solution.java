import java.util.Arrays;
import java.util.stream.IntStream;

class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String first = strs[0], last = strs[strs.length - 1];

        String ans = IntStream.range(0, strs[0].length())
                .takeWhile(i -> first.charAt(i) == last.charAt(i))
                .map(i -> first.charAt(i))
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();

        return ans;


    }
}