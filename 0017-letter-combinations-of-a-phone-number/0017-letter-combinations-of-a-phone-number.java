class Solution {
    static void solve(String digits, int index, String mapping [], List<String> result, StringBuilder output){
        //Base Case -> Jaise hi Index input string k bahar nikal jayega,
        //iska mtlb, output string ready, h to push inside result wali list
        if(index >= digits.length()){
            result.add(output.toString());
            return;
        }

        //1 Case mujhe sovle krna h, iska mtlb ek block fill krdeta hu 
        // and baaki recursion sambhal lega
        int value = digits.charAt(index) - '0';
        String mappedString = mapping[value];

        //example -> Value = 5, mappedString = "jkl"
        //Current value and uski mapped string mere pass ready h
        //Current block pr use rakhdete h and baaki recusion ko dedenge
        for(int i = 0; i<mappedString.length(); i++){
            output.append(mappedString.charAt(i));
            solve(digits, index+1, mapping, result, output);
            //backtracting or undo step
            output.deleteCharAt(output.length() - 1);
        }
    }
    public List<String> letterCombinations(String digits) {
        String [] mapping = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        List<String> result = new ArrayList<>();
        int index = 0;
        StringBuilder output = new StringBuilder();
        solve(digits, index, mapping, result, output);
        return result;
    }
}