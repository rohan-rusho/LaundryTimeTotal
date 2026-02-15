package com.sts.ss;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextWashTime, editTextDryTime;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textLaundryTimeTotalResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextWashTime = findViewById(R.id.editTextWashTime);
        editTextDryTime = findViewById(R.id.editTextDryTime);
        btnCalculate = findViewById(R.id.btnCalculateLaundryTimeTotal);
        btnCopy = findViewById(R.id.btnCopyLaundryTimeTotal);
        btnShare = findViewById(R.id.btnShareLaundryTimeTotal);
        btnReset = findViewById(R.id.btnResetLaundryTimeTotal);
        resultCard = findViewById(R.id.resultCardLaundryTimeTotal);
        textLaundryTimeTotalResult = findViewById(R.id.textLaundryTimeTotalResult);

        resultCard.setVisibility(View.VISIBLE);
        textLaundryTimeTotalResult.setText("Total laundry time will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLaundryTimeTotal();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateLaundryTimeTotal() {
        String washStr = editTextWashTime.getText().toString().trim();
        String dryStr = editTextDryTime.getText().toString().trim();

        if (washStr.isEmpty() || dryStr.isEmpty()) {
            Toast.makeText(this, "Enter wash time and dry time.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int wash = Integer.parseInt(washStr);
            int dry = Integer.parseInt(dryStr);

            if (wash < 0 || dry < 0) {
                resultText = "Times must be ≥ 0.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                int total = wash + dry;
                resultText = "Total Laundry Time: " + total + " min";
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textLaundryTimeTotalResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textLaundryTimeTotalResult.setText("Total laundry time will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("LaundryTimeTotal Result", resultText);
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
        editTextWashTime.setText("");
        editTextDryTime.setText("");
        resultText = "";
        textLaundryTimeTotalResult.setText("Total laundry time will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}