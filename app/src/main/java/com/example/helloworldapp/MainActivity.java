package com.example.helloworldapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Button button = new Button(this);
        button.setText("Press me");
        button.setOnClickListener(view ->
                Toast.makeText(this, "Hello world!", Toast.LENGTH_SHORT).show()
        );

        FrameLayout.LayoutParams buttonParams = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.CENTER
        );

        FrameLayout root = new FrameLayout(this);
        root.addView(button, buttonParams);
        setContentView(root);
    }
}
