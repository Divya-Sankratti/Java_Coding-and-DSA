#include <stdio.h>
#include <ctype.h>

char stack[100];
int top = -1;

int prec(char c) {
    if (c == '^') return 3;
    if (c == '*' || c == '/') return 2;
    if (c == '+' || c == '-') return 1;
    return 0;                       // '(' has lowest priority
}

int main() {
    char infix[100], postfix[100];
    int k = 0;

    printf("Enter infix expression: ");
    scanf("%99s", infix);

    for (int i = 0; infix[i]; i++) {
        char c = infix[i];

        if (isalnum(c))                         // operand -> output
            postfix[k++] = c;

        else if (c == '(')                      // push '('
            stack[++top] = c;

        else if (c == ')') {                    // pop until '('
            while (top != -1 && stack[top] != '(')
                postfix[k++] = stack[top--];
            top--;                              // discard '('
        }

        else {                                  // operator
            while (top != -1 &&
                  (prec(stack[top]) > prec(c) ||
                  (prec(stack[top]) == prec(c) && c != '^')))
                postfix[k++] = stack[top--];
            stack[++top] = c;
        }
    }

    while (top != -1)                           // flush remaining operators
        postfix[k++] = stack[top--];

    postfix[k] = '\0';
    printf("Postfix expression: %s\n", postfix);
    return 0;
}
