package basics;

public class ArraysAndStrings {

    private boolean isPalindrome(){
        return false;
    }

    static private String hasA(String[] input){
        StringBuilder result = new StringBuilder();
        for(String name: input){
            if(name.contains("a") || name.contains("A")){
                 result.append(", ").append(name);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String[] names = {"Alice", "Bob", "Charlie", "Diana", "Ethan", "Fiona", "George", "Hannah", "Ian", "Julia"};

        System.out.println(hasA(names));
    }
}
