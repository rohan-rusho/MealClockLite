package com.humonicsglobal.speakerrecognition;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;
import java.util.Locale;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private EditText editTextMealTime;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextMealTime = findViewById(R.id.editTextMealTime);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCard = findViewById(R.id.resultCard);
        textResult = findViewById(R.id.textResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateNextMealWindow();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateNextMealWindow() {
        String mealTimeStr = editTextMealTime.getText().toString().trim();

        if (mealTimeStr.isEmpty()) {
            Toast.makeText(this, "Enter your meal time (HH:mm).", Toast.LENGTH_SHORT).show();
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm", Locale.US);
        try {
            Date mealTime = sdf.parse(mealTimeStr);
            if (mealTime == null) throw new ParseException("Invalid", 0);

            Calendar cal = Calendar.getInstance();
            cal.setTime(mealTime);

            // Typical window: next meal after 3h to 5h from last meal
            Calendar minCal = (Calendar) cal.clone();
            minCal.add(Calendar.HOUR_OF_DAY, 3);
            Calendar maxCal = (Calendar) cal.clone();
            maxCal.add(Calendar.HOUR_OF_DAY, 5);

            String minNext;
            String maxNext;
            minNext = sdf.format(minCal.getTime());
            maxNext = sdf.format(maxCal.getTime());

            resultText = "Next meal window: " + minNext + " – " + maxNext;
            textResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (ParseException e) {
            Toast.makeText(this, "Enter time in HH:mm format.", Toast.LENGTH_SHORT).show();
            resultText = "Invalid time format. Use HH:mm";
            textResult.setText(resultText);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("MealClockLite Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextMealTime.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}