package com.rishijaishankarjayapriya.neonwarsar;

import android.net.Uri;
import android.os.Bundle;

/**
 * Trusted Web Activity launcher for Neon Wars AR.
 * Opens https://rishijaishankarjayapriya.github.io/neon-wars-ar/ fullscreen
 * in Chrome once Digital Asset Links verification passes
 * (/.well-known/assetlinks.json on the github.io root site).
 */
public class LauncherActivity extends com.google.androidbrowserhelper.trusted.LauncherActivity {
    @Override
    protected Uri getLaunchingUrl() {
        Uri uri = super.getLaunchingUrl();
        if (uri == null) {
            return Uri.parse("https://rishijaishankarjayapriya.github.io/neon-wars-ar/");
        }
        return uri;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
}
