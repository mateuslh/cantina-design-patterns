package cantina.command;

import cantina.model.Pedido;

public class DefinirMesaCommand implements Comando {

    private final Pedido pedido;
    private final int novaMesa;
    private Integer mesaAnterior;

    public DefinirMesaCommand(Pedido pedido, int novaMesa) {
        if (novaMesa <= 0) {
            throw new IllegalArgumentException("A mesa deve ser maior que zero.");
        }
        this.pedido = pedido;
        this.novaMesa = novaMesa;
    }

    @Override
    public void executar() {
        if (pedido.getStatus() == Pedido.Status.FINALIZADO) {
            throw new IllegalStateException("Pedido já finalizado, não pode ser alterado.");
        }
        mesaAnterior = pedido.getMesa();
        pedido.setMesa(novaMesa);
    }

    @Override
    public void desfazer() {
        pedido.setMesa(mesaAnterior);
    }

    @Override
    public String descricao() {
        return "Definir mesa " + novaMesa;
    }
}