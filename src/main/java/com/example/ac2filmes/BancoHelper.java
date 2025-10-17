package com.example.ac2filmes;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BancoHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "meubanco.db";
    private static final int DATABASE_VERSION = 1;
    //Título, Diretor, AnoLançamento, Nota , Genero;
    // Nome da tabela e colunas – Para o caso de tabela única
    private static String TABLE_NAME = "filmes";
    private static String COLUMN_ID = "id";
    private static String COLUMN_TITULO = "Título";
    private static String COLUMN_DIRETOR = "Diretor";
    private static String COLUMN_ANO_LANCAMENTO = "AnoLançamentoulo";
    private static String COLUMN_NOTA = "Nota";

    private static String COLUMN_GENERO = "Genero";
    private static String COLUMN_ASSISTIU = "Assistiu";

    public BancoHelper(Context context){

        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = " CREATE TABLE " + TABLE_NAME + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_TITULO + " TEXT, "
                + COLUMN_DIRETOR + " TEXT, "
                + COLUMN_ANO_LANCAMENTO + " TEXT, "
                + COLUMN_NOTA + " TEXT, "
                + COLUMN_ASSISTIU + " INTEGER, "
                + COLUMN_GENERO + " TEXT)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long inserirFilme( String título, String diretor,String anoLançamento,String nota , String genero, boolean assistiu) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITULO, título);
        values.put(COLUMN_DIRETOR, diretor);
        values.put(COLUMN_ANO_LANCAMENTO, anoLançamento);
        values.put(COLUMN_NOTA, nota);
        values.put(COLUMN_GENERO, genero);
        values.put(COLUMN_ASSISTIU, assistiu ? 1 : 0);
        return db.insert(TABLE_NAME, null, values);
    }

    public Cursor listarFilme() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    public int atualizarFilme(int id,String título, String diretor,String anoLançamento,String nota , String genero, boolean assistiu)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITULO, título);
        values.put(COLUMN_DIRETOR, diretor);
        values.put(COLUMN_ANO_LANCAMENTO, anoLançamento);
        values.put(COLUMN_NOTA, nota);
        values.put(COLUMN_GENERO, genero);
        values.put(COLUMN_ASSISTIU, (assistiu ? 1 : 0));
        return db.update(TABLE_NAME, values, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
    }

    public int excluirFilme(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_NAME, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
    }

}
