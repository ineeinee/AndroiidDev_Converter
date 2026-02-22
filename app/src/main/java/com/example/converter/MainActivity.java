package com.example.converter;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        EditText Grams;
        Button convert;
        TextView result;

        Grams = findViewById(R.id.edtugram);
        convert = findViewById(R.id.btncon);
        result = findViewById(R.id.tvresult);

        // Button click action
        convert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                String gramsText = Grams.getText().toString();

                if (!gramsText.isEmpty()) {
                    double grams = Double.parseDouble(gramsText);
                    double kilograms = grams / 1000;

                    result.setText(
                            "The " + grams + " grams is equal to " + kilograms + " kg."
                    );
                } else {
                    result.setText("Please enter a value in grams.");
                }
            }
        });
    }
}