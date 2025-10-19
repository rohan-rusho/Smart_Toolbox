package com.toolboxpro.ultrasmart.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.toolboxpro.ultrasmart.R;
import com.toolboxpro.ultrasmart.databinding.FragmentDiceRollerBinding;
import com.toolboxpro.ultrasmart.utils.SharedPreferencesHelper;

import java.util.List;
import java.util.Random;

public class DiceRollerFragment extends Fragment {

    private FragmentDiceRollerBinding binding;
    private SharedPreferencesHelper sharedPreferencesHelper;

    private static final int[] DICE_IMAGES = {
            R.drawable.ic_dice_1,
            R.drawable.ic_dice_2,
            R.drawable.ic_dice_3,
            R.drawable.ic_dice_4,
            R.drawable.ic_dice_5,
            R.drawable.ic_dice_6
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDiceRollerBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        sharedPreferencesHelper = new SharedPreferencesHelper(requireContext());
        binding.rollButton.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        Random random = new Random();
        int randomNumber = random.nextInt(6);
        binding.diceImage.setImageResource(DICE_IMAGES[randomNumber]);

        List<String> history = sharedPreferencesHelper.getHistory();
        history.add(0, "Dice Roll: " + (randomNumber + 1));
        sharedPreferencesHelper.saveHistory(history);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}