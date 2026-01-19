package com.GadgetGlobal.SweettapSaga;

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

public class MainActivity extends AppCompatActivity {

    private EditText editTextPending;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPending = findViewById(R.id.editTextPending);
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
                calculateCarryoverLoad();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateCarryoverLoad() {
        String pendingStr = editTextPending.getText().toString().trim();

        if (pendingStr.isEmpty()) {
            Toast.makeText(this, "Enter the number of pending tasks.", Toast.LENGTH_SHORT).show();
            return;
        }

        int pending;
        try {
            pending = Integer.parseInt(pendingStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid whole number.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (pending < 0) {
            resultText = "Pending tasks can't be negative.";
            textResult.setText(resultText);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
            return;
        }

        if (pending == 0) {
            resultText = "Congrats! No carryover—you're all caught up.";
        } else {
            resultText = "Carryover load: " + pending + " pending task" + (pending == 1 ? "" : "s");
        }
        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TaskCarryLite Result", resultText);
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
        editTextPending.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}