package com.example.week11soccerapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.SearchView;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.example.week11soccerapp.ui.FilterableFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private SearchView searchView;
    private Spinner spinnerSort;
    private ViewPager2 viewPager;
    private SoccerPagerAdapter pagerAdapter;

    private final String[] tabTitles = {"Teams", "Players", "Matches"};
    private final String[] sortOptions = {"A-Z / Oldest", "Z-A / Newest", "Extra Sort"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        searchView = findViewById(R.id.searchView);
        spinnerSort = findViewById(R.id.spinnerSort);
        viewPager = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);

        pagerAdapter = new SoccerPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);
        viewPager.setOffscreenPageLimit(3);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(tabTitles[position])
        ).attach();

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                sortOptions
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(spinnerAdapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                applySearchToCurrentFragment(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                applySearchToCurrentFragment(newText);
                return true;
            }
        });

        spinnerSort.setOnItemSelectedListener(new SimpleItemSelectedListener(position -> {
            applySortToCurrentFragment(position);
        }));

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                applySearchToCurrentFragment(searchView.getQuery().toString());
                applySortToCurrentFragment(spinnerSort.getSelectedItemPosition());
            }
        });
    }

    private void applySearchToCurrentFragment(String query) {
        FilterableFragment fragment = pagerAdapter.getFilterableFragment(viewPager.getCurrentItem());
        fragment.applySearch(query);
    }

    private void applySortToCurrentFragment(int sortOption) {
        FilterableFragment fragment = pagerAdapter.getFilterableFragment(viewPager.getCurrentItem());
        fragment.applySort(sortOption);
    }
}