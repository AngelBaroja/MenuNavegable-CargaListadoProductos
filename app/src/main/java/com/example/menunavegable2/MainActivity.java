package com.example.menunavegable2;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.Menu;

import com.example.menunavegable2.modelo.Producto;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.navigation.NavigationView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.appcompat.app.AppCompatActivity;

import com.example.menunavegable2.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    public static ArrayList<Producto> listaGlobal = new ArrayList<>();
    private AppBarConfiguration mAppBarConfiguration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Toolbar
        setSupportActionBar(binding.appBarMain.toolbar);

        // NavHost
        NavHostFragment navHostFragment = (NavHostFragment)
                getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_content_main);

        NavController navController = navHostFragment.getNavController();

        // Drawer
        DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navView = findViewById(R.id.nav_view);

        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_cargar,
                R.id.nav_listar,
                R.id.nav_transform,
                R.id.nav_reflow,
                R.id.nav_slideshow,
                R.id.nav_settings
        ).setOpenableLayout(drawerLayout).build();


        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);

        // Conectar Drawer
        NavigationUI.setupWithNavController(navView, navController);

        // Bottom Navigation
        BottomNavigationView bottomNavView = findViewById(R.id.bottom_nav_view);
        if (bottomNavView != null) {
            NavigationUI.setupWithNavController(bottomNavView, navController);
        }

        //Salir
        navView.setNavigationItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_salir) {

                drawerLayout.closeDrawers();

                new AlertDialog.Builder(this)
                        .setTitle("Salir")
                        .setMessage("¿Querés cerrar la aplicación?")
                        .setPositiveButton("Sí", (dialog, which) -> finish())
                        .setNegativeButton("No", null)
                        .show();

                return true;
            }

            boolean handled = NavigationUI.onNavDestinationSelected(item, navController);

            if (handled) {
                drawerLayout.closeDrawers();
            }

            return handled;
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if (item.getItemId() == R.id.nav_salir) {

            new AlertDialog.Builder(this)
                    .setTitle("Salir")
                    .setMessage("¿Querés cerrar la aplicación?")
                    .setPositiveButton("Sí", (dialog, which) -> finish())
                    .setNegativeButton("No", null)
                    .show();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        boolean result = super.onCreateOptionsMenu(menu);
        // Using findViewById because NavigationView exists in different layout files
        // between w600dp and w1240dp
        NavigationView navView = findViewById(R.id.nav_view);
        if (navView == null) {
            // The navigation drawer already has the items including the items in the overflow menu
            // We only inflate the overflow menu if the navigation drawer isn't visible
            getMenuInflater().inflate(R.menu.overflow, menu);
        }
        return result;
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }
}