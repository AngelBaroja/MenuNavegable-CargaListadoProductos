package com.example.menunavegable2.ui.cargar;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.menunavegable2.MainActivityViewModel;
import com.example.menunavegable2.R;
import com.example.menunavegable2.modelo.Producto;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CargarFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CargarFragment extends Fragment {

    private EditText etCodigo, etDescripcion, etPrecio;
    private Button btnGuardar;
    private MainActivityViewModel vm;

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_cargar, container, false);

        etCodigo = v.findViewById(R.id.etCodigo);
        etDescripcion = v.findViewById(R.id.etDescripcion);
        etPrecio = v.findViewById(R.id.etPrecio);
        btnGuardar = v.findViewById(R.id.btnGuardar);

        vm = new ViewModelProvider(requireActivity()).get(MainActivityViewModel.class);

        btnGuardar.setOnClickListener(view -> {

            String cod = etCodigo.getText().toString();
            String desc = etDescripcion.getText().toString();
            String pre = etPrecio.getText().toString();

            // VALIDACIONES
            if (cod.isEmpty() || desc.isEmpty() || pre.isEmpty()) {
                Toast.makeText(getContext(), "Completar todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            Producto p = new Producto(
                    Integer.parseInt(cod),
                    desc,
                    Double.parseDouble(pre)
            );

            boolean ok = vm.agregarProducto(p);

            if (!ok) {
                Toast.makeText(getContext(), "Código repetido", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Producto agregado", Toast.LENGTH_SHORT).show();

                // limpiar campos
                etCodigo.setText("");
                etDescripcion.setText("");
                etPrecio.setText("");
            }
        });

        return v;
    }
}