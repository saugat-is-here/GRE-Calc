package np.saugat.grecalc;
import android.app.Activity;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import android.util.TypedValue;

public class Main extends Activity {
    Calc calc=new Calc();
    float u;
    FrameLayout panel;
    TextView screen,mem;
    int px(float n){return Math.round(n*u);}
    GradientDrawable bg(int color,int edge,float radius){
        GradientDrawable d=new GradientDrawable();
        d.setColor(color);d.setCornerRadius(px(radius));d.setStroke(Math.max(1,px(.8f)),edge);return d;
    }
    TextView label(String s,int x,int y,int w,int h,int size){
        TextView t=new TextView(this);
        t.setPadding(0,0,0,0);t.setGravity(Gravity.CENTER);t.setSingleLine();t.setIncludeFontPadding(false);
        t.setTextSize(TypedValue.COMPLEX_UNIT_PX,px(size));t.setText(s);t.setTextColor(Color.BLACK);
        FrameLayout.LayoutParams p=new FrameLayout.LayoutParams(px(w),px(h));
        p.leftMargin=px(x);p.topMargin=px(y);panel.addView(t,p);return t;
    }
    void key(String s,int x,int y,int w,int h,int size,int color,boolean bold){
        TextView t=label(s,x,y,w,h,size);
        t.setTypeface(Typeface.create("sans-serif-condensed",bold?1:0));
        boolean light=color==Color.WHITE||s.equals("X");
        t.setTextColor(light?0xff151515:Color.WHITE);
        t.setBackground(new RippleDrawable(android.content.res.ColorStateList.valueOf(0x44777777),
            bg(color,light?0xffa5a5a5:0x55000000,4),null));
        t.setElevation(px(1));t.setFocusable(true);
        if(s.equals("X"))t.setContentDescription("Close calculator");
        t.setOnClickListener(v->{
            if(s.equals("X")){finish();return;}
            if(s.equals("Transfer Display")){
                if(!calc.error){
                    String n=calc.display().replaceFirst("\\.$","");
                    ((ClipboardManager)getSystemService(CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("Result",n));
                    if(android.os.Build.VERSION.SDK_INT<33)Toast.makeText(this,"Copied "+n,Toast.LENGTH_SHORT).show();
                }
            }else{calc.press(s);refresh();}
        });
    }
    void refresh(){
        String s=calc.display();
        if(!calc.error){
            if(!s.contains("."))s+=".";
            for(int i=s.indexOf(".")-3;i>(s.startsWith("-")?1:0);i-=3)s=s.substring(0,i)+","+s.substring(i);
        }
        screen.setText(s);mem.setText(calc.stored?"M":"");
    }
    protected void onSaveInstanceState(Bundle state){super.onSaveInstanceState(state);state.putSerializable("calc",calc);}
    public void onCreate(Bundle state){
        super.onCreate(state);
        if(state!=null)calc=(Calc)state.getSerializable("calc");
        LinearLayout page=new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setBackgroundColor(0xfff6f7f9);
        page.setFitsSystemWindows(true);
        FrameLayout root=new FrameLayout(this);
        page.addView(root,new LinearLayout.LayoutParams(-1,0,1));
        getLayoutInflater().inflate(R.layout.sp_signature,page,true);
        setContentView(page);
        
        root.addOnLayoutChangeListener((v,l,t,r,b,ol,ot,or,ob)->{
            float scale=Math.min(getResources().getDisplayMetrics().density*1.86f,
                Math.min((r-l-v.getPaddingLeft()-v.getPaddingRight())/236f,(b-t-v.getPaddingTop()-v.getPaddingBottom())/386f));
            if(scale>0&&scale!=u){u=scale;draw(root);}
        });
    }
    void draw(FrameLayout root){
        root.removeAllViews();panel=new FrameLayout(this);
        panel.setBackground(bg(0xffd4d4d6,0xffadadb0,6));panel.setElevation(px(6));
        root.addView(panel,new FrameLayout.LayoutParams(px(218),px(362),Gravity.CENTER));
        key("X",182,6,29,30,20,0xffe6e6e6,false);
        label("",8,42,202,47,12).setBackground(bg(Color.WHITE,0xffc4c4c4,4));
        mem=label("",10,43,20,45,12);
        screen=label("",30,43,171,45,21);screen.setTypeface(Typeface.DEFAULT_BOLD);
        screen.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);screen.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        String[] keys="MR MC M+ ( ) 7 8 9 ÷ C 4 5 6 × CE 1 2 3 − √ ± 0 . + =".split(" ");
        for(int i=0;i<25;i++){
            String k=keys[i];boolean dark=i<3||i==24;
            int c=dark?0xff154362:k.startsWith("C")?0xffc85b13:"0123456789.".contains(k)?Color.WHITE:0xff346f9e;
            key(k,11+i%5*40,94+i/5*44,36,39,i<3?16:19,c,dark);
        }
        key("Transfer Display",8,314,202,41,17,0xff737375,true);refresh();
    }
}