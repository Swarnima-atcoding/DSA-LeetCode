// Concatenation + array manipulation

class RotateString {
    public boolean roateString(String s, String goal){
        if(s.length() != goal.length()){
            return false;
        }
        String doubled = s + s;
        return doubled.contains(goal);
    }
}