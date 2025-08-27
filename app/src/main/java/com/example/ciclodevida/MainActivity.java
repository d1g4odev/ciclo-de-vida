package com.example.ciclodevida;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private TextView textViewInfo;
    private Button buttonNavigate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i(TAG, "onCreate chamado");
        
        setContentView(R.layout.activity_main);
        
        textViewInfo = findViewById(R.id.textViewInfo);
        buttonNavigate = findViewById(R.id.buttonNavigate);
        
        textViewInfo.setText("Esta é a MainActivity\n\nObserve o Logcat para ver os métodos de ciclo de vida sendo chamados!");
        
        buttonNavigate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i(TAG, "Botão clicado - navegando para SecondActivity");
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i(TAG, "onStart chamado");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i(TAG, "onResume chamado");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i(TAG, "onPause chamado");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i(TAG, "onStop chamado");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i(TAG, "onRestart chamado");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy chamado");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.i(TAG, "onSaveInstanceState chamado");
        outState.putString("info", "Estado salvo da MainActivity");
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        Log.i(TAG, "onRestoreInstanceState chamado");
        if (savedInstanceState != null) {
            String info = savedInstanceState.getString("info");
            Log.i(TAG, "Estado restaurado: " + info);
        }
    }
}
