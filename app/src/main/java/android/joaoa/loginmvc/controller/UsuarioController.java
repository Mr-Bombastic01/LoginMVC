package android.joaoa.loginmvc.controller;

import android.content.ContentValues;
import android.content.Context;

import android.joaoa.loginmvc.datamodel.UsuarioDataModel;
import android.joaoa.loginmvc.datasouce.AppDataBase;
import android.joaoa.loginmvc.model.Usuario;

public class UsuarioController extends AppDataBase implements iCrud <Usuario> {
    ContentValues dadosDoObjeto;
    public UsuarioController(Context context) {
        super(context);
    }

    @Override
    public boolean incluir(Usuario obj) {
        dadosDoObjeto = new ContentValues();
        dadosDoObjeto.put(UsuarioDataModel.EMAIL, obj.getUserEmail() );
        dadosDoObjeto.put(UsuarioDataModel.SENHA, obj.getPassword)() );


        return insert(UsuarioDataModel.TABELA, dadosDoObjeto);
    }

    @Override
    public boolean alterar(Usuario obj) {
        return false;
    }

    @Override
    public boolean deletar(Usuario obj) {
        return false;
    }

    @Override
    public boolean listar(Usuario obj) {
        return false;
    }
}
