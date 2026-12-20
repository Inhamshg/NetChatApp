package com.netchat.app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.pdf.PdfDocument;
import android.os.Build;
import android.os.Environment;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class PdfCertificateGenerator {

    private Context context;
    private static final int DOCUMENT_WIDTH = 850;
    private static final int DOCUMENT_HEIGHT = 1100;

    public PdfCertificateGenerator(Context context) {
        this.context = context;
    }

    public String generateCertificatePdf(String fullName, String matricNumber, String faculty,
                                        String department, String programme, double cgpa,
                                        String classification, String certificateId, String dateGenerated,
                                        Bitmap qrCode) throws IOException {

        PdfDocument pdfDocument = new PdfDocument();

        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(DOCUMENT_WIDTH, DOCUMENT_HEIGHT, 1).create();
        PdfDocument.Page page = pdfDocument.startPage(pageInfo);

        Canvas canvas = page.getCanvas();

        // Draw certificate background
        drawCertificateBackground(canvas);

        // Draw header
        drawHeader(canvas);

        // Draw certificate content
        drawCertificateContent(canvas, fullName, matricNumber, faculty, department,
                programme, cgpa, classification, certificateId, dateGenerated);

        // Draw QR Code
        if (qrCode != null) {
            drawQRCode(canvas, qrCode);
        }

        // Draw signatures
        drawSignatures(canvas);

        pdfDocument.finishPage(page);

        String pdfPath = savePdfToDownloads(pdfDocument, certificateId);

        pdfDocument.close();

        return pdfPath;
    }

    private void drawCertificateBackground(Canvas canvas) {
        // Draw decorative border
        Paint borderPaint = new Paint();
        borderPaint.setColor(Color.parseColor("#1976D2"));
        borderPaint.setStrokeWidth(3);
        borderPaint.setStyle(Paint.Style.STROKE);

        canvas.drawRect(20, 20, DOCUMENT_WIDTH - 20, DOCUMENT_HEIGHT - 20, borderPaint);

        // Inner border
        Paint innerBorderPaint = new Paint();
        innerBorderPaint.setColor(Color.parseColor("#E3F2FD"));
        innerBorderPaint.setStrokeWidth(1);
        innerBorderPaint.setStyle(Paint.Style.STROKE);

        canvas.drawRect(30, 30, DOCUMENT_WIDTH - 30, DOCUMENT_HEIGHT - 30, innerBorderPaint);

        // Background fill
        Paint bgPaint = new Paint();
        bgPaint.setColor(Color.WHITE);
        canvas.drawRect(0, 0, DOCUMENT_WIDTH, DOCUMENT_HEIGHT, bgPaint);
    }

    private void drawHeader(Canvas canvas) {
        Paint titlePaint = new Paint();
        titlePaint.setColor(Color.parseColor("#1976D2"));
        titlePaint.setTextSize(48);
        titlePaint.setFakeBoldText(true);
        titlePaint.setTextAlign(Paint.Align.CENTER);

        canvas.drawText("CERTIFICATE OF EXCELLENCE", DOCUMENT_WIDTH / 2, 100, titlePaint);

        Paint universityPaint = new Paint();
        universityPaint.setColor(Color.parseColor("#424242"));
        universityPaint.setTextSize(24);
        universityPaint.setTextAlign(Paint.Align.CENTER);

        canvas.drawText("Federal University of Technology", DOCUMENT_WIDTH / 2, 150, universityPaint);

        Paint linePaint = new Paint();
        linePaint.setColor(Color.parseColor("#1976D2"));
        linePaint.setStrokeWidth(2);

        canvas.drawLine(150, 170, DOCUMENT_WIDTH - 150, 170, linePaint);

        Paint introText = new Paint();
        introText.setColor(Color.parseColor("#424242"));
        introText.setTextSize(14);
        introText.setTextAlign(Paint.Align.CENTER);

        canvas.drawText("This is to certify that the bearer of this certificate has successfully completed", DOCUMENT_WIDTH / 2, 220, introText);
        canvas.drawText("their academic programme with the following credentials:", DOCUMENT_WIDTH / 2, 245, introText);
    }

    private void drawCertificateContent(Canvas canvas, String fullName, String matricNumber,
                                       String faculty, String department, String programme,
                                       double cgpa, String classification, String certificateId,
                                       String dateGenerated) {

        int startY = 300;
        int lineHeight = 40;
        int currentY = startY;

        Paint labelPaint = new Paint();
        labelPaint.setColor(Color.parseColor("#757575"));
        labelPaint.setTextSize(12);
        labelPaint.setFakeBoldText(true);

        Paint valuePaint = new Paint();
        valuePaint.setColor(Color.parseColor("#212121"));
        valuePaint.setTextSize(16);
        valuePaint.setFakeBoldText(true);

        // Full Name
        canvas.drawText("FULL NAME", 80, currentY, labelPaint);
        canvas.drawText(fullName, 80, currentY + 25, valuePaint);
        currentY += lineHeight;

        // Matric Number
        canvas.drawText("MATRIC NUMBER", 80, currentY, labelPaint);
        canvas.drawText(matricNumber, 80, currentY + 25, valuePaint);
        currentY += lineHeight;

        // Faculty
        canvas.drawText("FACULTY", 80, currentY, labelPaint);
        canvas.drawText(faculty, 80, currentY + 25, valuePaint);
        currentY += lineHeight;

        // Department
        canvas.drawText("DEPARTMENT", 80, currentY, labelPaint);
        canvas.drawText(department, 80, currentY + 25, valuePaint);
        currentY += lineHeight;

        // Programme
        canvas.drawText("PROGRAMME", 80, currentY, labelPaint);
        canvas.drawText(programme, 80, currentY + 25, valuePaint);
        currentY += lineHeight;

        // Separator line
        Paint linePaint = new Paint();
        linePaint.setColor(Color.parseColor("#E0E0E0"));
        linePaint.setStrokeWidth(1);
        currentY += 15;
        canvas.drawLine(80, currentY, DOCUMENT_WIDTH - 80, currentY, linePaint);
        currentY += 30;

        // CGPA and Classification
        Paint resultPaint = new Paint();
        resultPaint.setColor(Color.parseColor("#1976D2"));
        resultPaint.setTextSize(28);
        resultPaint.setFakeBoldText(true);

        canvas.drawText("CGPA: " + String.format("%.2f", cgpa), 80, currentY, resultPaint);
        canvas.drawText("Classification: " + classification, 80, currentY + 45, resultPaint);
        currentY += 100;

        // Certificate ID and Date
        Paint footerPaint = new Paint();
        footerPaint.setColor(Color.parseColor("#757575"));
        footerPaint.setTextSize(11);

        canvas.drawText("Certificate ID: " + certificateId, 80, currentY, footerPaint);
        canvas.drawText("Date Generated: " + dateGenerated, 80, currentY + 20, footerPaint);
    }

    private void drawQRCode(Canvas canvas, Bitmap qrCode) {
        int qrSize = 120;
        int qrX = DOCUMENT_WIDTH - qrSize - 50;
        int qrY = 680;

        // Scale QR code
        Bitmap scaledQr = Bitmap.createScaledBitmap(qrCode, qrSize, qrSize, false);
        canvas.drawBitmap(scaledQr, qrX, qrY, null);

        Paint qrLabelPaint = new Paint();
        qrLabelPaint.setColor(Color.parseColor("#757575"));
        qrLabelPaint.setTextSize(10);
        qrLabelPaint.setTextAlign(Paint.Align.CENTER);

        canvas.drawText("Scan to Verify", qrX + qrSize / 2, qrY + qrSize + 20, qrLabelPaint);
    }

    private void drawSignatures(Canvas canvas) {
        int signatureY = 850;
        int leftSignatureX = 150;
        int rightSignatureX = DOCUMENT_WIDTH - 250;

        Paint labelPaint = new Paint();
        labelPaint.setColor(Color.parseColor("#212121"));
        labelPaint.setTextSize(12);
        labelPaint.setFakeBoldText(true);
        labelPaint.setTextAlign(Paint.Align.CENTER);

        Paint linePaint = new Paint();
        linePaint.setColor(Color.BLACK);
        linePaint.setStrokeWidth(1);

        // Left signature (Registrar)
        canvas.drawLine(leftSignatureX - 60, signatureY + 80, leftSignatureX + 60, signatureY + 80, linePaint);
        canvas.drawText("Registrar", leftSignatureX, signatureY + 100, labelPaint);

        // Right signature (Vice Chancellor)
        canvas.drawLine(rightSignatureX - 60, signatureY + 80, rightSignatureX + 60, signatureY + 80, linePaint);
        canvas.drawText("Vice Chancellor", rightSignatureX, signatureY + 100, labelPaint);

        // Footer
        Paint footerPaint = new Paint();
        footerPaint.setColor(Color.parseColor("#757575"));
        footerPaint.setTextSize(10);
        footerPaint.setTextAlign(Paint.Align.CENTER);

        String footer = "This certificate is issued as proof of successful completion of the academic program.";
        canvas.drawText(footer, DOCUMENT_WIDTH / 2, DOCUMENT_HEIGHT - 40, footerPaint);
    }

    private String savePdfToDownloads(PdfDocument pdfDocument, String certificateId) throws IOException {
        File downloadsDir;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            downloadsDir = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "CGPA_Certificates");
        } else {
            downloadsDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "CGPA_Certificates");
        }

        if (!downloadsDir.exists()) {
            downloadsDir.mkdirs();
        }

        String fileName = "Certificate_" + certificateId + "_" + System.currentTimeMillis() + ".pdf";
        File pdfFile = new File(downloadsDir, fileName);

        FileOutputStream outputStream = new FileOutputStream(pdfFile);
        pdfDocument.writeTo(outputStream);
        outputStream.close();

        return pdfFile.getAbsolutePath();
    }
}