package Repositorys;

public interface Repositorios<T, ID> {
    public void adicionar(T entidade);
    public void remover(ID id);
    public T consultar(ID id);
    public String listar();
    public boolean estaCheia();
}
