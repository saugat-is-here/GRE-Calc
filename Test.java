package np.saugat.grecalc;
public class Test {
 public static void main(String[] args){
 String[] cases={"1+2×4= 9","(1+2)×4= 12","4+6.73÷2= 7.365","(8.4+9.3)÷70=± -0.2528571","21×21+54×54=√ 57.939624","15±×15±×15±= -3375","6×5280÷3600= 8.8","43×60=m21×80=m16×100=mr÷(43+21+16)= 73.25","6÷0= ERROR","1±√ ERROR","10000000×10= ERROR","0.0000001÷2= 0","7+9e3= 10","9−4= 5","6÷0=C2+2= 4","2×(3+(6÷2))= 12","9mcr 0","1÷3= 0.3333333","2+9√= 5"};
 for(String test:cases){
 Calc calc=new Calc();
 for(char c:test.split(" ")[0].toCharArray())calc.press(c=='m'?"M+":c=='r'?"MR":c=='e'?"CE":c=='c'?"MC":String.valueOf(c));
 if(!calc.display().equals(test.split(" ")[1]))throw new AssertionError(test+" got "+calc.display());
 }
 System.out.println(cases.length+" passed");
 }
}