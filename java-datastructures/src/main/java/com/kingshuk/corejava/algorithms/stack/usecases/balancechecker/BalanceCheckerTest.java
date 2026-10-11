import com.kingshuk.corejava.algorithms.stack.usecases.StackWithLinkedList;

void main(){
    String brackets = "([)]";
    System.out.println("Are brackets balanced? "+ isBalanced(brackets));

}

private static boolean isBalanced(String brackets){
    StackWithLinkedList<Character> stack = new StackWithLinkedList<>();

    for (int i = 0; i < brackets.length(); i++) {
        char theChar = brackets.charAt(i);

        if(theChar == '(' || theChar == '{' || theChar == '['){
            stack.push(theChar);
            continue;
        }

        //In case none of these characters are opening brackets
        if(stack.isEmpty()){
            return false;
        }

        char poppedChar;

        if(theChar == ')'){
            poppedChar = stack.pop();
            if(poppedChar != '('){
                return false;
            }
        }else if(theChar == '}'){
            poppedChar = stack.pop();
            if(poppedChar != '{'){
                return false;
            }
        }else{
            poppedChar = stack.pop();
            if(poppedChar != '['){
                return false;
            }
        }
    }

    return stack.isEmpty();
}
