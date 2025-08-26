package com.example.hilos_2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
TextView tvTextoEjemplo;
Button btnHilo;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
            tvTextoEjemplo=findViewById(R.id.tv_texto_ejemplo);
         btnHilo=findViewById(R.id.btnHilo);
         btnHilo.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 Thread thread =new Thread(new Runnable() {
                     @Override
                     public void run() {
                         for (int i = 10; i >0 ; i--) {
                             int dec=i;
                             runOnUiThread(new Runnable() {
                                 @Override
                                 public void run() {
                                     tvTextoEjemplo.setText("Contador: "+dec);
                                 }
                             });
                             try {
                                 Thread.sleep(1000);
                             } catch (InterruptedException e) {
                                 throw new RuntimeException(e);
                             }
                         }
                         runOnUiThread(new Runnable() {
                             @Override
                             public void run() {
                                 tvTextoEjemplo.setText("proceso de hilo finalizado");
                             }
                         });

                     }
                 });
                 thread.start();

             }
         });

    }
}