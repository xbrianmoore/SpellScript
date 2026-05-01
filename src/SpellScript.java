import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

// simple spellscript interpreter
public class SpellScript {
    
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.err.println("usage: java SpellScript <file.spell>");
            System.exit(1);
        }
        
        try {
            // read spell file
            String source = new String(Files.readAllBytes(Paths.get(args[0])));
            
            // parse
            CharStream input = CharStreams.fromString(source);
            SpellScriptLexer lexer = new SpellScriptLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            SpellScriptParser parser = new SpellScriptParser(tokens);
            
            ParseTree tree = parser.program();
            
            // execute
            Interpreter interp = new Interpreter();
            interp.visit(tree);
            
        } catch (Exception e) {
            System.err.println("error: " + e.getMessage());
            System.exit(1);
        }
    }
}

// interpreter using visitor pattern
class Interpreter extends SpellScriptBaseVisitor<Object> {
    private Map<String, Object> vars = new HashMap<>();
    private Map<String, Function> funcs = new HashMap<>();
    private boolean returning = false;
    private Object retVal = null;
    
    static class Function {
        List<String> params;
        List<SpellScriptParser.StatementContext> body;
        Function(List<String> p, List<SpellScriptParser.StatementContext> b) {
            params = p;
            body = b;
        }
    }
    
    @Override
    public Object visitProgram(SpellScriptParser.ProgramContext ctx) {
        for (var stmt : ctx.statement()) {
            visit(stmt);
            if (returning) break;
        }
        return null;
    }
    
    @Override
    public Object visitVarDecl(SpellScriptParser.VarDeclContext ctx) {
        // brew x = 5
        String name = ctx.ID().getText();
        Object val = visit(ctx.expr());
        vars.put(name, val);
        return null;
    }
    
    @Override
    public Object visitFuncDecl(SpellScriptParser.FuncDeclContext ctx) {
        // cast foo(x, y) { ... }
        String name = ctx.ID().getText();
        List<String> params = new ArrayList<>();
        if (ctx.params() != null) {
            for (var id : ctx.params().ID()) {
                params.add(id.getText());
            }
        }
        funcs.put(name, new Function(params, ctx.statement()));
        return null;
    }
    
    @Override
    public Object visitIfStmt(SpellScriptParser.IfStmtContext ctx) {
        // divine (cond) { ... } otherwise { ... }
        boolean cond = isTruthy(visit(ctx.expr()));
        int blocks = ctx.LBRACE().size();
        
        if (cond) {
            int count = 0;
            for (var stmt : ctx.statement()) {
                if (count >= ctx.statement().size() / 2 && blocks > 1) break;
                visit(stmt);
                if (returning) break;
                count++;
            }
        } else if (blocks > 1) {
            int start = ctx.statement().size() / 2;
            for (int i = start; i < ctx.statement().size(); i++) {
                visit(ctx.statement().get(i));
                if (returning) break;
            }
        }
        return null;
    }
    
    @Override
    public Object visitWhileStmt(SpellScriptParser.WhileStmtContext ctx) {
        // chant (x < 5) { ... }
        while (isTruthy(visit(ctx.expr()))) {
            for (var stmt : ctx.statement()) {
                visit(stmt);
                if (returning) break;
            }
            if (returning) break;
        }
        return null;
    }
    
    @Override
    public Object visitForStmt(SpellScriptParser.ForStmtContext ctx) {
        // enchant (i = 0; i < 5; i = i + 1) { ... }
        String var = ctx.ID(0).getText();
        Object init = visit(ctx.expr(0));
        vars.put(var, init);
        
        while (isTruthy(visit(ctx.expr(1)))) {
            for (var stmt : ctx.statement()) {
                visit(stmt);
                if (returning) break;
            }
            if (returning) break;
            
            String stepVar = ctx.ID(1).getText();
            Object step = visit(ctx.expr(2));
            vars.put(stepVar, step);
        }
        return null;
    }
    
    @Override
    public Object visitExprStmt(SpellScriptParser.ExprStmtContext ctx) {
        visit(ctx.expr());
        return null;
    }
    
