import com.kingshuk.corejava.algorithms.stack.usecases.StackWithLinkedList;

void main(){
    String actualString = "Kingshuk";
    System.out.println("Reversed string is: "+ reverseString(actualString));
}

private static String reverseString(String givenString){
    StackWithLinkedList<Character> stack = new StackWithLinkedList<>();

    for(int i=0; i< givenString.length(); i++){
        stack.push(givenString.charAt(i));
    }

    char[] chars = new char[givenString.length()];

    for (int i = 0; i < chars.length; i++) {
        chars[i] = stack.pop();
    }

    return new String(chars);
}
