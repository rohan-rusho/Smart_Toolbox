package com.toolboxpro.ultrasmart.fragments;

import android.Manifest;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.toolboxpro.ultrasmart.adapters.HistoryAdapter;
import com.toolboxpro.ultrasmart.databinding.FragmentQrCodeGeneratorBinding;
import com.toolboxpro.ultrasmart.utils.SharedPreferencesHelper;

import java.io.OutputStream;
import java.util.List;

public class QrCodeGeneratorFragment extends Fragment {

    private FragmentQrCodeGeneratorBinding binding;
    private SharedPreferencesHelper sharedPreferencesHelper;
    private Bitmap qrCodeBitmap;

    private final ActivityResultLauncher<String> requestPermissionLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            isGranted -> {
                if (isGranted) {
                    saveQrCodeToGallery();
                } else {
                    Toast.makeText(getContext(), "Permission denied. Cannot save QR code.", Toast.LENGTH_SHORT).show();
                }
            }
    );

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentQrCodeGeneratorBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        sharedPreferencesHelper = new SharedPreferencesHelper(requireContext());

        binding.generateButton.setOnClickListener(v -> generateQrCode());
        binding.saveButton.setOnClickListener(v -> checkPermissionAndSave());
    }

    private void generateQrCode() {
        String text = binding.inputText.getText().toString().trim();
        if (text.isEmpty()) {
            Toast.makeText(getContext(), "Please enter some text", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            qrCodeBitmap = barcodeEncoder.encodeBitmap(text, BarcodeFormat.QR_CODE, 400, 400);
            binding.qrCodeImage.setImageBitmap(qrCodeBitmap);
            List<String> history = sharedPreferencesHelper.getHistory();
            history.add(0, "QR Code: " + text);
            sharedPreferencesHelper.saveHistory(history);
        } catch (WriterException e) {
            e.printStackTrace();
        }
    }

    private void checkPermissionAndSave() {
        if (qrCodeBitmap == null) {
            Toast.makeText(getContext(), "Generate a QR code first", Toast.LENGTH_SHORT).show();
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            saveQrCodeToGallery();
        } else {
            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                saveQrCodeToGallery();
            } else {
                requestPermissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE);
            }
        }
    }

    private void saveQrCodeToGallery() {
        Uri imageCollection;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            imageCollection = MediaStore.Images.Media.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY);
        } else {
            imageCollection = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        }

        ContentValues contentValues = new ContentValues();
        contentValues.put(MediaStore.Images.Media.DISPLAY_NAME, "QRCode_" + System.currentTimeMillis() + ".jpg");
        contentValues.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");

        Uri imageUri = requireContext().getContentResolver().insert(imageCollection, contentValues);

        try {
            OutputStream outputStream = requireContext().getContentResolver().openOutputStream(imageUri);
            qrCodeBitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
            Toast.makeText(getContext(), "Saved to Gallery", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Failed to save image", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}