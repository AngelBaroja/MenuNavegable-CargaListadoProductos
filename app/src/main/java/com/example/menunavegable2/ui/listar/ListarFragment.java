package com.example.menunavegable2.ui.listar;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.menunavegable2.MainActivityViewModel;
import com.example.menunavegable2.ProductoAdapter;
import com.example.menunavegable2.R;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ListarFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ListarFragment extends Fragment {

    private RecyclerView recyclerView;
    private ProductoAdapter adapter;
    private MainActivityViewModel vm;

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_listar, container, false);

        recyclerView = v.findViewById(R.id.recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        vm = new ViewModelProvider(requireActivity()).get(MainActivityViewModel.class);

        vm.getListaProductos().observe(getViewLifecycleOwner(), lista -> {
            adapter = new ProductoAdapter(lista);
            recyclerView.setAdapter(adapter);
        });

        return v;
    }
}