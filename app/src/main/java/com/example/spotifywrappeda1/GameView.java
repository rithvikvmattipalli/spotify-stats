package com.example.spotifywrappeda1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;

import java.util.ArrayList;
import java.util.Random;

public class GameView extends View {

    Bitmap background, ground, artist;
    Rect rectBackground, rectGround, rectArtist;
    Context context;
    Handler handler;
    final long UPDATE_MILLIS = 30;
    Runnable runnable;
    Paint textPaint = new Paint();
    Paint healthPaint = new Paint();
    float TEXT_SIZE = 120;
    int points = 0;
    int life = 3;
    static int dWidth, dHeight;
    Random random;
    float artistX, artistY;
    float oldX;
    float oldArtistX;
    ArrayList<Spike> spikes;
    ArrayList<Explosion> explosions;
    public GameView(Context context, int character) {
        super(context);
        this.context = context;
        background = BitmapFactory.decodeResource(getResources(), R.drawable.background);
        ground = BitmapFactory.decodeResource(getResources(), R.drawable.ground_new);
        artist = BitmapFactory.decodeResource(getResources(), character);
        Display display = ((Activity) getContext()).getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        dWidth = size.x;
        dHeight = size.y;
        rectBackground = new Rect(0,0, dWidth, dHeight);
        rectGround = new Rect(0,dHeight - ground.getHeight(), dWidth, dHeight);
        handler = new Handler();
        runnable = new Runnable() {
            @Override
            public void run() {
                invalidate();
            }
        };
        textPaint.setColor(Color.rgb(255,165,0));
        textPaint.setTextSize(TEXT_SIZE);
        textPaint.setTextAlign(Paint.Align.LEFT);
        //textPaint.setTypeface(ResourcesCompat.getFont(context, R.font.___));
        healthPaint.setColor(Color.GREEN);
        random = new Random();
        artistX = dWidth / 2 - artist.getWidth() / 2;
        artistY = dHeight - ground.getHeight() - artist.getHeight();
        spikes = new ArrayList<>();
        explosions = new ArrayList<>();
        for (int i=0; i<3; ++i) {
            Spike spike = new Spike(context);
            spikes.add(spike);
        }
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(background, null, rectBackground, null);
        canvas.drawBitmap(ground, null, rectGround, null);
        canvas.drawBitmap(artist, artistX, artistY, null);
        //spike animation
        for(int i=0; i< spikes.size(); i++) {
            canvas.drawBitmap(spikes.get(i).getSpike(spikes.get(i).spikeFrame), spikes.get(i).spikeX, spikes.get(i).spikeY, null);
            spikes.get(i).spikeFrame++;
            if (spikes.get(i).spikeFrame > 2) {
                spikes.get(i).spikeFrame = 0;
            }
            spikes.get(i).spikeY += spikes.get(i).spikeVelocity;
            if (spikes.get(i).spikeY + spikes.get(i).getSpikeHeight() >= dHeight - ground.getHeight()) {
                points += 10;
                Explosion explosion = new Explosion(context);
                explosion.explosionX = spikes.get(i).spikeX;
                explosion.explosionY = spikes.get(i).spikeY;
                explosions.add(explosion);
                spikes.get(i).resetPosition();
            }
        }
        //Losing life || end game
        for (int i=0; i < spikes.size(); ++i) {
            if (spikes.get(i).spikeX + spikes.get(i).getSpikeWidth() >= artistX
            && spikes.get(i).spikeX <= artistX + artist.getWidth()
            && spikes.get(i).spikeY + spikes.get(i).getSpikeWidth() >= artistY
            && spikes.get(i).spikeY + spikes.get(i).getSpikeWidth() <= artistY + artist.getHeight()) {
                life--;
                spikes.get(i).resetPosition();
                if (life==0) {
                    Intent intent = new Intent(context, GameOver.class);
                    intent.putExtra("points", points);
                    context.startActivity(intent);
                    ((Activity) context).finish();
                }
            }
        }
        //Explosion animation
        for (int i=0; i<explosions.size(); ++i) {
            canvas.drawBitmap(explosions.get(i).getExplosion(explosions.get(i).explosionFrame),
                    explosions.get(i).explosionX, explosions.get(i).explosionY, null);
            explosions.get(i).explosionFrame++;
            if (explosions.get(i).explosionFrame > 3) {
                explosions.remove(i);
            }
        }
        //Life status
        if (life == 2) {
            healthPaint.setColor(Color.YELLOW);
        } else if(life == 1) {
            healthPaint.setColor(Color.RED);
        }
        canvas.drawRect(dWidth - 200, 30, dWidth-200 + 60 * life, 80, healthPaint);
        canvas.drawText("" + points, 20, TEXT_SIZE, textPaint);
        handler.postDelayed(runnable, UPDATE_MILLIS);
    }

    //Player Movement
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float touchX = event.getX();
        float touchY = event.getY();
        if (touchY >= artistY) {
            int action = event.getAction();
            if (action == MotionEvent.ACTION_DOWN) {
                oldX = event.getX();
                oldArtistX = artistX;
            }
            if (action == MotionEvent.ACTION_MOVE) {
                float shift = oldX - touchX;
                float newArtistX = oldArtistX - shift;
                if (newArtistX <= 0) {
                    artistX = 0;
                } else if (newArtistX >= dWidth - artist.getWidth()) {
                    artistX = dWidth - artist.getWidth();
                } else {
                    artistX = newArtistX;
                }
            }
        }
        return true;
    }
}
