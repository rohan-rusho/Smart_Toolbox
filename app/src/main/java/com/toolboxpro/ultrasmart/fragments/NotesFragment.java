package com.toolboxpro.ultrasmart.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.toolboxpro.ultrasmart.databinding.FragmentNotesBinding;
import com.toolboxpro.ultrasmart.utils.SharedPreferencesHelper;

import java.util.List;

public class NotesFragment extends Fragment {

    private FragmentNotesBinding binding;
    private SharedPreferencesHelper sharedPreferencesHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentNotesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        sharedPreferencesHelper = new SharedPreferencesHelper(requireContext());
        binding.notesEditText.setText(sharedPreferencesHelper.getHistory().stream().filter(s -> s.startsWith("Note:")).findFirst().orElse(""));
        binding.saveButton.setOnClickListener(v -> saveNote());
    }

    private void saveNote() {
        String note = binding.notesEditText.getText().toString();
        List<String> history = sharedPreferencesHelper.getHistory();
        history.removeIf(s -> s.startsWith("Note:"));
        history.add(0, "Note: " + note);
        sharedPreferencesHelper.saveHistory(history);
        Toast.makeText(getContext(), "Note saved", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}