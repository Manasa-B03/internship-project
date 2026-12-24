package first;
import java.util.*;
 class 
 
 
{

	public static void main(String[] args) {

		        String input = "a a b c a d b c a";
		        String[] chars = input.split(" ");
		        String longestSubstr = findLongestUniqueSubstring(chars);
		        
		        System.out.println(longestSubstr);
		    }

		       

		        
		            public static String findLongestUniqueSubstring(String[] chars) {

		          Map<String, Integer> seen = new HashMap<>();
		          int start = 0, maxLength = 0, maxStart = 0;
		          for (int end = 0; end < chars.length; end++) {
			            String currentChar = chars[end];		    
		            
		            }
		      if (seen.containsKey(currentChar) && seen.get(currentChar) >= start) {
		      start = seen.get(currentChar) + 1;
		      }
		            seen.put(currentChar,end);

		            if(end - start + 1 > maxLength) {
		                maxLength = end - start + 1;
		                maxStart = start;
		            }
		        }

		        StringBuilder result = new StringBuilder(); {
		        for(int i = maxStart; i < maxStart + maxLength; i++) {
		            result.append(chars[i]);
		            if (i != maxStart + maxLength - 1) {
		                result.append(" ");
		            }
		        }

		        return result.toString();
		    }
}