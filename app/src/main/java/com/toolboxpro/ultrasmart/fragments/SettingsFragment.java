package com.toolboxpro.ultrasmart.fragments;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.toolboxpro.ultrasmart.databinding.FragmentSettingsBinding;
import com.toolboxpro.ultrasmart.utils.SharedPreferencesHelper;

public class SettingsFragment extends Fragment {

    private FragmentSettingsBinding binding;
    private SharedPreferencesHelper sharedPreferencesHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        sharedPreferencesHelper = new SharedPreferencesHelper(requireContext());

        try {
            PackageInfo pInfo = requireContext().getPackageManager().getPackageInfo(requireContext().getPackageName(), 0);
            String version = pInfo.versionName;
            binding.versionText.setText("Version " + version);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }

        binding.rateAppButton.setOnClickListener(v -> openUrl("market://details?id=" + requireContext().getPackageName()));
        binding.shareAppButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_SUBJECT, "Check out Smart Toolbox");
            intent.putExtra(Intent.EXTRA_TEXT, "Download Smart Toolbox from the Play Store: market://details?id=" + requireContext().getPackageName());
            startActivity(Intent.createChooser(intent, "Share via"));
        });
        binding.clearHistoryButton.setOnClickListener(v -> {
            sharedPreferencesHelper.clearHistory();
            Toast.makeText(getContext(), "History cleared", Toast.LENGTH_SHORT).show();
        });
    }

    private void openUrl(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}