package np.saugat.grecalc;
import java.math.*;
import java.util.*;

final class Calc implements java.io.Serializable {
    private final Stack<BigDecimal> values = new Stack<>();
    private final Stack<String> ops = new Stack<>();
    private BigDecimal value = BigDecimal.ZERO, memory = BigDecimal.ZERO;
    private String input = "";
    boolean error, stored;
    private boolean waiting = true, finished;
    static final MathContext MC = MathContext.DECIMAL128;

    String display() {
        if (error) return "ERROR";
        if (!input.isEmpty()) return input;
        if (value.abs().compareTo(new BigDecimal("0.0000001")) < 0) return "0";
        return value.setScale(8-Math.max(1,value.precision()-value.scale()),RoundingMode.HALF_UP)
                .stripTrailingZeros().toPlainString();
    }
    void set(BigDecimal n) {
        if (n.abs().compareTo(BigDecimal.valueOf(99999999))>0) throw new ArithmeticException();
        value=n;
        input="";
        waiting=false;
    }
    int priority(String k) {return k.equals("(")?0:"×÷".contains(k)?2:1;}
    void reduce() {
        String op=ops.pop();
        BigDecimal a=values.pop();
        switch(op) {
            case "+": set(a.add(value,MC));break;
            case "−": set(a.subtract(value,MC));break;
            case "×": set(a.multiply(value,MC));break;
            case "÷": set(a.divide(value,MC));break;
        }
    }
    void press(String k) {
        if(k.equals("C")){
            ops.clear();values.clear();set(BigDecimal.ZERO);
            waiting=true;finished=error=false;return;
        }
        if(error)return;
        try {
            switch(k){
                case "MC": stored=false;memory=BigDecimal.ZERO;return;
                case "M+":
                    BigDecimal sum=memory.add(value,MC);
                    if(sum.abs().compareTo(BigDecimal.valueOf(99999999))>0)throw new ArithmeticException();
                    memory=sum;stored=true;input="";return;
                case "MR": set(memory);finished=false;return;
                case "CE": set(BigDecimal.ZERO);finished=false;return;
                case "±": set(value.negate());return;
                case "√":
                    if(value.signum()<0)throw new ArithmeticException();
                    set(BigDecimal.valueOf(Math.sqrt(value.doubleValue())));return;
                case "(":
                    if(ops.size()>128)return;
                    if(!waiting&&!finished)press("×");
                    ops.push(k);input="";waiting=true;finished=false;return;
                case ")": case "=":
                    boolean close=k.equals(")");
                    if(close&&!ops.contains("("))return;
                    if(waiting&&!ops.empty())return;
                    while(!ops.empty()){
                        if(ops.peek().equals("(")){ops.pop();if(close)break;}
                        else reduce();
                    }
                    set(value);finished=!close;return;
                case "+": case "−": case "×": case "÷":
                    if(waiting&&!ops.empty()){
                        if(!ops.peek().equals("(")){ops.pop();ops.push(k);return;}
                        if(k.equals("−"))set(BigDecimal.ZERO);else return;
                    }
                    while(!ops.empty()&&priority(ops.peek())>=priority(k))reduce();
                    ops.push(k);values.push(value);input="";waiting=true;finished=false;return;
                default:
                    if(k.equals(".")){
                        if(input.contains("."))return;
                        if(input.isEmpty())input="0";
                    } else if(input.equals("0"))input="";
                    if(input.replace(".","").length()>=8)return;
                    input+=k;value=new BigDecimal(input);waiting=false;finished=false;
            }
        }catch(ArithmeticException e){error=true;}
    }
}