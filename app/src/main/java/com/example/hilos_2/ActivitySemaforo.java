package com.example.hilos_2;

import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivitySemaforo extends AppCompatActivity {
ImageView imgSemaforo;
Button btnEncender;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_semaforo);
        imgSemaforo=findViewById(R.id.imSemaforo);
        btnEncender=findViewById(R.id.btnEncender);


        btnEncender.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Thread thread=new Thread(new Runnable() {
                    @Override
                    public void run() {

                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    imgSemaforo.setImageResource(R.drawable.semaforo_encendido_r);
                                }
                            });
                            try {
                                Thread.sleep(5000);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    imgSemaforo.setImageResource(R.drawable.semaforo_a);
                                }
                            });
                        try {
                            Thread.sleep(3000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                imgSemaforo.setImageResource(R.drawable.semaforo_v);
                            }
                        });
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }


                    }
                });
                thread.start();

            }

        });


    }
}