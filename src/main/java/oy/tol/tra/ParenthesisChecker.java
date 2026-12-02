package oy.tol.tra;

public class ParenthesisChecker {

   private ParenthesisChecker() {
   }

   public static int checkParentheses(StackInterface<Character> stack, String fromString) throws ParenthesesException {
      int count = 0;
      for (int index = 0; index < fromString.length(); index++) {
         char character = fromString.charAt(index);
         if (character == '(' || character == '[' || character == '{') {
            try {
               stack.push(character);
            } catch (StackAllocationException e) {
               throw new ParenthesesException("Could not push to the stack", ParenthesesException.STACK_FAILURE);
            }
            count++;
         } else if (character == ')' || character == ']' || character == '}') {
            count++;
            if (stack.isEmpty()) {
               throw new ParenthesesException("Too many closing parentheses",
                     ParenthesesException.TOO_MANY_CLOSING_PARENTHESES);
            }
            char opening = stack.pop();
            if ((character == ')' && opening != '(')
                  || (character == ']' && opening != '[')
                  || (character == '}' && opening != '{')) {
               throw new ParenthesesException("Parentheses in wrong order",
                     ParenthesesException.PARENTHESES_IN_WRONG_ORDER);
            }
         }
      }
      if (!stack.isEmpty()) {
         throw new ParenthesesException("Too few closing parentheses",
               ParenthesesException.TOO_FEW_CLOSING_PARENTHESES);
      }
      return count;
   }
}