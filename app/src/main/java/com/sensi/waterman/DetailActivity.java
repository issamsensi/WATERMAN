package com.sensi.waterman;


import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    private TextView num, nom, adresse, cons, date, money, fatora, back;

    private Intent bac = new Intent();
    DatabaseHelper db;
    String number;
    int id;
    String owner;
    String address;
    double consumption;
    String dateTime;
    double amountDue;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.detail);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        getWindow().setStatusBarColor(this.getResources().getColor(R.color.colorPrimary));

        num = findViewById(R.id.textview13);
        nom = findViewById(R.id.textview14);
        adresse = findViewById(R.id.textview16);
        cons = findViewById(R.id.textview15);
        date = findViewById(R.id.textview17);
        money = findViewById(R.id.textview19);
        fatora = findViewById(R.id.textview23);
        db = new DatabaseHelper(this);



        // the data
        number = getIntent().getStringExtra("number");
        id = db.getIdCounter(number);
        owner = getIntent().getStringExtra("owner");
        address =db.adresse(id);
        consumption = db.getConsumation(id);
        dateTime = db.getDate(id);
        amountDue = db.amountDue(id);

        // 3mr
        //SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());

        num.setText("رقم العداد: " + number);
        cons.setText("الاستهلاك: " + consumption);
        date.setText("تاريخ المسح: " + dateTime);
        adresse.setText("العنوان : " + address);
        nom.setText("صاحب العداد: " + owner);
        money.setText("الواجب أداؤه: " + amountDue + " Dh");


        fatora.setOnClickListener(view->{
           generateAndOpenPDF();
        });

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

            // Current datetime
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.FRANCE);
            String currentDateTime = dateFormat.format(new Date());

            // Add header
            document.add(new com.itextpdf.text.Paragraph("ONEP - Office National de l'Eau Potable", titleFont));
            document.add(new com.itextpdf.text.Paragraph("Facture de consommation d'eau", headerFont));
            document.add(new com.itextpdf.text.Paragraph("Date d'émission: " + currentDateTime, normalFont));
            document.add(new com.itextpdf.text.Paragraph(" ")); // Empty line

            // Customer info
            document.add(new com.itextpdf.text.Paragraph("INFORMATIONS CLIENT", headerFont));
            document.add(new com.itextpdf.text.Paragraph("Nom du client: " + owner, normalFont));
            document.add(new com.itextpdf.text.Paragraph("Numéro de compteur: " + number, normalFont));
            document.add(new com.itextpdf.text.Paragraph("Adresse: " + address, normalFont));
            document.add(new com.itextpdf.text.Paragraph(" "));

            // Consumption details
            document.add(new com.itextpdf.text.Paragraph("DÉTAILS DE CONSOMMATION", headerFont));
            document.add(new com.itextpdf.text.Paragraph("Consommation actuelle: " + consumption + " m³", normalFont));
            document.add(new com.itextpdf.text.Paragraph("Date de lecture actuelle: " + dateTime, normalFont));
            document.add(new com.itextpdf.text.Paragraph(" "));

            // Amount to pay
            document.add(new com.itextpdf.text.Paragraph("MONTANT À PAYER", headerFont));
            document.add(new com.itextpdf.text.Paragraph(String.format(Locale.FRANCE, "%.2f DH", amountDue), amountFont));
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
