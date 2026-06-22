package com.example.pz26;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ===== НАСТРОЙКА НИЖНЕЙ НАВИГАЦИИ =====
        BottomNavigationView navView = findViewById(R.id.bottom_navigation);

        // ===== ПОЛУЧАЕМ NAV_CONTROLLER =====
        NavHostFragment navHostFragment = (NavHostFragment)
                getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        assert navHostFragment != null;
        NavController navController = navHostFragment.getNavController();

        // ===== НАСТРАИВАЕМ APP BAR =====

        // ===== СВЯЗЫВАЕМ NAV_CONTROLLER С МЕНЮ =====
        NavigationUI.setupWithNavController(navView, navController);
    }
}