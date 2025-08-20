package com.jouwfavohitjes;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String CLIENT_ID = "fae229dbecc649f399a60f097cc92701";
    private static final String REDIRECT_URI = "com.jouwfavohitjes://callback";
    private String accessToken = null;

    private TextView statusText;
    private Button loginButton;
    private Button playButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        statusText = findViewById(R.id.statusText);
        loginButton = findViewById(R.id.loginButton);
        playButton = findViewById(R.id.playButton);

        loginButton.setOnClickListener(v -> openSpotifyLogin());

        playButton.setOnClickListener(v -> {
            if (accessToken != null) {
                Toast.makeText(this, "🎵 Track zou nu moeten spelen", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "❌ Niet ingelogd!", Toast.LENGTH_SHORT).show();
            }
        });

        // probeer token te lezen bij eerste opstart
        handleRedirect(getIntent());
    }

    private void openSpotifyLogin() {
        Uri uri = Uri.parse("https://accounts.spotify.com/authorize")
                .buildUpon()
                .appendQueryParameter("client_id", CLIENT_ID)
                .appendQueryParameter("response_type", "token")
                .appendQueryParameter("redirect_uri", REDIRECT_URI)
                .appendQueryParameter("scope", "user-read-playback-state user-modify-playback-state streaming")
                .build();

        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        handleRedirect(getIntent());
    }

    private void handleRedirect(Intent intent) {
        Uri uri = intent.getData();
        if (uri != null && uri.toString().startsWith(REDIRECT_URI)) {
            String fragment = uri.getFragment(); // e.g. access_token=...
            if (fragment != null && fragment.contains("access_token=")) {
                for (String part : fragment.split("&")) {
                    if (part.startsWith("access_token=")) {
                        accessToken = part.substring("access_token=".length());
                        Log.d("SpotifyAuth", "✅ Access Token: " + accessToken);
                        Toast.makeText(this, "✅ Ingelogd met Spotify", Toast.LENGTH_SHORT).show();
                        statusText.setText("✅ Verbonden met Spotify");
                        break;
                    }
                }
            }
        }
    }
}
