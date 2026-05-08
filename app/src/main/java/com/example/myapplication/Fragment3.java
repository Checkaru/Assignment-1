package com.example.myapplication;


import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;


public class Fragment3 extends Fragment {

    private static final String ARG_NAME = "arg_name";


    public static Fragment3 newInstance(String name) {
        Fragment3 fragment = new Fragment3();
        Bundle args = new Bundle();
        args.putString(ARG_NAME, name);
        fragment.setArguments(args);
        return fragment;
    }

    public interface OnCheckboxStateChangedListener {
        void onCheckboxStateChanged(boolean isChecked);
    }

    public interface OnFragment3FinishListener {
        void onFragment3Finish();
    }

    private OnCheckboxStateChangedListener checkboxListener;
    private OnFragment3FinishListener      finishListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnCheckboxStateChangedListener) {
            checkboxListener = (OnCheckboxStateChangedListener) context;
        }
        if (context instanceof OnFragment3FinishListener) {
            finishListener = (OnFragment3FinishListener) context;
        } else {
            throw new RuntimeException(context + " must implement OnFragment3FinishListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_3, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String name = "";
        if (getArguments() != null) {
            name = getArguments().getString(ARG_NAME, "");
        }

        TextView tvWelcome   = view.findViewById(R.id.tv_welcome_name);
        CheckBox cbAgree     = view.findViewById(R.id.cb_agree);
        Button   btnContinue = view.findViewById(R.id.btn_continue);

        // Display the user's name
        tvWelcome.setText("Welcome, " + name + "!");

        // Button starts DISABLED
        btnContinue.setEnabled(false);
        btnContinue.setText(R.string.btn_continue);

        // ── Checkbox listener
        cbAgree.setOnCheckedChangeListener((buttonView, isChecked) -> {

            if (checkboxListener != null) {
                checkboxListener.onCheckboxStateChanged(isChecked);
            }

            btnContinue.setEnabled(isChecked);

            btnContinue.setText(isChecked ? R.string.btn_finish : R.string.btn_continue);
        });

        btnContinue.setOnClickListener(v -> {
            if (finishListener != null) {
                finishListener.onFragment3Finish();
            }
        });
    }

    @Override
    public void onDetach() {
        super.onDetach();
        checkboxListener = null;
        finishListener   = null;
    }
}
