package com.example.ciclodevida;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    private static final String TAG = "SecondActivity";
    private TextView textViewInfo;
    private Button buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i(TAG, "onCreate chamado");
        
        setContentView(R.layout.activity_second);
        
        textViewInfo = findViewById(R.id.textViewInfo);
        buttonBack = findViewById(R.id.buttonBack);
        
        textViewInfo.setText("Esta é a SecondActivity\n\nContinue observando o Logcat para ver os métodos de ciclo de vida!");
        
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i(TAG, "Botão voltar clicado - finalizando SecondActivity");
                finish();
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
        outState.putString("info", "Estado salvo da SecondActivity");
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

    @Override
    public void onBackPressed() {
        Log.i(TAG, "onBackPressed chamado - botão voltar do sistema pressionado");
        super.onBackPressed();
    }
}
