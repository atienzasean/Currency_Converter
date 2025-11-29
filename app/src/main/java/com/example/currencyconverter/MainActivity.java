package com.example.currencyconverter;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.util.Log;

public class MainActivity extends AppCompatActivity {

    EditText edtAmount;
    Spinner spnFrom, spnTo;
    Button btnConvert, btnReset;
    TextView txtResult;

    String[] currencies = {
            "Select one",
            "USD", "EUR", "JPY", "PHP",
            "AUD", "CAD", "KRW", "CNY",
            "AED", "GBP", "NZD", "SGD", "RUB"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtAmount = findViewById(R.id.edtAmount);
        spnFrom = findViewById(R.id.spnFrom);
        spnTo = findViewById(R.id.spnTo);
        btnConvert = findViewById(R.id.btn_convert_round);
        btnReset = findViewById(R.id.btnReset);
        txtResult = findViewById(R.id.txtResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, currencies);

        spnFrom.setAdapter(adapter);
        spnTo.setAdapter(adapter);

        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertCurrency();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edtAmount.setText("");
                txtResult.setText("0.00");
                spnFrom.setSelection(0);
                spnTo.setSelection(0);
            }
        });
    }

    // 🔵 MAIN CONVERSION LOGIC
    private void convertCurrency() {
        if (edtAmount.getText().toString().isEmpty()) {
            Toast.makeText(this, "Enter amount!", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(edtAmount.getText().toString());
        String from = spnFrom.getSelectedItem().toString();
        String to = spnTo.getSelectedItem().toString();

        if (from.equals("Select one") || to.equals("Select one")) {
            Toast.makeText(this, "Please select currencies", Toast.LENGTH_SHORT).show();
            return;
        }

        double rate = getRate(from, to);
        double result = amount * rate;

        txtResult.setText(String.format("%.2f", result));
    }

    // 🔵 ALL CONVERSION RATES (USD BASE)
    private double getRate(String from, String to) {

        // Base currency (USD)
        double usd = 1.0;
        double eur = 0.93;
        double jpy = 151.0;
        double php = 58.0;
        double aud = 1.51;
        double cad = 1.38;
        double krw = 1390.0;
        double cny = 7.24;
        double aed = 3.67;
        double gbp = 0.79;
        double nzd = 1.64;
        double sgd = 1.34;
        double rub = 92.0;

        double fromRate = getCurrencyValue(from, usd, eur, jpy, php, aud, cad, krw, cny, aed, gbp, nzd, sgd, rub);
        double toRate   = getCurrencyValue(to,   usd, eur, jpy, php, aud, cad, krw, cny, aed, gbp, nzd, sgd, rub);

        // Conversion formula
        return toRate / fromRate;
    }

    // 🔵 Helper method to get rate value
    private double getCurrencyValue(String currency,
                                    double usd, double eur, double jpy, double php,
                                    double aud, double cad, double krw, double cny,
                                    double aed, double gbp, double nzd, double sgd, double rub) {

        switch (currency) {
            case "USD": return usd;
            case "EUR": return eur;
            case "JPY": return jpy;
            case "PHP": return php;
            case "AUD": return aud;
            case "CAD": return cad;
            case "KRW": return krw;
            case "CNY": return cny;
            case "AED": return aed;
            case "GBP": return gbp;
            case "NZD": return nzd;
            case "SGD": return sgd;
            case "RUB": return rub;
            default: return 1.0;
        }
    }

    // --- MENU SECTION ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {

            case R.id.menu_convert:
                Log.d("MainActivity", "menu_convert selected");
                return true;

            case R.id.menu_rates:
                Log.d("MainActivity", "menu_rates selected");
                startActivity(new Intent(this, RatesActivity.class));
                return true;

            case R.id.menu_history:
                Log.d("MainActivity", "menu_history selected");
                startActivity(new Intent(this, HistoryActivity.class));
                return true;

            default:
                return super.onOptionsItemSelected(item);
        }
    }
}
