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
import com.example.week11soccerapp.adapter.TeamAdapter;
import com.example.week11soccerapp.data.DataProvider;
import com.example.week11soccerapp.data.TeamIterator;
import com.example.week11soccerapp.data.TeamRepository;
import com.example.week11soccerapp.model.Team;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TeamsFragment extends Fragment implements FilterableFragment {

    private TeamRepository repository;
    private TeamAdapter adapter;
    private final List<Team> displayedList = new ArrayList<>();
    private String currentQuery = "";
    private int currentSort = 0;
    private TextView textEmpty;

    public static TeamsFragment newInstance() {
        return new TeamsFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        textEmpty = view.findViewById(R.id.textEmpty);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        repository = new TeamRepository();
        repository.addAll(new DataProvider<>(DataProvider.createSampleTeams()).getItems());

        TeamIterator iterator = new TeamIterator(repository.getAll());
        while (iterator.hasNext()) {
            displayedList.add(iterator.next());
        }

        adapter = new TeamAdapter(displayedList, team ->
                Toast.makeText(requireContext(), team.getName(), Toast.LENGTH_SHORT).show()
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
        List<Team> result;

        if (currentQuery.isEmpty()) {
            result = repository.getAll();
        } else {
            result = repository.searchByKeyword(currentQuery);
        }

        if (currentSort == 0) {
            result.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        } else if (currentSort == 1) {
            result.sort((a, b) -> b.getName().compareToIgnoreCase(a.getName()));
        } else if (currentSort == 2) {
            result.sort(Comparator.comparingInt(Team::getFoundedYear));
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