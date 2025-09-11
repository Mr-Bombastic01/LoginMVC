package android.joaoa.loginmvc.datasouce;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.joaoa.loginmvc.datamodel.UsuarioDataModel;

public class AppDataBase extends SQLiteOpenHelper {
    SQLiteDatabase sqLiteDatabase;
    public static final String NAME = "app.sqlite";
    public static int version = 1;
    public AppDataBase( Context context) {
        super(context, NAME, null, version);
        sqLiteDatabase = getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(UsuarioDataModel.criarTabela());

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }


    public boolean insert(String tabela, ContentValues dados) {
        sqLiteDatabase = getWritableDatabase();
        boolean retorno = false;

        try {
            retorno = sqLiteDatabase.insert(tabela, null, dados) > 0;
        } catch (Exception e) {
            e.getMessage();
        }
    }
    public Boolean checkUserPassword(String username, String password){
        sqLiteDatabase = getWritableDatabase();
        boolean retorno = false;
        Cursor cursor = sqLiteDatabase.rawQuery("SELECT *FROM " +
                        UsuarioDataModel.TABELA + " WHERE email = ?",
                new String[]{userEmail});
        return cursor.getCount() > 0;
    }
}
