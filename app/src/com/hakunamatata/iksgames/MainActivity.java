package com.hakunamatata.iksgames;

import android.app.Activity;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.webkit.WebView;

public class MainActivity extends Activity {
    private MediaPlayer music;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(0xFF757575);
        setVolumeControlStream(AudioManager.STREAM_MUSIC);
        WebView web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setTextZoom(100);
        web.loadUrl("file:///android_asset/index.html");
        setContentView(web);
        try {
            AssetFileDescriptor f = getAssets().openFd("music.mp3");
            music = new MediaPlayer();
            music.setAudioStreamType(AudioManager.STREAM_MUSIC);
            music.setDataSource(f.getFileDescriptor(), f.getStartOffset(), f.getLength());
            f.close();
            music.setLooping(true);
            music.prepare();
        } catch (Exception e) {
            android.util.Log.e("WAT", "Music could not be loaded", e);
            music = null;
        }
    }

    // Music plays only while the app is on screen.
    @Override
    protected void onResume() {
        super.onResume();
        if (music != null) music.start();
    }

    @Override
    protected void onPause() {
        if (music != null && music.isPlaying()) music.pause();
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        if (music != null) {
            music.release();
            music = null;
        }
        super.onDestroy();
    }
}
