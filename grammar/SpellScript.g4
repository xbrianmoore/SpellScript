// spellscript grammar - wizard-themed programming language
grammar SpellScript;

program : statement+ ;

statement
    : varDecl
    | funcDecl
    | ifStmt
    | whileStmt
    | forStmt
    | exprStmt
    ;

varDecl : BREW ID ASSIGN expr SEMI ;

funcDecl : CAST ID LPAREN params? RPAREN LBRACE statement* RBRACE ;

params : ID (COMMA ID)* ;

ifStmt : DIVINE LPAREN expr RPAREN LBRACE statement* RBRACE (OTHERWISE LBRACE statement* RBRACE)? ;

whileStmt : CHANT LPAREN expr RPAREN LBRACE statement* RBRACE ;

forStmt : ENCHANT LPAREN ID ASSIGN expr SEMI expr SEMI ID ASSIGN expr RPAREN LBRACE statement* RBRACE ;

exprStmt : expr SEMI ;

expr
    : primary
    | expr PLUS expr
    | expr MINUS expr
    | expr STAR expr
    | expr SLASH expr
    | expr AND expr
    | expr OR expr
    | NOT expr
    | expr LT expr
    | expr LE expr
    | expr GT expr
    | expr GE expr
    | expr EQ expr
    | expr NE expr
    | SPEAK expr
    | REVEAL expr
    ;

primary
    : NUMBER
    | STRING
    | TRUTH
    | FALSEHOOD
    | ID
    | ID LPAREN args? RPAREN
    | LPAREN expr RPAREN
    ;

args : expr (COMMA expr)* ;

// keywords
BREW : 'brew' ;
CAST : 'cast' ;
DIVINE : 'divine' ;
OTHERWISE : 'otherwise' ;
CHANT : 'chant' ;
ENCHANT : 'enchant' ;
SPEAK : 'speak' ;
REVEAL : 'reveal' ;
TRUTH : 'truth' ;
FALSEHOOD : 'falsehood' ;

// operators
ASSIGN : '=' ;
PLUS : '+' ;
MINUS : '-' ;
STAR : '*' ;
SLASH : '/' ;
AND : 'and' ;
OR : 'or' ;
NOT : 'not' ;
LT : '<' ;
LE : '<=' ;
GT : '>' ;
GE : '>=' ;
EQ : '==' ;
NE : '!=' ;

// delimiters
LPAREN : '(' ;
RPAREN : ')' ;
LBRACE : '{' ;
RBRACE : '}' ;
SEMI : ';' ;
COMMA : ',' ;

// literals
STRING : '"' (~["\r\n"])* '"' ;
NUMBER : [0-9]+ ('.' [0-9]+)? ;
ID : [a-zA-Z_][a-zA-Z0-9_]* ;

WS : [ \t\r\n]+ -> skip ;
COMMENT : '//' ~[\r\n]* -> skip ;
