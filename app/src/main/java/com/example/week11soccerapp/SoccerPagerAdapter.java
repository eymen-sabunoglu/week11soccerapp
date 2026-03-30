package com.example.week11soccerapp;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.week11soccerapp.ui.FilterableFragment;
import com.example.week11soccerapp.ui.MatchesFragment;
import com.example.week11soccerapp.ui.PlayersFragment;
import com.example.week11soccerapp.ui.TeamsFragment;

public class SoccerPagerAdapter extends FragmentStateAdapter {

    private final FilterableFragment[] fragments = new FilterableFragment[] {
            TeamsFragment.newInstance(),
            PlayersFragment.newInstance(),
            MatchesFragment.newInstance()
    };

    public SoccerPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return (Fragment) fragments[position];
    }

    @Override
    public int getItemCount() {
        return fragments.length;
    }

    public FilterableFragment getFilterableFragment(int position) {
        return fragments[position];
    }
}