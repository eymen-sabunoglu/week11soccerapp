package com.example.week11soccerapp.ui;

public interface FilterableFragment {
    void applySearch(String query);
    void applySort(int sortOption);
}