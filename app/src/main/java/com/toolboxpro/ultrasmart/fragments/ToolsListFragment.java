package com.toolboxpro.ultrasmart.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.toolboxpro.ultrasmart.R;
import com.toolboxpro.ultrasmart.adapters.ToolAdapter;
import com.toolboxpro.ultrasmart.databinding.FragmentToolsListBinding;
import com.toolboxpro.ultrasmart.utils.Tool;

import java.util.ArrayList;
import java.util.List;

public class ToolsListFragment extends Fragment implements ToolAdapter.OnToolClickListener {

    private FragmentToolsListBinding binding;
    private NavController navController;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentToolsListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        navController = NavHostFragment.findNavController(this);

        List<Tool> toolList = new ArrayList<>();
        toolList.add(new Tool("Unit Converter", R.drawable.ic_unit_converter));
        toolList.add(new Tool("QR Code Generator", R.drawable.ic_qr_code));
        toolList.add(new Tool("Text Case Converter", R.drawable.ic_text_case));
        toolList.add(new Tool("BMI Calculator", R.drawable.ic_bmi));
        toolList.add(new Tool("Age Calculator", R.drawable.ic_age));
        toolList.add(new Tool("Password Generator", R.drawable.ic_password_generator));
        toolList.add(new Tool("Nickname Generator", R.drawable.ic_nickname_generator));
        toolList.add(new Tool("Random Number Generator", R.drawable.ic_random_number_generator));
        toolList.add(new Tool("Stopwatch", R.drawable.ic_stopwatch));
        toolList.add(new Tool("Notes", R.drawable.ic_notes));
        toolList.add(new Tool("Morse Code Converter", R.drawable.ic_morse_code));
        toolList.add(new Tool("Dice Roller", R.drawable.ic_dice_roller));

        ToolAdapter adapter = new ToolAdapter(toolList, this);
        binding.toolsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.toolsRecyclerView.setAdapter(adapter);
    }

    @Override
    public void onToolClick(Tool tool) {
        switch (tool.getName()) {
            case "Unit Converter":
                navController.navigate(R.id.action_global_to_unitConverterFragment);
                break;
            case "QR Code Generator":
                navController.navigate(R.id.action_global_to_qrCodeGeneratorFragment);
                break;
            case "Text Case Converter":
                navController.navigate(R.id.action_global_to_textCaseConverterFragment);
                break;
            case "BMI Calculator":
                navController.navigate(R.id.action_global_to_bmiCalculatorFragment);
                break;
            case "Age Calculator":
                navController.navigate(R.id.action_global_to_ageCalculatorFragment);
                break;
            case "Password Generator":
                navController.navigate(R.id.action_global_to_passwordGeneratorFragment);
                break;
            case "Nickname Generator":
                navController.navigate(R.id.action_global_to_nicknameGeneratorFragment);
                break;
            case "Random Number Generator":
                navController.navigate(R.id.action_global_to_randomNumberGeneratorFragment);
                break;
            case "Stopwatch":
                navController.navigate(R.id.action_global_to_stopwatchFragment);
                break;
            case "Notes":
                navController.navigate(R.id.action_global_to_notesFragment);
                break;
            case "Morse Code Converter":
                navController.navigate(R.id.action_global_to_morseCodeConverterFragment);
                break;
            case "Dice Roller":
                navController.navigate(R.id.action_global_to_diceRollerFragment);
                break;
            default:
                Toast.makeText(getContext(), tool.getName() + " not implemented yet", Toast.LENGTH_SHORT).show();
                break;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}