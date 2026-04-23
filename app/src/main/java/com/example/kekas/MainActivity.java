package com.example.kekas;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
public class MainActivity extends AppCompatActivity implements View.OnClickListener,
        AdapterView.OnItemSelectedListener {
    EditText edit1;
    TextView totalfinal;
    Spinner combo;
    Button BAgregar,BPagar;
    TableLayout tablaKekas;
    Arraysito arreglito = new Arraysito();
    ArrayList<Clasesita> aRegreso = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        String cadenitas[] = {"Selecciona", "Queso","Papa","Picadillo"};
        ArrayAdapter adaptadito;
        edit1 = findViewById(R.id.edit1);
        totalfinal = findViewById(R.id.totalfinal);
        tablaKekas = findViewById(R.id.tablaKekas);
        BAgregar = findViewById(R.id.BAgregar);
        BAgregar.setOnClickListener(this);
        BPagar = findViewById(R.id.BPagar);
        BPagar.setOnClickListener(this);
        combo = findViewById(R.id.combo);
        combo.setOnItemSelectedListener(this);
        adaptadito = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, cadenitas);
        combo.setAdapter(adaptadito);
    }
    @Override
    public void onClick(View v) {
        String cadenita1 = combo.getSelectedItem().toString();
        String cadenita = ((Button)v).getText().toString();
        int condicion = leerentero();
        if (condicion!=-1){
            if (cadenita.equals("Agregar")){
                if (cadenita1.equals("Queso")) {
                    Clasesita objetito = new Clasesita();
                    objetito.setDeque("Queso");
                    objetito.setCosto(20*condicion);
                    objetito.setCostouni(20);
                    objetito.setCuantas(condicion);
                    arreglito.agregar(objetito);
                    Toast.makeText(this, "Agregado", Toast.LENGTH_SHORT).show();
                }
                else {
                    if (cadenita1.equals("Papa")) {
                        Clasesita objetito = new Clasesita();
                        objetito.setDeque("Papa");
                        objetito.setCosto(30*condicion);
                        objetito.setCostouni(30);
                        objetito.setCuantas(condicion);
                        arreglito.agregar(objetito);
                        Toast.makeText(this, "Agregado", Toast.LENGTH_SHORT).show();
                    }
                    else{
                        if (cadenita1.equals("Picadillo")){
                            Clasesita objetito = new Clasesita();
                            objetito.setDeque("Picadillo");
                            objetito.setCosto(25*condicion);
                            objetito.setCostouni(25);
                            objetito.setCuantas(condicion);
                            arreglito.agregar(objetito);
                            Toast.makeText(this, "Agregado", Toast.LENGTH_SHORT).show();
                        }
                        else {
                            if (cadenita1.equals("Selecciona")) {
                                Toast.makeText(this, "Favor de selecionar una operación",
                                        Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(this, "Entrada invalida",
                                        Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                }
            }
            else {
                if (cadenita.equals("Pagar")) {
                    aRegreso = arreglito.regresar();
                    int apagar = 0;
                    int cuantos = aRegreso.size();

                    int count = tablaKekas.getChildCount();
                    if (count > 1) {
                        tablaKekas.removeViews(1, count - 1);
                    }

                    // Recorrer el ArrayList y crear una fila por cada keka
                    for (int i = 0; i < cuantos; ++i) {
                        TableRow fila = new TableRow(this);

                        TextView txtTipo = new TextView(this);
                        txtTipo.setText(aRegreso.get(i).getDeque());

                        TextView txtCostoUni = new TextView(this);
                        txtCostoUni.setText(String.valueOf(aRegreso.get(i).getCostouni()));

                        TextView txtCuantas = new TextView(this);
                        txtCuantas.setText(String.valueOf(aRegreso.get(i).getCuantas()));

                        TextView txtTotal = new TextView(this);
                        txtTotal.setText(String.valueOf(aRegreso.get(i).getCosto()));

                        fila.addView(txtTipo);
                        fila.addView(txtCostoUni);
                        fila.addView(txtCuantas);
                        fila.addView(txtTotal);

                        tablaKekas.addView(fila);

                        apagar += aRegreso.get(i).getCosto();
                    }
                    totalfinal.setText("Total: " + apagar);
                }
            }
        }
        else {
            Toast.makeText(this, "Entrada invalida", Toast.LENGTH_SHORT).show();
        }
    }
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {}
    @Override
    public void onNothingSelected(AdapterView<?> parent) {}
    public int leerentero() {
        try {
            return Integer.parseInt(edit1.getText().toString());
        } catch (NumberFormatException ex) {
            return -1;
        }
    }
}