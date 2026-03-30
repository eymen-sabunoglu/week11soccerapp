package com.example.week11soccerapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11soccerapp.R;
import com.example.week11soccerapp.adapter.MatchAdapter;
import com.example.week11soccerapp.data.DataProvider;
import com.example.week11soccerapp.data.MatchRepository;
import com.example.week11soccerapp.model.Match;

import java.util.ArrayList;
import java.util.List;

public class MatchesFragment extends Fragment implements FilterableFragment {

    private MatchRepository repository;
    private MatchAdapter adapter;
    private final List<Match> displayedList = new ArrayList<>();
    private String currentQuery = "";
    private int currentSort = 0;
    private TextView textEmpty;

    public static MatchesFragment newInstance() {
        return new MatchesFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        textEmpty = view.findViewById(R.id.textEmpty);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        repository = new MatchRepository();
        repository.addAll(new DataProvider<>(DataProvider.createSampleMatches()).getItems());

        displayedList.addAll(repository.getAll());

        adapter = new MatchAdapter(displayedList, match ->
                Toast.makeText(requireContext(), match.getName(), Toast.LENGTH_SHORT).show()
        );

        recyclerView.setAdapter(adapter);
        updateView();
        return view;
    }

    @Override
    public void applySearch(String query) {
        currentQuery = query == null ? "" : query.trim();
        refreshData();
    }

    @Override
    public void applySort(int sortOption) {
        currentSort = sortOption;
        refreshData();
    }

    private void refreshData() {
        List<Match> result;

        if (currentQuery.isEmpty()) {
            result = repository.getAll();
        } else {
            result = repository.searchByKeyword(currentQuery);
        }

        if (currentSort == 0) {
            result.sort((a, b) -> a.getDate().compareToIgnoreCase(b.getDate()));
        } else if (currentSort == 1) {
            result.sort((a, b) -> b.getDate().compareToIgnoreCase(a.getDate()));
        } else if (currentSort == 2) {
            result.sort((a, b) -> a.getCompetition().compareToIgnoreCase(b.getCompetition()));
        }

        displayedList.clear();
        displayedList.addAll(result);
        updateView();
    }

    private void updateView() {
        adapter.updateData(new ArrayList<>(displayedList));
        textEmpty.setVisibility(displayedList.isEmpty() ? View.VISIBLE : View.GONE);
    }
}