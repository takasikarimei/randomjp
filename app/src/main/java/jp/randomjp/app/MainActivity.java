package jp.randomjp.app;
import android.app.Activity; import android.os.Bundle; import android.view.View;
import android.widget.*; import android.graphics.Color;
import java.util.Random;
public class MainActivity extends Activity {

  protected void onCreate(Bundle saved){ super.onCreate(saved);
    LinearLayout l=root(); l.addView(tv("ランダム抽選JP",28));
    final EditText items=et("候補を改行で入力"); items.setMinLines(6); items.setGravity(48); l.addView(items);
    final TextView out=tv("",30); Button b=btn("抽選！"); Button dice=btn("サイコロを振る");
    l.addView(b); l.addView(dice); l.addView(out); setContentView(l);
    final Random r=new Random();
    b.setOnClickListener(v->{ String[] a=items.getText().toString().split("\n");
      java.util.List<String> list=new java.util.ArrayList<>();
      for(String s:a) if(!s.trim().isEmpty()) list.add(s.trim());
      out.setText(list.isEmpty()?"候補を入れてね":"当選: "+list.get(r.nextInt(list.size()))); });
    dice.setOnClickListener(v->out.setText("🎲 "+(r.nextInt(6)+1)));
  }

    LinearLayout root(){ LinearLayout l=new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL);
      l.setPadding(48,64,48,48); l.setBackgroundColor(0xFF121212); return l; }
    TextView tv(String s,float sz){ TextView t=new TextView(this); t.setText(s); t.setTextSize(sz);
      t.setTextColor(0xFFFFFFFF); t.setPadding(0,16,0,16); return t; }
    EditText et(String hint){ EditText e=new EditText(this); e.setHint(hint);
      e.setHintTextColor(0xFF888888); e.setTextColor(0xFFFFFFFF); e.setTextSize(20); return e; }
    Button btn(String s){ Button b=new Button(this); b.setText(s); b.setTextSize(18); return b; }
    double num(EditText e){ try{ return Double.parseDouble(e.getText().toString().trim()); }catch(Exception ex){ return Double.NaN; } }

}
