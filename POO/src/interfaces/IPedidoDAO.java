package interfaces;

import java.util.List;

import modelos.Pedido;

public interface IPedidoDAO {

    void salvar(Pedido pedido);

    List<Pedido> consultar();

    Pedido consultar(int id);

    void deletar(int id);
}