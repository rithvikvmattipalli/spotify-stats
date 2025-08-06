package com.example.spotifywrappeda1;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
public class AccessGame extends AppCompatActivity {
    Button myWrappedBtn;
    ImageView chooseCharacter;
    ImageButton leftBtn;
    ImageButton rightBtn;
    int characterSelect = 1;
    int[] characters = {R.drawable.pedro, R.drawable.achyutan, R.drawable.arjun, R.drawable.noah,
            R.drawable.sam, R.drawable.albert, R.drawable.stickyvicky, R.drawable.gavin, R.drawable.kellen, R.drawable.rickastley, R.drawable.grimace,
            R.drawable.artist, R.drawable.jose};
    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.game);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        chooseCharacter = findViewById(R.id.IVcharacter);
        //CHOOSE CHARACTER
        leftBtn = findViewById(R.id.IBleft);
        leftBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                characterSelect--;
                if (characterSelect < 0) {
                    characterSelect = characters.length - 1;
                }
                chooseCharacter.setImageResource(characters[characterSelect]);
            }
        });
        rightBtn = findViewById(R.id.IBright);
        rightBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                characterSelect++;
                if (characterSelect == characters.length) {
                    characterSelect = 0;
                }
                chooseCharacter.setImageResource(characters[characterSelect]);
            }
        });

        //MENU REDIRECT
        myWrappedBtn = findViewById(R.id.myWrappedButton);
        myWrappedBtn.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent i = new Intent(AccessGame.this, myWrapped.class);
                        startActivity(i);
                    }
                }
        );
    }
    public void startGame(View view) {
        GameView gameView = new GameView(this, characters[characterSelect]);
        setContentView(gameView);
    }
}
