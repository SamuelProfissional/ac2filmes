package com.example.ac2filmes;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


    EditText edtTítulo, edtDiretor, edtAnoLançamento, edtNota , edtGenero;
    Button btnSalvar;
    CheckBox btnAssistiu;
    ListView listViewFilmes;
    BancoHelper databaseHelper;
    ArrayAdapter<String> adapter;
    ArrayList<String> listarFilmes;
    ArrayList<Integer> listaIds;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




        //Título, Diretor, AnoLançamento, Nota , Genero;
        try
        {
            edtTítulo = findViewById(R.id.edtTítulo);
            edtDiretor = findViewById(R.id.edtDiretor);
            edtAnoLançamento = findViewById(R.id.edtAnoLançamento);
            edtNota = findViewById(R.id.edtNota);
            edtGenero = findViewById(R.id.edtGenero);
            btnAssistiu =  findViewById(R.id.btnAssistiu);
            btnSalvar = findViewById(R.id.btnSalvar);
            listViewFilmes = findViewById(R.id.listViewFilmes);
            databaseHelper = new BancoHelper(this);

            btnSalvar.setOnClickListener(v -> {
                String título = edtTítulo.getText().toString();
                String diretor = edtDiretor.getText().toString();
                String anoLançamento = edtAnoLançamento.getText().toString();
                String Nota = edtNota.getText().toString();
                String Genero = edtGenero.getText().toString();
                boolean assistiu = btnAssistiu.isChecked();
                if (!título.isEmpty() && !diretor.isEmpty() && !anoLançamento.isEmpty() && !Nota.isEmpty() && !Genero.isEmpty() ) {

                    long resultado = databaseHelper.inserirFilme(título,diretor,anoLançamento, Nota , Genero, assistiu);
                    if (resultado != -1) {
                        Toast.makeText(this, "Usuário salvo!", Toast.LENGTH_SHORT).show();
                        edtTítulo.setText("");
                        edtDiretor.setText("");
                        edtAnoLançamento.setText("");
                        edtNota.setText("");
                        edtGenero.setText("");
                        btnAssistiu.setChecked(false);

                        carregarFilme();
                    } else {
                        Toast.makeText(this, "Erro ao salvar!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                }
            });
            //ok

            listViewFilmes.setOnItemClickListener((parent, view, position, id) -> {
                int userId = listaIds.get(position);
                String título = listarFilmes.get(position).split(" - ")[1];
                String diretor = listarFilmes.get(position).split(" - ")[2];
                String anoLançamento = listarFilmes.get(position).split(" - ")[3];
                String Nota = listarFilmes.get(position).split(" - ")[4];
                String Genero = listarFilmes.get(position).split(" - ")[5];
                boolean assistiu = Boolean.parseBoolean(listarFilmes.get(position).split(" - ")[6]);


                edtTítulo.setText(título);
                edtDiretor.setText(diretor);
                edtAnoLançamento.setText(anoLançamento);
                edtNota.setText(Nota);
                edtGenero.setText(Genero);
                btnAssistiu.setChecked(false);
                btnSalvar.setText("Atualizar");
                //ok

                btnSalvar.setOnClickListener(v ->
                {

                    String novoTítulo = edtTítulo.getText().toString();
                    String novoDiretor = edtDiretor.getText().toString();
                    String novoAnoLançamento = edtAnoLançamento.getText().toString();
                    String novoNota = edtNota.getText().toString();
                    String novoGenero = edtGenero.getText().toString();
                    boolean novoAssistiu = btnAssistiu.isChecked();
// ========================================================================================================================
                    if (!novoTítulo.isEmpty() && !novoDiretor.isEmpty() && !novoAnoLançamento.isEmpty() && !novoNota.isEmpty() && !novoGenero.isEmpty()) {
                        int resultado = databaseHelper.atualizarFilme(userId, novoTítulo, novoDiretor,novoAnoLançamento,novoNota, novoGenero,novoAssistiu);
                        if (resultado > 0) {
                            Toast.makeText(this, "Usuário atualizado!", Toast.LENGTH_SHORT).show();
                            carregarFilme();
                            edtTítulo.setText("");
                            edtDiretor.setText("");
                            edtAnoLançamento.setText("");
                            edtNota.setText("");
                            edtGenero.setText("");
                            btnAssistiu.setChecked(false);
                            btnSalvar.setText("Salvar");

                        } else {
                            Toast.makeText(this, "Erro ao atualizar!", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

                listViewFilmes.setOnItemLongClickListener((adapterView, view1, pos, l) -> {
                    int idUsuario = listaIds.get(pos);
                    int deletado = databaseHelper.excluirFilme(idUsuario);
                    if (deletado > 0) {
                        Toast.makeText(this, "Usuário excluído!", Toast.LENGTH_SHORT).show();
                        carregarFilme();
                    }
                    return true;
                });
            });
        }
        catch (Exception e)
        {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }

    }


    private void carregarFilme() {
        Cursor cursor = databaseHelper.listarFilme();
        listarFilmes = new ArrayList<>();
        listaIds = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                // Título, Diretor, AnoLançamento, Nota , Genero;
                int id = cursor.getInt(0);
                String título = cursor.getString(1);
                String diretor = cursor.getString(2);
                String anoLançamento = cursor.getString(3);
                String Nota = cursor.getString(4);
                String Genero = cursor.getString(5);
                boolean assistiu = Boolean.parseBoolean(cursor.getString(6));

                // ==========================================

                listarFilmes.add(id + " - " + título + " - " + diretor + " - " + anoLançamento + " - " + Nota + " - " + Genero + " - " + assistiu);
                listaIds.add(id);
            } while (cursor.moveToNext());
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listarFilmes);
        listViewFilmes.setAdapter(adapter);
    }
    }
