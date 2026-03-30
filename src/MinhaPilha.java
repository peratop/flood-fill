class MinhaPilha<T> implements Estrutura<T> {
    private Nodo<T> topo;

    public void inserir(T dado) {
        Nodo<T> novoNodo = new Nodo<>(dado);
        novoNodo.proximo = topo;
        topo = novoNodo;
    }

    public T remover() {
        if (vazia()) return null;
        T dado = topo.dado;
        topo = topo.proximo;
        return dado;
    }

    public boolean vazia() {
        return topo == null;
    }
}