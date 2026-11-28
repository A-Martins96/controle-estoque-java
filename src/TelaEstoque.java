import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaEstoque extends JFrame {

    private Estoque estoque = new Estoque();

    private JTextField campoId;
    private JTextField campoNome;
    private JTextField campoQuantidade;
    private JTextField campoPreco;

    private JTextArea areaTexto;

    public TelaEstoque() {
        setTitle("Controle de Estoque");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centraliza

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(6, 2));

        painel.add(new JLabel("ID:"));
        campoId = new JTextField();
        painel.add(campoId);

        painel.add(new JLabel("Nome:"));
        campoNome = new JTextField();
        painel.add(campoNome);

        painel.add(new JLabel("Quantidade:"));
        campoQuantidade = new JTextField();
        painel.add(campoQuantidade);

        painel.add(new JLabel("Preço:"));
        campoPreco = new JTextField();
        painel.add(campoPreco);

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnListar = new JButton("Listar Produtos");

        painel.add(btnCadastrar);
        painel.add(btnListar);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);

        add(painel, BorderLayout.NORTH);
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);

        // Ações dos botões
        btnCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cadastrarProduto();
            }
        });

        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarProdutos();
            }
        });
    }

    private void cadastrarProduto() {
        try {
            int id = Integer.parseInt(campoId.getText());
            String nome = campoNome.getText();
            int quantidade = Integer.parseInt(campoQuantidade.getText());
            double preco = Double.parseDouble(campoPreco.getText());

            Produto produto = new Produto(id, nome, quantidade, preco);
            estoque.adicionarProduto(produto);

            JOptionPane.showMessageDialog(this, "Produto cadastrado!");
            limparCampos();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Preencha os campos corretamente.");
        }
    }

    private void listarProdutos() {
        areaTexto.setText("");
        estoque.listarProdutos();

        // solução simples: reimprimir manualmente
        for (int i = 0; i < 100; i++) {
            Produto p = estoque.buscarPorId(i);
            if (p != null) {
                areaTexto.append(p.toString() + "\n");
            }
        }
    }

    private void limparCampos() {
        campoId.setText("");
        campoNome.setText("");
        campoQuantidade.setText("");
        campoPreco.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaEstoque().setVisible(true);
        });
    }
}