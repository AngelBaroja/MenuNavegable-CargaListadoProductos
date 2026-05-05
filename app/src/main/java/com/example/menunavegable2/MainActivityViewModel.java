package com.example.menunavegable2;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.menunavegable2.modelo.Producto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MainActivityViewModel extends AndroidViewModel {
    private MutableLiveData<ArrayList<Producto>> listaProductos;
    public MainActivityViewModel(@NonNull Application application) {
        super(application);
    }
    public MutableLiveData<ArrayList<Producto>> getListaProductos() {
        if (listaProductos == null) {
            listaProductos = new MutableLiveData<>();
            listaProductos.setValue(new ArrayList<>());
        }
        return listaProductos;
    }

    public boolean agregarProducto(Producto p) {

        ArrayList<Producto> lista = getListaProductos().getValue();

        // validar repetido
        for (Producto prod : lista) {
            if (prod.getCodigo() == p.getCodigo()) {
                return false;
            }
        }

        lista.add(p);

        // ordenar
        Collections.sort(lista, Comparator.comparing(Producto::getDescripcion));

        listaProductos.setValue(lista);

        return true;
    }

}
