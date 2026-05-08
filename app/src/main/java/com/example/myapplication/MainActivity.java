package com.example.myapplication;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity
        implements Fragment1.OnFragment1ContinueListener,
        Fragment2.OnFragment2ContinueListener,
        Fragment3.OnFragment3FinishListener {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            loadFragment1();
        }
    }

    // ── Fragment1 ──────────────────────────────────────────────────────────────

    private void loadFragment1() {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fragment_container, new Fragment1(), "fragment1");
        ft.commit();
    }

    @Override
    public void onFragment1Continue() {
        loadFragment2("");
    }


    // ── Fragment2 ──────────────────────────────────────────────────────────────

    private void loadFragment2(String name) {
        Fragment2 fragment2 = Fragment2.newInstance(name);
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fragment_container, fragment2, "fragment2");
        ft.addToBackStack(null);
        ft.commit();
    }

    @Override
    public void onFragment2Continue(String name, String email, String gender, String age, String university) {
        loadFragment3(name);
    }

    // ── Fragment3 ──────────────────────────────────────────────────────────────

    private void loadFragment3(String name) {
        Fragment3 fragment3 = Fragment3.newInstance(name);
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fragment_container, fragment3, "fragment3");
        ft.addToBackStack(null);
        ft.commit();
    }

    @Override
    public void onFragment3Finish() {

        finish();
    }
}
