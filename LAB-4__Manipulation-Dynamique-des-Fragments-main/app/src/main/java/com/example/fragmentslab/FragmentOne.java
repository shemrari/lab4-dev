package com.example.fragmentslab;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class FragmentOne extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_one, container, false);

        TextView tvTitle = view.findViewById(R.id.tvTitle1);
        Button btn = view.findViewById(R.id.btnClick1);

        btn.setOnClickListener(v -> {
            tvTitle.setText("Bonjour depuis Fragment 1 !");
        });

        return view;
    }
}