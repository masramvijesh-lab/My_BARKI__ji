package com.barki.assistant;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("BARKI AI is alive");
        tv.setTextSize(24f);
        tv.setPadding(48, 96, 48, 48);
        setContentView(tv);
    }
}
