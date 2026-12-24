package org.busya.flashlight;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;

/**
 * Invisible zero-UI activity launched by the pinned home-screen shortcut
 * to toggle the LED flashlight instantly without opening the full app.
 */
public class TorchToggleActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        boolean ok = TorchController.toggle(this);
        if (!ok) {
            Toast.makeText(this, "No flashlight / camera unavailable", Toast.LENGTH_SHORT).show();
        }
        finish();
        overridePendingTransition(0, 0);
    }
}
