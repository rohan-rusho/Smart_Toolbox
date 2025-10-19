package com.toolboxpro.ultrasmart.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.toolboxpro.ultrasmart.R;
import com.toolboxpro.ultrasmart.databinding.FragmentUnitConverterBinding;
import com.toolboxpro.ultrasmart.utils.SharedPreferencesHelper;

import java.util.List;

public class UnitConverterFragment extends Fragment {

    private FragmentUnitConverterBinding binding;
    private SharedPreferencesHelper sharedPreferencesHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentUnitConverterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        sharedPreferencesHelper = new SharedPreferencesHelper(requireContext());

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(requireContext(),
                R.array.conversion_types, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.conversionTypeSpinner.setAdapter(adapter);

        binding.convertButton.setOnClickListener(v -> convert());
    }

    private void convert() {
        String conversionType = binding.conversionTypeSpinner.getSelectedItem().toString();
        String inputValueStr = binding.inputValue.getText().toString();

        if (inputValueStr.isEmpty()) {
            binding.resultText.setText("Please enter a value");
            return;
        }

        double inputValue = Double.parseDouble(inputValueStr);
        double result = 0;
        String resultString = "";

        switch (conversionType) {
            case "Length":
                result = inputValue * 3.281;
                resultString = inputValue + " m = " + String.format("%.2f", result) + " ft";
                break;
            case "Weight":
                result = inputValue * 2.205;
                resultString = inputValue + " kg = " + String.format("%.2f", result) + " lb";
                break;
            case "Temperature":
                result = (inputValue * 9/5) + 32;
                resultString = inputValue + " °C = " + String.format("%.2f", result) + " °F";
                break;
            case "Speed":
                result = inputValue * 0.621;
                resultString = inputValue + " kph = " + String.format("%.2f", result) + " mph";
                break;
            case "Area":
                result = inputValue * 10.764;
                resultString = inputValue + " m² = " + String.format("%.2f", result) + " ft²";
                break;
        }

        binding.resultText.setText(resultString);
        List<String> history = sharedPreferencesHelper.getHistory();
        history.add(0, "Unit Converter: " + resultString);
        sharedPreferencesHelper.saveHistory(history);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}