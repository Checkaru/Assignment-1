package com.example.myapplication;


import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class Fragment2 extends Fragment {

    private static final String ARG_NAME = "arg_name";

    public static Fragment2 newInstance(String name) {
        Fragment2 fragment = new Fragment2();
        Bundle args = new Bundle();
        args.putString(ARG_NAME, name);
        fragment.setArguments(args);
        return fragment;
    }

    public interface OnFragment2ContinueListener {
        void onFragment2Continue(String name, String email, String gender,
                                 String age, String university);
    }

    private OnFragment2ContinueListener listener;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnFragment2ContinueListener) {
            listener = (OnFragment2ContinueListener) context;
        } else {
            throw new RuntimeException(context + " must implement OnFragment2ContinueListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_2, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        EditText    etName       = view.findViewById(R.id.et_name);
        EditText    etEmail      = view.findViewById(R.id.et_email);
        RadioGroup  rgGender     = view.findViewById(R.id.rg_gender);
        EditText    etAge        = view.findViewById(R.id.et_age);
        EditText    etUniversity = view.findViewById(R.id.et_university);
        Button      btnContinue  = view.findViewById(R.id.btn_continue);

        btnContinue.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            if (TextUtils.isEmpty(name)) {
                Toast.makeText(requireContext(), "Please enter a name", Toast.LENGTH_SHORT).show();
                return;
            }


            String email = etEmail.getText().toString().trim();
            if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(requireContext(), "Please enter a valid email", Toast.LENGTH_SHORT).show();
                return;
            }

            // Determine selected gender
            int checkedId = rgGender.getCheckedRadioButtonId();
            String gender = null;
            if (checkedId != -1) {
                RadioButton rb = view.findViewById(checkedId);
                gender = rb.getText().toString();
            }
            if (TextUtils.isEmpty(gender)) {
                Toast.makeText(requireContext(), "Please enter a gender", Toast.LENGTH_SHORT).show();
                return;
            }

            String age = etAge.getText().toString().trim();
            String university = etUniversity.getText().toString().trim();

            listener.onFragment2Continue(name, email, gender, age, university);
        });
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}
