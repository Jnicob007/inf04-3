package com.example.desktopuwa;

import android.animation.ArgbEvaluator;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {
    LinearLayout colorLinearLayout;
    SeekBar redSeekBar;
    TextView redTextView;
    SeekBar greenSeekBar;
    TextView greenTextView;
    SeekBar blueSeekBar;
    TextView blueTextView;
    Button downloadBtn;
    TextView colorTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        colorLinearLayout = findViewById(R.id.colorLinearLayout);
        redSeekBar = findViewById(R.id.redSeekBar);
        redTextView = findViewById(R.id.redTextView);
        greenSeekBar = findViewById(R.id.greenSeekBar);
        greenTextView = findViewById(R.id.greenTextView);
        blueSeekBar = findViewById(R.id.blueSeekBar);
        blueTextView = findViewById(R.id.blueTextView);
        downloadBtn = findViewById(R.id.downloadBtn);
        colorTextView = findViewById(R.id.colorTextView);

        redSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                redTextView.setText(String.valueOf(progress));
                colorLinearLayout.setBackgroundColor(Color.rgb(progress, greenSeekBar.getProgress(), blueSeekBar.getProgress()));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        greenSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                greenTextView.setText(String.valueOf(progress));
                colorLinearLayout.setBackgroundColor(Color.rgb(redSeekBar.getProgress(), progress, blueSeekBar.getProgress()));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        blueSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                blueTextView.setText(String.valueOf(progress));
                colorLinearLayout.setBackgroundColor(Color.rgb(redSeekBar.getProgress(), greenSeekBar.getProgress(), progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        downloadBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                colorTextView.setBackgroundColor(Color.rgb(redSeekBar.getProgress(), greenSeekBar.getProgress(), blueSeekBar.getProgress()));
                colorTextView.setText(redSeekBar.getProgress() + ", " + greenSeekBar.getProgress() + ", " + blueSeekBar.getProgress());
            }
        });
    }
}