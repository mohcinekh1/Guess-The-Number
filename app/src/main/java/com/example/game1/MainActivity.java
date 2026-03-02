package com.example.game1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private Button btnOk;
    private EditText editTextNumber;
    private TextView textViewIndication;
    private ProgressBar progressBarTentative;
    private TextView textViewTentatives;
    private TextView textViewScore;
    private ListView listViewHistorique;
    private int counter;
    private int score;
    private int secret;
    private List<String> listHistorique = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private int maxTentatives = 6;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnOk = findViewById(R.id.buttonOK);
        editTextNumber = findViewById(R.id.editTextNumber);
        textViewIndication = findViewById(R.id.textViewIndication);
        progressBarTentative = findViewById(R.id.progressBarTentative);
        textViewTentatives = findViewById(R.id.textViewTentatives);
        listViewHistorique = findViewById(R.id.listViewHistorique);
        textViewScore = findViewById(R.id.textViewScore);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listHistorique);
        listViewHistorique.setAdapter(adapter);

        loadScore();
        initialisation();
        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = editTextNumber.getText().toString();
                if (input.isEmpty()) {
                    textViewIndication.setText(R.string.valeur_vide);
                    return;
                }
                ++counter;
                textViewTentatives.setText(String.valueOf(counter));
                progressBarTentative.setProgress(counter);

                int number = Integer.parseInt(input);

                String historyEntry = "Tentative " + counter + " : " + number;
                if (number > secret) {
                    textViewIndication.setText(R.string.valeur_sup_rieur);
                    historyEntry += " (Trop grand)";
                } else if (number < secret) {
                    textViewIndication.setText(R.string.valeur_inf_rieur);
                    historyEntry += " (Trop petit)";
                } else {
                    textViewIndication.setText(R.string.bravo);
                    historyEntry += " (Gagné !)";
                    score += (maxTentatives - counter + 1) * 10;
                    textViewScore.setText(String.valueOf(score));
                    saveScore();
                    btnOk.setEnabled(false);
                }

                listHistorique.add(0, historyEntry);
                adapter.notifyDataSetChanged();

                if (number == secret) {
                    editTextNumber.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            rejouer();
                            btnOk.setEnabled(true);
                        }
                    }, 2000);
                } else if (counter >= maxTentatives) {
                    textViewIndication.setText("Perdu ! Le secret était " + secret);
                    btnOk.setEnabled(false);
                    score = 0; // Reset score on loss (Game Over)
                    saveScore();
                    editTextNumber.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            rejouer();
                            btnOk.setEnabled(true);
                        }
                    }, 3000);
                }
            }

        });
    }

    private void rejouer() {
        Log.i("Mylog", "REJOUER.... Secret was: " + secret);
        initialisation();
    }

    private void initialisation() {
        secret = 1 + (int) (Math.random() * 100);
        counter = 0;
        textViewTentatives.setText(String.valueOf(counter));
        progressBarTentative.setProgress(counter);
        progressBarTentative.setMax(maxTentatives);
        textViewScore.setText(String.valueOf(score));
        textViewIndication.setText(R.string.str_indication);
        editTextNumber.setText("");
        listHistorique.clear();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    private void saveScore() {
        SharedPreferences pref = getSharedPreferences("game_prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = pref.edit();
        editor.putInt("score", score);
        editor.apply();
    }

    private void loadScore() {
        SharedPreferences pref = getSharedPreferences("game_prefs", MODE_PRIVATE);
        score = pref.getInt("score", 0);
    }
}