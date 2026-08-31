package com.example.nativecal;

import android.app.*;
import android.os.*;
import android.widget.*;

public class MainActivity extends Activity {

    protected void onCreate(Bundle b){
        super.onCreate(b);

        LinearLayout L = new LinearLayout(this);
        L.setOrientation(LinearLayout.VERTICAL);

        EditText a = new EditText(this),
                c = new EditText(this);
        a.setHint("Number 1");
        c.setHint("Number 2");

        TextView r = new TextView(this);

        Button add = new Button(this), sub = new Button(this),
                mul = new Button(this), div = new Button(this);

        add.setText("Add");
        sub.setText("Sub");
        mul.setText("Mul");
        div.setText("Div");

        add.setOnClickListener(v -> calc(a, c, r, 1));
        sub.setOnClickListener(v -> calc(a, c, r, 2));
        mul.setOnClickListener(v -> calc(a, c, r, 3));
        div.setOnClickListener(v -> calc(a, c, r, 4));

        L.addView(a);
        L.addView(c);
        L.addView(r);
        L.addView(add);
        L.addView(sub);
        L.addView(mul);
        L.addView(div);

        setContentView(L);
    }

    void calc(EditText x, EditText y, TextView r, int op){
        try{
            double a = Double.parseDouble(x.getText().toString());
            double b = Double.parseDouble(y.getText().toString());
            double ans = 0;

            if(op == 1) ans = a + b;
            else if(op == 2) ans = a - b;
            else if(op == 3) ans = a * b;
            else if(op == 4){
                if(b == 0){ r.setText("Cannot divide by zero"); return; }
                ans = a / b;
            }

            r.setText("Result = " + ans);

        }catch(Exception e){
            r.setText("Invalid");
        }
    }
}
