package com.example.fragmentslab;


import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnF1 = findViewById(R.id.btnFragment1);
        Button btnF2 = findViewById(R.id.btnFragment2);

        // Fragment 1 affiché au démarrage
        loadFragment(new FragmentOne());

        btnF1.setOnClickListener(v -> loadFragment(new FragmentOne()));
        btnF2.setOnClickListener(v -> loadFragment(new FragmentTwo()));
    }

    private void loadFragment(Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fragment_container, fragment);
        // addToBackStack supprimé → navigation directe et propre
        ft.commit();
    }
}