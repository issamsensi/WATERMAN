package com.sensi.waterman;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import com.sensi.waterman.utils.Constants;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HomeActivity extends AppCompatActivity {

    private static final int REQUEST_CAMERA_PERMISSION = 100;
    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private Uri currentImageUri;
    private String currentPhotoPath, role, usernamed;
    Intent intent;

    private DatabaseHelper db;
    private TextView nbr_counter_text, roole, username, scanned_counters, not_scanned;
    private FloatingActionButton _fab;
    private DrawerLayout _drawer;
    private Toolbar _toolbar;
    private RecyclerView recyclerView;
    private List<Counter> counterList;
    private CounterAdapter adapter;
    private LinearLayout allcount, users, counters, settings, admin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home);

        _fab = findViewById(R.id._fab);
        _drawer = findViewById(R.id._drawer);
        _toolbar = findViewById(R.id._toolbar);
        allcount = findViewById(R.id.allcount);
        nbr_counter_text = findViewById(R.id.textview6);
        users = findViewById(R.id.users);
        counters = findViewById(R.id.counters);
        settings = findViewById(R.id.settings);
        admin = findViewById(R.id.admin);
        username = findViewById(R.id.usernamedrawer);
        roole = findViewById(R.id.role);
        scanned_counters = findViewById(R.id.textview7);
        not_scanned = findViewById(R.id.textview9);

        setSupportActionBar(_toolbar);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, _drawer, _toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        _drawer.addDrawerListener(toggle);
        toggle.syncState();


        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_CAMERA_PERMISSION);
        }
        SharedPreferences sp = getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE);
        role = sp.getString(Constants.PREF_ROLE, Constants.ROLE_USER);
        usernamed = sp.getString(Constants.PREF_USERNAME, "issam");
        
        // Fix: Use .equals() instead of == for string comparison
        if (Constants.ROLE_USER.equals(role)) {
            admin.setVisibility(View.GONE);
            roole.setText("مستخدم");
        } else {
            roole.setText("ادمن");
            admin.setVisibility(View.VISIBLE);
        }
        username.setText(usernamed);
        users.setOnClickListener(view->{
            intent = new Intent(HomeActivity.this, UsersActivity.class);
            startActivity(intent);
        });
        counters.setOnClickListener(view->{
            intent = new Intent(HomeActivity.this, CountersActivity.class);
            startActivity(intent);
        });




        db = new DatabaseHelper(this);
        nbr_counter_text.setText(String.valueOf(db.nbr_counters()));
        scanned_counters.setText(String.valueOf(db.scanned_counters()));

        not_scanned.setText(String.valueOf(db.notScannedCounters()));



        recyclerView = findViewById(R.id.recyclerview1);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        counterList = db.getAllCounters();
        adapter = new CounterAdapter(this, counterList.subList(0, Math.min(counterList.size(), 3)));
        recyclerView.setAdapter(adapter);

        _fab.setOnClickListener(v -> dispatchTakePictureIntent());
        allcount.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, AllCountersActivity.class)));

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            private boolean doubleBackToExitPressedOnce = false;

            @Override
            public void handleOnBackPressed() {
                if (doubleBackToExitPressedOnce) {
                    finishAffinity();
                    return;
                }
                doubleBackToExitPressedOnce = true;
                Toast.makeText(HomeActivity.this, "اضغط مرة أخرى للخروج", Toast.LENGTH_SHORT).show();
                new android.os.Handler().postDelayed(() -> doubleBackToExitPressedOnce = false, 2000);
            }
        });
    }

    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            File photoFile = createImageFile();
            if (photoFile != null) {
                currentImageUri = FileProvider.getUriForFile(this, getPackageName() + ".provider", photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, currentImageUri);
                startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
            }
        }
    }

    private File createImageFile() {
        try {
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
            File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            File image = File.createTempFile("JPEG_" + timeStamp + "_", ".jpg", storageDir);
            currentPhotoPath = image.getAbsolutePath();
            return image;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            if (currentImageUri != null) {
                analyzeImage(currentImageUri);
            }
        }
    }

    private void analyzeImage(Uri imageUri) {
        try {
            InputImage image = InputImage.fromFilePath(this, imageUri);
            TextRecognizer recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);

            recognizer.process(image)
                    .addOnSuccessListener(visionText -> {
                        String fullText = visionText.getText();
                        Log.d("OCR_TEXT", fullText);

                        String meterNumber = extractMeterNumber(fullText);
                        String consumption = extractConsumption(fullText);
                        Log.d("EXTRACTED", "Meter: " + meterNumber + ", Consumption: " + consumption);

                        String date = new SimpleDateFormat(Constants.DATE_FORMAT, Locale.getDefault()).format(new Date());
                        Intent intent = new Intent(HomeActivity.this, ConfirmActivity.class);
                        intent.putExtra(Constants.EXTRA_METER_NUMBER, meterNumber);
                        intent.putExtra(Constants.EXTRA_CONSUMPTION, consumption);
                        intent.putExtra(Constants.EXTRA_SCAN_DATE, date);
                        intent.putExtra(Constants.EXTRA_IMAGE_URI, imageUri.toString());
                        startActivity(intent);
                    })
                    .addOnFailureListener(e -> Toast.makeText(this, "فشل التحليل", Toast.LENGTH_SHORT).show());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String extractMeterNumber(String text) {

        Pattern pattern = Pattern.compile("([M]{1,3}\\d{2})[^\\dA-Z]?(\\d{4})");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(1) + matcher.group(2); // M25 + 1383
        }
        return "غير معروف";
    }

    public static String extractConsumption(String text) {

        text = text.replaceAll("(?<=\\d)[Oo](?=\\d)", "0");
        text = text.replaceAll("(?<=\\b)[Oo](?=\\d)", "0");
        text = text.replaceAll("(?<=\\d)[Oo](?=\\b)", "0");
        text = text.replaceAll("[Oo](?=\\d)", "0");


        Pattern pattern = Pattern.compile("([A-Z]*)(\\d{7})\\s?m(³|3)?", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            String raw = matcher.group(2);
            return raw.substring(0, 5) + "." + raw.substring(5);
        }


        pattern = Pattern.compile("\\b(\\d{7})\\b");
        matcher = pattern.matcher(text);
        if (matcher.find()) {
            String raw = matcher.group(1);
            return raw.substring(0, 5) + "." + raw.substring(5);
        }

        return "0.00";
    }
}