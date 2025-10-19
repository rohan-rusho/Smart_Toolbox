package com.toolboxpro.ultrasmart.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.toolboxpro.ultrasmart.databinding.FragmentBmiCalculatorBinding;
import com.toolboxpro.ultrasmart.utils.SharedPreferencesHelper;

import java.util.List;

public class BmiCalculatorFragment extends Fragment {

    private FragmentBmiCalculatorBinding binding;
    private SharedPreferencesHelper sharedPreferencesHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentBmiCalculatorBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        sharedPreferencesHelper = new SharedPreferencesHelper(requireContext());

        binding.calculateButton.setOnClickListener(v -> calculateBmi());
    }

    private void calculateBmi() {
        String heightStr = binding.heightInput.getText().toString();
        String weightStr = binding.weightInput.getText().toString();

        if (heightStr.isEmpty() || weightStr.isEmpty()) {
            binding.bmiResultText.setText("Please enter height and weight");
            return;
        }

        float height = Float.parseFloat(heightStr) / 100;
        float weight = Float.parseFloat(weightStr);

        float bmi = weight / (height * height);

        displayBmi(bmi);
    }

    private void displayBmi(float bmi) {
        String bmiString = String.format("%.1f", bmi);
        binding.bmiResultText.setText(bmiString);

        String category;
        int color;
        int progress;

        if (bmi < 18.5) {
            category = "Underweight";
            color = Color.BLUE;
            progress = 25;
        } else if (bmi < 25) {
            category = "Normal";
            color = Color.GREEN;
            progress = 50;
        } else if (bmi < 30) {
            category = "Overweight";
            color = Color.YELLOW;
            progress = 75;
        } else {
            category = "Obese";
            color = Color.RED;
            progress = 100;
        }

        binding.bmiCategoryText.setText(category);
        binding.bmiCategoryText.setTextColor(color);
        binding.bmiProgressBar.setProgress(progress);

        List<String> history = sharedPreferencesHelper.getHistory();
        history.add(0, "BMI: " + bmiString + " (" + category + ")");
        sharedPreferencesHelper.saveHistory(history);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}