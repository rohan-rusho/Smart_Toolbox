package com.toolboxpro.ultrasmart.fragments;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.toolboxpro.ultrasmart.databinding.FragmentTextCaseConverterBinding;
import com.toolboxpro.ultrasmart.utils.SharedPreferencesHelper;

import java.util.List;

public class TextCaseConverterFragment extends Fragment {

    private FragmentTextCaseConverterBinding binding;
    private SharedPreferencesHelper sharedPreferencesHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentTextCaseConverterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        sharedPreferencesHelper = new SharedPreferencesHelper(requireContext());

        binding.uppercaseButton.setOnClickListener(v -> convertToUppercase());
        binding.lowercaseButton.setOnClickListener(v -> convertToLowercase());
        binding.titleCaseButton.setOnClickListener(v -> convertToTitleCase());
        binding.sentenceCaseButton.setOnClickListener(v -> convertToSentenceCase());
        binding.copyButton.setOnClickListener(v -> copyToClipboard());
    }

    private void convertToUppercase() {
        String text = binding.inputText.getText().toString();
        String result = text.toUpperCase();
        binding.resultText.setText(result);
        List<String> history = sharedPreferencesHelper.getHistory();
        history.add(0, "Uppercase: " + result);
        sharedPreferencesHelper.saveHistory(history);
    }

    private void convertToLowercase() {
        String text = binding.inputText.getText().toString();
        String result = text.toLowerCase();
        binding.resultText.setText(result);
        List<String> history = sharedPreferencesHelper.getHistory();
        history.add(0, "Lowercase: " + result);
        sharedPreferencesHelper.saveHistory(history);
    }

    private void convertToTitleCase() {
        String text = binding.inputText.getText().toString();
        String[] words = text.split("\\s");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (word.length() > 0) {
                result.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1).toLowerCase()).append(" ");
            }
        }
        binding.resultText.setText(result.toString().trim());
        List<String> history = sharedPreferencesHelper.getHistory();
        history.add(0, "Title Case: " + result.toString().trim());
        sharedPreferencesHelper.saveHistory(history);
    }

    private void convertToSentenceCase() {
        String text = binding.inputText.getText().toString().toLowerCase();
        if (text.length() > 0) {
            text = Character.toUpperCase(text.charAt(0)) + text.substring(1);
        }
        binding.resultText.setText(text);
        List<String> history = sharedPreferencesHelper.getHistory();
        history.add(0, "Sentence Case: " + text);
        sharedPreferencesHelper.saveHistory(history);
    }

    private void copyToClipboard() {
        String text = binding.resultText.getText().toString();
        ClipboardManager clipboard = (ClipboardManager) requireActivity().getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Copied Text", text);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(getContext(), "Copied to clipboard", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}