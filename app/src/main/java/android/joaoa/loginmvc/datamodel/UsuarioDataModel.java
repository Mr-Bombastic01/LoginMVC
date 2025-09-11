package android.joaoa.loginmvc.datamodel;

public class UsuarioDataModel {

    public static final String TABELA = "usuario";

    public static final String ID = "id";

    public static final String NOME = "nome";

    public static final String EMAIL = "email";

    public static final String SENHA = "senha";


    public static String criarTabela() {
        return " CREATE TABLE " + TABELA + " (" +
                ID = "INTEGER PRIMARY KEY AUTOINCEMENT, " +
                NOME = "TEXT, "  +
                EMAIL = "TEXT, " +
                SENHA = "TEXT) ";
    }
}
