package com.benildolopes.appjogomemoria;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private static final String dadosApp = "ArquivosDados";

    private Button jogar;
    private ImageView imagemSon;
    private TextView pontos;
    private String exibirsom = "sim";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        jogar = findViewById(R.id.btnJogar);
        imagemSon = findViewById(R.id.imgAudioMain);
        pontos = findViewById(R.id.txtQtdPontos);
        jogar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (exibirsom.equals("sim")){

                    final MediaPlayer mediaPlayer = MediaPlayer.create(getApplication(),R.raw.level_completed);
                    mediaPlayer.start();
                }else {

                }
                Intent abreTela = new Intent(getApplication(), jogo2x2MainActivity.class);
                startActivity(abreTela);

            }
        });

        imagemSon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                SharedPreferences arquivos = getSharedPreferences(dadosApp, 0);
                if (arquivos.contains("som")){
                    String resultado = arquivos.getString("som", "não");

                    if (resultado.equals("sim")){
                        SharedPreferences.Editor editor = arquivos.edit();
                        editor.putString("som", "não");

                        //Salvo a nava quantidade de pontos
                        editor.commit();
                        exibirsom = "não";
                        Toast.makeText(MainActivity.this, "Som desligado", Toast.LENGTH_LONG).show();

                    }else {
                        SharedPreferences.Editor editor = arquivos.edit();
                        editor.putString("som", "sim");

                        //Salvo a nava quantidade de pontos
                        editor.commit();
                        exibirsom = "sim";
                        Toast.makeText(MainActivity.this, "Som ligado", Toast.LENGTH_LONG).show();



                    }


                    }else {
                    SharedPreferences.Editor editor = arquivos.edit();
                    editor.putString("som", "sim");

                    //Salvo a nava quantidade de pontos
                    editor.commit();
                    exibirsom = "sim";
                    Toast.makeText(MainActivity.this, "Som ligado", Toast.LENGTH_LONG).show();

                }

                }

        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Toast.makeText(this, "Jogo da Memória drogaria Saúde mais", Toast.LENGTH_LONG).show();

        SharedPreferences arquivos = getSharedPreferences(dadosApp, 0);

        //if - se
        if(arquivos.contains("pontos")){

            //Recupero a quantidade de pontos que tem na memória do celular
            int pontosRecuperados = arquivos.getInt("pontos", 0);

            pontos.setText("Pontos: " + pontosRecuperados);


        }else {
            SharedPreferences.Editor editor = arquivos.edit();
            editor.putInt("pontos", 0);

            //Salvo a nava quantidade de pontos
            editor.commit();
        }
        if(arquivos.contains("som")){

            //Recupero a quantidade de pontos que tem na memória do celular
            String resultado = arquivos.getString("som", "não");

            exibirsom = resultado;


        }else {
            SharedPreferences.Editor editor = arquivos.edit();
            editor.putString("som", "sim");

            //Salvo a nava quantidade de pontos
            editor.commit();
            exibirsom = "sim";
        }
    }

}