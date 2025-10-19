package com.toolboxpro.ultrasmart.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.toolboxpro.ultrasmart.databinding.FragmentRandomNumberGeneratorBinding;
import com.toolboxpro.ultrasmart.utils.SharedPreferencesHelper;

import java.util.List;
import java.util.Random;

public class RandomNumberGeneratorFragment extends Fragment {

    private FragmentRandomNumberGeneratorBinding binding;
    private SharedPreferencesHelper sharedPreferencesHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentRandomNumberGeneratorBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        sharedPreferencesHelper = new SharedPreferencesHelper(requireContext());
        binding.generateButton.setOnClickListener(v -> generateRandomNumber());
    }

    private void generateRandomNumber() {
        String minStr = binding.minInput.getText().toString();
        String maxStr = binding.maxInput.getText().toString();

        if (minStr.isEmpty() || maxStr.isEmpty()) {
            binding.randomNumberText.setText("Set min/max");
            return;
        }

        int min = Integer.parseInt(minStr);
        int max = Integer.parseInt(maxStr);

        if (min > max) {
            binding.randomNumberText.setText("Min > max");
            return;
        }

        Random random = new Random();
        int randomNumber = random.nextInt((max - min) + 1) + min;
        binding.randomNumberText.setText(String.valueOf(randomNumber));

        List<String> history = sharedPreferencesHelper.getHistory();
        history.add(0, "Random Number: " + randomNumber);
        sharedPreferencesHelper.saveHistory(history);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}