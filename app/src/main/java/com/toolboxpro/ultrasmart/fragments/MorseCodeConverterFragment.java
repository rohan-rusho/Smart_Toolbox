package com.toolboxpro.ultrasmart.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.toolboxpro.ultrasmart.databinding.FragmentMorseCodeConverterBinding;
import com.toolboxpro.ultrasmart.utils.SharedPreferencesHelper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MorseCodeConverterFragment extends Fragment {

    private FragmentMorseCodeConverterBinding binding;
    private SharedPreferencesHelper sharedPreferencesHelper;

    private static final Map<Character, String> morseCodeMap = new HashMap<>();
    static {
        morseCodeMap.put('a', ".-");
        morseCodeMap.put('b', "-...");
        morseCodeMap.put('c', "-.-.");
        morseCodeMap.put('d', "-..");
        morseCodeMap.put('e', ".");
        morseCodeMap.put('f', "..-.");
        morseCodeMap.put('g', "--.");
        morseCodeMap.put('h', "....");
        morseCodeMap.put('i', "..");
        morseCodeMap.put('j', ".---");
        morseCodeMap.put('k', "-.");
        morseCodeMap.put('l', ".-..");
        morseCodeMap.put('m', "--");
        morseCodeMap.put('n', "-.");
        morseCodeMap.put('o', "---");
        morseCodeMap.put('p', ".--.");
        morseCodeMap.put('q', "--.-");
        morseCodeMap.put('r', ".-.");
        morseCodeMap.put('s', "...");
        morseCodeMap.put('t', "-");
        morseCodeMap.put('u', "..-");
        morseCodeMap.put('v', "...-");
        morseCodeMap.put('w', ".--");
        morseCodeMap.put('x', "-..-");
        morseCodeMap.put('y', "-.--");
        morseCodeMap.put('z', "--..");
        morseCodeMap.put('1', ".-----");
        morseCodeMap.put('2', "..---");
        morseCodeMap.put('3', "...--");
        morseCodeMap.put('4', "....-");
        morseCodeMap.put('5', ".....");
        morseCodeMap.put('6', "-....");
        morseCodeMap.put('7', "--...");
        morseCodeMap.put('8', "---..");
        morseCodeMap.put('9', "----.");
        morseCodeMap.put('0', "-----");
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMorseCodeConverterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        sharedPreferencesHelper = new SharedPreferencesHelper(requireContext());
        binding.convertButton.setOnClickListener(v -> convertToMorse());
    }

    private void convertToMorse() {
        String text = binding.inputText.getText().toString().toLowerCase();
        StringBuilder morse = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (morseCodeMap.containsKey(c)) {
                morse.append(morseCodeMap.get(c)).append(" ");
            }
        }
        binding.morseCodeText.setText(morse.toString());

        List<String> history = sharedPreferencesHelper.getHistory();
        history.add(0, "Morse: " + morse.toString());
        sharedPreferencesHelper.saveHistory(history);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}