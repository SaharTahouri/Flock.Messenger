package com.example.messanger;

import android.Manifest;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    // Shows the real system permission dialog and receives the result
    private final ActivityResultLauncher<String> permissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), granted -> {
                if (granted) {
                    onContactsGranted();
                } else {
                    onContactsDenied();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        boolean alreadyGranted = ContextCompat.checkSelfPermission(
                this, Manifest.permission.READ_CONTACTS) == PackageManager.PERMISSION_GRANTED;

        if (alreadyGranted) {
            onContactsGranted();
        } else {
            showContactsDialog();
        }
    }

    private void showContactsDialog() {
        playDing();

        new AlertDialog.Builder(this)
                .setTitle(R.string.contacts_dialog_title)
                .setMessage(R.string.contacts_dialog_message)
                .setCancelable(false)
                .setPositiveButton(R.string.allow, (dialog, which) ->
                        permissionLauncher.launch(Manifest.permission.READ_CONTACTS))
                .setNegativeButton(R.string.deny, (dialog, which) -> onContactsDenied())
                .show();
    }

    private void playDing() {
        MediaPlayer player = MediaPlayer.create(this, R.raw.ding);
        if (player != null) {
            player.setOnCompletionListener(MediaPlayer::release);
            player.start();
        }
    }

    // Called when the permission is available (now or from an earlier run)
    private void onContactsGranted() {
        // TODO (part 3): load contacts from the phone into the list
    }

    // Called when the user says no: the app just continues with no contacts imported
    private void onContactsDenied() {
        // Nothing to do; the list simply starts empty
    }
}