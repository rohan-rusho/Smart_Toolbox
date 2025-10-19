package com.toolboxpro.ultrasmart.fragments;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.toolboxpro.ultrasmart.databinding.FragmentAgeCalculatorBinding;
import com.toolboxpro.ultrasmart.utils.SharedPreferencesHelper;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class AgeCalculatorFragment extends Fragment {

    private FragmentAgeCalculatorBinding binding;
    private SharedPreferencesHelper sharedPreferencesHelper;
    private Calendar dobCalendar = Calendar.getInstance();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAgeCalculatorBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        sharedPreferencesHelper = new SharedPreferencesHelper(requireContext());

        binding.selectDobButton.setOnClickListener(v -> showDatePicker());
        binding.calculateAgeButton.setOnClickListener(v -> calculateAge());
    }

    private void showDatePicker() {
        new DatePickerDialog(requireContext(), (view, year, month, dayOfMonth) -> {
            dobCalendar.set(year, month, dayOfMonth);
            updateDobText();
        }, dobCalendar.get(Calendar.YEAR), dobCalendar.get(Calendar.MONTH), dobCalendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void updateDobText() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        binding.dobText.setText("Selected DOB: " + sdf.format(dobCalendar.getTime()));
    }

    private void calculateAge() {
        Calendar today = Calendar.getInstance();

        int years = today.get(Calendar.YEAR) - dobCalendar.get(Calendar.YEAR);
        int months = today.get(Calendar.MONTH) - dobCalendar.get(Calendar.MONTH);
        int days = today.get(Calendar.DAY_OF_MONTH) - dobCalendar.get(Calendar.DAY_OF_MONTH);

        if (days < 0) {
            months--;
            days += today.getActualMaximum(Calendar.DAY_OF_MONTH);
        }

        if (months < 0) {
            years--;
            months += 12;
        }

        String ageString = String.format(Locale.US, "You are %d years, %d months, and %d days old.", years, months, days);
        binding.ageResultText.setText(ageString);

        List<String> history = sharedPreferencesHelper.getHistory();
        history.add(0, "Age Calculation: " + ageString);
        sharedPreferencesHelper.saveHistory(history);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}