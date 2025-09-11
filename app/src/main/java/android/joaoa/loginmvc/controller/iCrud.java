package android.joaoa.loginmvc.controller;

public interface iCrud  <T>{

    public boolean incluir(T obj);

    public boolean alterar(T obj);

    public boolean deletar(T obj);

    public boolean listar(T obj);
}