    @Override
    public Object visitExpr(SpellScriptParser.ExprContext ctx) {
        // handle different expression types
        
        // speak
        if (ctx.SPEAK() != null) {
            Object val = visit(ctx.expr(0));
            System.out.println(stringify(val));
            return val;
        }
        
        // reveal
        if (ctx.REVEAL() != null) {
            Object val = visit(ctx.expr(0));
            retVal = val;
            returning = true;
            return val;
        }
        
        // not
        if (ctx.NOT() != null) {
            return !isTruthy(visit(ctx.expr(0)));
        }
        
        // binary ops
        if (ctx.getChildCount() == 3) {
            Object left = visit(ctx.expr(0));
            Object right = visit(ctx.expr(1));
            String op = ctx.getChild(1).getText();
            
            if (op.equals("+")) return add(left, right);
            if (op.equals("-")) return toNum(left) - toNum(right);
            if (op.equals("*")) return toNum(left) * toNum(right);
            if (op.equals("/")) {
                double r = toNum(right);
                if (r == 0) throw new RuntimeException("divide by zero");
                return toNum(left) / r;
            }
            if (op.equals("<")) return toNum(left) < toNum(right);
            if (op.equals("<=")) return toNum(left) <= toNum(right);
            if (op.equals(">")) return toNum(left) > toNum(right);
            if (op.equals(">=")) return toNum(left) >= toNum(right);
            if (op.equals("==")) return equals(left, right);
            if (op.equals("!=")) return !equals(left, right);
            if (op.equals("and")) return isTruthy(left) && isTruthy(right);
            if (op.equals("or")) return isTruthy(left) || isTruthy(right);
        }
        
        return visit(ctx.primary());
    }
    
    @Override
    public Object visitPrimary(SpellScriptParser.PrimaryContext ctx) {
        if (ctx.NUMBER() != null) {
            String n = ctx.NUMBER().getText();
            return n.contains(".") ? Double.parseDouble(n) : Long.parseLong(n);
        }
        if (ctx.STRING() != null) {
            String s = ctx.STRING().getText();
            return s.substring(1, s.length() - 1);
        }
        if (ctx.TRUTH() != null) return true;
        if (ctx.FALSEHOOD() != null) return false;
        if (ctx.ID() != null && ctx.LPAREN() == null) {
            String name = ctx.ID().getText();
            if (!vars.containsKey(name)) throw new RuntimeException("variable " + name + " not brewed");
            return vars.get(name);
        }
        if (ctx.ID() != null && ctx.LPAREN() != null) {
            return callFunc(ctx.ID().getText(), ctx.args());
        }
        if (ctx.expr() != null) return visit(ctx.expr());
        return null;
    }
    
    private Object callFunc(String name, SpellScriptParser.ArgsContext args) {
        if (!funcs.containsKey(name)) throw new RuntimeException("function " + name + " not cast");
        Function f = funcs.get(name);
        
        List<Object> argVals = new ArrayList<>();
        if (args != null) {
            for (var e : args.expr()) {
                argVals.add(visit(e));
            }
        }
        
        if (f.params.size() != argVals.size()) {
            throw new RuntimeException("function " + name + " expects " + f.params.size() + " args");
        }
        
        Map<String, Object> saved = new HashMap<>(vars);
        for (int i = 0; i < f.params.size(); i++) {
            vars.put(f.params.get(i), argVals.get(i));
        }
        
        Object result = null;
        boolean wasReturning = returning;
        returning = false;
        Object wasRetVal = retVal;
        retVal = null;
        
        for (var stmt : f.body) {
            visit(stmt);
            if (returning) {
                result = retVal;
                break;
            }
        }
        
        vars = saved;
        returning = wasReturning;
        retVal = wasRetVal;
        return result;
    }
    
    private Object add(Object a, Object b) {
        if (a instanceof String || b instanceof String) {
            return stringify(a) + stringify(b);
        }
        return toNum(a) + toNum(b);
    }
    
    private boolean equals(Object a, Object b) {
        if (a instanceof String || b instanceof String) {
            return stringify(a).equals(stringify(b));
        }
        if (a instanceof Boolean && b instanceof Boolean) {
            return a.equals(b);
        }
        return toNum(a) == toNum(b);
    }
    
    private double toNum(Object o) {
        if (o instanceof Number) return ((Number) o).doubleValue();
        if (o instanceof Boolean) return (Boolean) o ? 1.0 : 0.0;
        throw new RuntimeException("cannot convert to number");
    }
    
    private String stringify(Object o) {
        if (o == null) return "";
        if (o instanceof String) return (String) o;
        if (o instanceof Boolean) return (Boolean) o ? "truth" : "falsehood";
        if (o instanceof Double) {
            double d = (Double) o;
            return d == (long) d ? String.valueOf((long) d) : String.valueOf(d);
        }
        return o.toString();
    }
    
    private boolean isTruthy(Object o) {
        if (o instanceof Boolean) return (Boolean) o;
        if (o instanceof Number) return ((Number) o).doubleValue() != 0;
        if (o instanceof String) return !((String) o).isEmpty();
        return o != null;
    }
}
