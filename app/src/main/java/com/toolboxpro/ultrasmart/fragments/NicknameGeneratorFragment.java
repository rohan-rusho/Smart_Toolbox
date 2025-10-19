package com.toolboxpro.ultrasmart.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.toolboxpro.ultrasmart.databinding.FragmentNicknameGeneratorBinding;
import com.toolboxpro.ultrasmart.utils.SharedPreferencesHelper;

import java.util.List;
import java.util.Random;

public class NicknameGeneratorFragment extends Fragment {

    private FragmentNicknameGeneratorBinding binding;
    private SharedPreferencesHelper sharedPreferencesHelper;

    private static final String[] ADJECTIVES = {
            "Awesome", "Bold", "Creative", "Daring", "Epic", "Fearless", "Gallant", "Heroic", "Invincible", "Jovial", "Keen", "Lucky", "Magnificent", "Noble", "Optimistic", "Proud", "Questing", "Radiant", "Stellar", "Triumphant", "Unbeaten", "Valiant", "Witty", "X-factor", "Youthful", "Zealous"
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentNicknameGeneratorBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        sharedPreferencesHelper = new SharedPreferencesHelper(requireContext());
        binding.generateButton.setOnClickListener(v -> generateNickname());
    }

    private void generateNickname() {
        String name = binding.nameInput.getText().toString().trim();
        if (name.isEmpty()) {
            binding.nicknameText.setText("Please enter a name");
            return;
        }

        Random random = new Random();
        String adjective = ADJECTIVES[random.nextInt(ADJECTIVES.length)];
        String nickname = adjective + " " + name;
        binding.nicknameText.setText(nickname);

        List<String> history = sharedPreferencesHelper.getHistory();
        history.add(0, "Nickname Generated: " + nickname);
        sharedPreferencesHelper.saveHistory(history);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}