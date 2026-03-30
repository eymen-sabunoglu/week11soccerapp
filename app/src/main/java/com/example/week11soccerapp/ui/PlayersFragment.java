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
import com.example.week11soccerapp.adapter.PlayerAdapter;
import com.example.week11soccerapp.data.DataProvider;
import com.example.week11soccerapp.data.PlayerRepository;
import com.example.week11soccerapp.model.Player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PlayersFragment extends Fragment implements FilterableFragment {

    private PlayerRepository repository;
    private PlayerAdapter adapter;
    private final List<Player> displayedList = new ArrayList<>();
    private String currentQuery = "";
    private int currentSort = 0;
    private TextView textEmpty;

    public static PlayersFragment newInstance() {
        return new PlayersFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        textEmpty = view.findViewById(R.id.textEmpty);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        repository = new PlayerRepository();
        repository.addAll(new DataProvider<>(DataProvider.createSamplePlayers()).getItems());

        displayedList.addAll(repository.getAll());

        adapter = new PlayerAdapter(displayedList, player ->
                Toast.makeText(requireContext(), player.getName(), Toast.LENGTH_SHORT).show()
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
        List<Player> result;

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
            result.sort(Comparator.comparingInt(Player::getAge));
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