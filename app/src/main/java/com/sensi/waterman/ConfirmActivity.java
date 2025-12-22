package com.sensi.waterman;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import com.sensi.waterman.utils.Constants;

import org.w3c.dom.Document;

import java.io.File;
import java.io.FileOutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;



public class ConfirmActivity extends AppCompatActivity {
    private TextView counter, consumation, nowdate, pastdate, pastconsumation, counter_owner, money;
    private ImageView capturedImage;
    private DatabaseHelper db;
    private TextView confirm, annuler, download;
    private int id = 0;
    private double cons = 0;
    private Date date;
    private Date pdate;
    private String owner, meterStr;
    private double pastcons = 0;
    private double coin = 0;
    private int user_id;
    private ImageView back;
    private Intent backhome = new Intent();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.confirm);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        getWindow().setStatusBarColor(this.getResources().getColor(R.color.colorPrimary));

        db = new DatabaseHelper(this);

        counter = findViewById(R.id.textview13);
        consumation = findViewById(R.id.textview15);
        nowdate = findViewById(R.id.textview17);
        capturedImage = findViewById(R.id.imageview1);
        pastconsumation = findViewById(R.id.textview16);
        counter_owner = findViewById(R.id.textview14);
        pastdate = findViewById(R.id.textview18);
        money = findViewById(R.id.textview19);
        confirm = findViewById(R.id.button);
        annuler = findViewById(R.id.textview20);

        // back to home page <-------
        back = findViewById(R.id.back);
        back.setOnClickListener(view->{
            home();
        });
        annuler.setOnClickListener(view->{
            home();
        });

        // les donnees
        String imageUriString = getIntent().getStringExtra(Constants.EXTRA_IMAGE_URI);
        String consStr = getIntent().getStringExtra(Constants.EXTRA_CONSUMPTION);
        meterStr = getIntent().getStringExtra(Constants.EXTRA_METER_NUMBER);
        String scanDateStr = getIntent().getStringExtra(Constants.EXTRA_SCAN_DATE);

        // get user id
        SharedPreferences sp = getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE);
        user_id = sp.getInt(Constants.PREF_USER_ID, -1);

        // check for missing data
        if (TextUtils.isEmpty(consStr) || TextUtils.isEmpty(meterStr) || TextUtils.isEmpty(scanDateStr)) {
            Toast.makeText(this, "بيانات مفقودة. المرجو إعادة المحاولة.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }
        if (user_id == -1) {
            Toast.makeText(this, "بيانات مفقودة. رقم العامل هو المفقود", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        try {
            cons = Double.parseDouble(consStr);
            id = db.getIdCounter(meterStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "خطأ في تحويل البيانات الرقمية.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat(Constants.DATE_FORMAT, Locale.getDefault());

        try {
            date = dateFormat.parse(scanDateStr);
        } catch (ParseException e) {
            Toast.makeText(this, "تاريخ غير صالح.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        try {
            if(db.getDate(id) == null){
                pdate = date;
            }else{
                pdate = dateFormat.parse(db.getDate(id));
            }
        } catch (ParseException e) {
            Toast.makeText(this, "تاريخ آخر مسح غير صالح.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        owner = db.getOwner(id);

        try {
            if(db.getConsumation(id) == 0.00){
                pastcons = cons;
            }else{
                pastcons = db.getConsumation(id);
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "خطأ في استهلاك سابق.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        if(cons == pastcons){
            coin = cons * Constants.PRICE_PER_CUBIC_METER;
        }else {
            coin = (cons - pastcons) * Constants.PRICE_PER_CUBIC_METER;
        }
        // views
        counter.setText("رقم العداد: " + meterStr);
        consumation.setText("الاستهلاك: " + cons);
        nowdate.setText("تاريخ المسح: " + dateFormat.format(date));
        counter_owner.setText("صاحب العداد: " + owner);
        pastdate.setText("تاريخ آخر مسح: " + dateFormat.format(pdate));
        pastconsumation.setText("المستهلك منذ آخر مسح: " + pastcons);
        money.setText("الواجب أداؤه: " + coin + " Dh");

        if (imageUriString != null) {
            Uri imageUri = Uri.parse(imageUriString);
            capturedImage.setImageURI(imageUri);
        }

        // lfr9 bin tawarikh
        long mll = Math.abs(date.getTime() - pdate.getTime());
        long dyy = mll / (1000 * 60 * 60 * 24);

        // confirm
        confirm.setOnClickListener(view -> {
            if(db.isCounterIdExist(id)){
                if (db.isCounterIdExistsR(id)) {
                    if (dyy > 30) {
                        db.updateReadingByCounterId(id, cons, dateFormat.format(date), coin);
                        Toast.makeText(this, "تم التحديث بنجاح", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "عذرًا، لقد تم مسح هذا العداد منذ أقل من أسبوعين.", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    db.insertReading(id, user_id, cons, dateFormat.format(date), coin);
                    Toast.makeText(this, "تمت الإضافة بنجاح", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }else{
                Toast.makeText(this, "يرجى اعادة المحاولة لان هذاالعداد غير موجود", Toast.LENGTH_SHORT).show();
            }

        });

        download = findViewById(R.id.textview23);
        download.setOnClickListener(view -> {
            generateAndOpenPDF();
        });
    }

    private void home(){
        backhome = new Intent(ConfirmActivity.this, HomeActivity.class);
        startActivity(backhome);
    }
    private void openPDF(File file) {
        Uri uri = FileProvider.getUriForFile(this, getPackageName() + ".provider", file);

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setDataAndType(uri, "application/pdf");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);

        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "لا يوجد تطبيق لعرض ملفات PDF", Toast.LENGTH_SHORT).show();
        }
    }
    public void generateAndOpenPDF() {

        com.itextpdf.text.Document document = new com.itextpdf.text.Document();

        String fileName = "facture_eau_" + System.currentTimeMillis() + ".pdf";
        File pdfFile = new File(getExternalFilesDir(null), fileName);

        try {
            com.itextpdf.text.pdf.PdfWriter.getInstance(document, new FileOutputStream(pdfFile));
            document.open();


            com.itextpdf.text.Font titleFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 18, com.itextpdf.text.Font.BOLD);
            com.itextpdf.text.Font headerFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 14, com.itextpdf.text.Font.BOLD);
            com.itextpdf.text.Font normalFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 12);
            com.itextpdf.text.Font amountFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 14, com.itextpdf.text.Font.BOLD, com.itextpdf.text.BaseColor.RED);


            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.FRANCE);
            String currentDateTime = dateFormat.format(new Date());


            document.add(new com.itextpdf.text.Paragraph("ONEP - Office National de l'Eau Potable", titleFont));
            document.add(new com.itextpdf.text.Paragraph("Facture de consommation d'eau", headerFont));
            document.add(new com.itextpdf.text.Paragraph("Date d'émission: " + currentDateTime, normalFont));
            document.add(new com.itextpdf.text.Paragraph(" ")); // Ligne vide


            document.add(new com.itextpdf.text.Paragraph("INFORMATIONS CLIENT", headerFont));
            document.add(new com.itextpdf.text.Paragraph("Nom du client: " + owner, normalFont));
            document.add(new com.itextpdf.text.Paragraph("Numéro de compteur: " + id, normalFont));
            document.add(new com.itextpdf.text.Paragraph(" "));


            document.add(new com.itextpdf.text.Paragraph("DÉTAILS DE CONSOMMATION", headerFont));
            document.add(new com.itextpdf.text.Paragraph("Consommation actuelle: " + cons + " m³", normalFont));
            document.add(new com.itextpdf.text.Paragraph("Consommation précédente: " + pastcons + " m³", normalFont));
            document.add(new com.itextpdf.text.Paragraph("Date de lecture actuelle: " + new SimpleDateFormat("dd-MM-yyyy", Locale.FRANCE).format(date), normalFont));
            document.add(new com.itextpdf.text.Paragraph("Date de lecture précédente: " + new SimpleDateFormat("dd-MM-yyyy", Locale.FRANCE).format(pdate), normalFont));
            document.add(new com.itextpdf.text.Paragraph(" "));


            document.add(new com.itextpdf.text.Paragraph("MONTANT À PAYER", headerFont));
            document.add(new com.itextpdf.text.Paragraph(String.format(Locale.FRANCE, "%.2f DH", coin), amountFont));
            document.add(new com.itextpdf.text.Paragraph(" "));

            document.add(new com.itextpdf.text.Paragraph("Merci pour votre confiance", normalFont));
            document.add(new com.itextpdf.text.Paragraph("Pour toute réclamation, veuillez contacter le service client au 0802007777", normalFont));

            document.close();

            Toast.makeText(this, "Facture générée avec succès", Toast.LENGTH_LONG).show();


            openPDF(pdfFile);

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Erreur lors de la génération de la facture", Toast.LENGTH_SHORT).show();
        }
    }

}


