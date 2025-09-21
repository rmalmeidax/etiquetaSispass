package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SistemaEtiquetasAves extends JFrame {

    public SistemaEtiquetasAves() {
        setTitle("Sistema de Etiquetas - Criatório RMA");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setResizable(false);
        setLocationRelativeTo(null);

        add(new FormularioPanel());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SistemaEtiquetasAves().setVisible(true));
    }
}

class DadosEtiqueta {
    private String nome, nomeCientifico, anilha, marca, nascimento, sexo, criador, ctf, cpf, pai, mae;

    public DadosEtiqueta() {
        this.criador = "Rafael Maranduba de Almeida";
        this.ctf = "1219156";
        this.cpf = "088.145.767-18";
    }

    public void setNome(String n){ nome=n; }
    public void setNomeCientifico(String n){ nomeCientifico=n; }
    public void setAnilha(String a){ anilha=a; }
    public void setMarca(String m){ marca=m; }
    public void setNascimento(String n){ nascimento=n; }
    public void setSexo(String s){ sexo=s; }
    public void setPai(String p){ pai=p; }
    public void setMae(String m){ mae=m; }
    public void setCriador(String c){ criador=c; }
    public void setCtf(String c){ ctf=c; }
    public void setCpf(String c){ cpf=c; }

    public String formatarEtiqueta() {
        return String.format(
                "Nome: %s\nCRIATÓRIO RMA\nANILHA SISPASS 3.5 ES/A %s MARC. %s\n" +
                        "NASC. %s SEXO %s\nCRD. %s\nCTF: %s CPF: %s\n%s\nPAI %s MÃE %s",
                nome!=null?nome:"", anilha!=null?anilha:"", marca!=null?marca:"",
                nascimento!=null?nascimento:"", sexo!=null?sexo:"",
                criador, ctf, cpf,
                nomeCientifico!=null?nomeCientifico:"", pai!=null?pai:"N/I", mae!=null?mae:""
        );
    }
}

class FormularioPanel extends JPanel {

    private JTextField txtNome, txtNomeCientifico, txtAnilha, txtMarca, txtPai, txtMae, txtCriador, txtCTF, txtCPF;
    private JComboBox<String> cmbSexo;
    private JFormattedTextField txtNascimento;

    public FormularioPanel() {
        setOpaque(false);
        initComponents();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(0,0,new Color(200,255,200),0,getHeight(),new Color(100,180,100));
        g2.setPaint(gp);
        g2.fillRect(0,0,getWidth(),getHeight());
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        setBorder(new EmptyBorder(20,30,20,30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Campos
        txtNome = criarCampo(20);
        txtNomeCientifico = criarCampo(20);
        txtAnilha = criarCampo(12);
        txtMarca = criarCampo(8);
        txtPai = criarCampo(18);
        txtMae = criarCampo(18);
        txtCriador = criarCampo("Rafael Maranduba de Almeida",20);
        txtCTF = criarCampo("1219156",10);
        txtCPF = criarCampo("088.145.767-18",15);
        cmbSexo = new JComboBox<>(new String[]{"Macho","Fêmea"});

        try {
            MaskFormatter mf = new MaskFormatter("##/##/####");
            mf.setPlaceholderCharacter('_');
            txtNascimento = new JFormattedTextField(mf);
            txtNascimento.setColumns(10);
            txtNascimento.setText(new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
            txtNascimento.setFont(new Font("SansSerif",Font.PLAIN,13));
        } catch (ParseException e) { e.printStackTrace(); }

        int linha=0;
        addTitulo(gbc,linha++,"DADOS DA AVE");
        addCampo(gbc,linha++,"Nome:",txtNome);
        addCampo(gbc,linha++,"Nome Científico:",txtNomeCientifico);

        // Anilha + Marca na mesma linha
        gbc.gridx=0; gbc.gridy=linha; gbc.weightx=0.3;
        add(new JLabel("Anilha:"),gbc);
        gbc.gridx=1; gbc.weightx=0.4;
        add(txtAnilha,gbc);
        gbc.gridx=2; gbc.weightx=0.3;
        add(new JLabel("Marca:"),gbc);
        gbc.gridx=3; gbc.weightx=0.4;
        add(txtMarca,gbc);
        linha++;

        // Nascimento + Sexo
        gbc.gridx=0; gbc.gridy=linha; gbc.weightx=0.3;
        add(new JLabel("Nascimento:"),gbc);
        gbc.gridx=1; gbc.weightx=0.4;
        add(txtNascimento,gbc);
        gbc.gridx=2; gbc.weightx=0.3;
        add(new JLabel("Sexo:"),gbc);
        gbc.gridx=3; gbc.weightx=0.4;
        add(cmbSexo,gbc);
        linha++;

        // Pai + Mãe na mesma linha
        gbc.gridx=0; gbc.gridy=linha; gbc.weightx=0.3;
        add(new JLabel("Pai:"),gbc);
        gbc.gridx=1; gbc.weightx=0.4;
        add(txtPai,gbc);
        gbc.gridx=2; gbc.weightx=0.3;
        add(new JLabel("Mãe:"),gbc);
        gbc.gridx=3; gbc.weightx=0.4;
        add(txtMae,gbc);
        linha++;

        addTitulo(gbc,linha++,"CRIADOR");
        addCampo(gbc,linha++,"Nome:",txtCriador);
        addCampo(gbc,linha++,"CTF:",txtCTF);
        addCampo(gbc,linha++,"CPF:",txtCPF);

        // Botões
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER,20,0));
        panelBotoes.setOpaque(false);
        JButton btnSalvar = criarBotao("Gerar Etiqueta");
        JButton btnLimpar = criarBotao("Limpar");
        panelBotoes.add(btnSalvar);
        panelBotoes.add(btnLimpar);
        gbc.gridx=0; gbc.gridy=linha; gbc.gridwidth=4; gbc.anchor=GridBagConstraints.CENTER; gbc.fill=GridBagConstraints.NONE;
        add(panelBotoes,gbc);

        btnSalvar.addActionListener(this::salvarEtiqueta);
        btnLimpar.addActionListener(e->limparCampos());
    }

    private JTextField criarCampo(int tamanho) {
        JTextField txt = new JTextField(tamanho);
        txt.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY,1,true));
        txt.setBackground(new Color(230,255,230));
        txt.setForeground(Color.BLACK);
        txt.setFont(new Font("SansSerif",Font.PLAIN,13));
        return txt;
    }

    private JTextField criarCampo(String valor,int tamanho) {
        JTextField txt = criarCampo(tamanho);
        txt.setText(valor);
        return txt;
    }

    private JButton criarBotao(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(200,230,200));
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("SansSerif",Font.BOLD,13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY,1,true));
        return btn;
    }

    private void addTitulo(GridBagConstraints gbc,int linha,String titulo) {
        gbc.gridx=0; gbc.gridy=linha; gbc.gridwidth=4; gbc.anchor=GridBagConstraints.CENTER;
        JLabel lbl = new JLabel(titulo);
        lbl.setFont(new Font("SansSerif",Font.BOLD,16));
        lbl.setForeground(Color.BLACK);
        add(lbl,gbc);
        gbc.gridwidth=1; gbc.anchor=GridBagConstraints.WEST;
    }

    private void addCampo(GridBagConstraints gbc,int linha,String label,JTextField campo) {
        gbc.gridx=0; gbc.gridy=linha; gbc.weightx=0.3;
        JLabel lbl = new JLabel(label);
        lbl.setForeground(Color.BLACK);
        lbl.setFont(new Font("SansSerif",Font.PLAIN,14));
        add(lbl,gbc);
        gbc.gridx=1; gbc.gridwidth=3; gbc.weightx=0.7;
        add(campo,gbc);
        gbc.gridwidth=1;
    }

    private void salvarEtiqueta(ActionEvent e) {
        if(txtNome.getText().trim().isEmpty() || txtAnilha.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,"Nome e Anilha são obrigatórios!","Erro",JOptionPane.ERROR_MESSAGE);
            return;
        }
        DadosEtiqueta dados = new DadosEtiqueta();
        dados.setNome(txtNome.getText().trim());
        dados.setNomeCientifico(txtNomeCientifico.getText().trim());
        dados.setAnilha(txtAnilha.getText().trim());
        dados.setMarca(txtMarca.getText().trim());
        dados.setNascimento(txtNascimento.getText().trim());
        dados.setSexo((String)cmbSexo.getSelectedItem());
        dados.setPai(txtPai.getText().trim());
        dados.setMae(txtMae.getText().trim());
        dados.setCriador(txtCriador.getText().trim());
        dados.setCtf(txtCTF.getText().trim());
        dados.setCpf(txtCPF.getText().trim());

        JOptionPane.showMessageDialog(this,"Etiqueta gerada com sucesso!\n\n"+dados.formatarEtiqueta(),
                "Sucesso",JOptionPane.INFORMATION_MESSAGE);
    }

    private void limparCampos() {
        txtNome.setText("");
        txtNomeCientifico.setText("");
        txtAnilha.setText("");
        txtMarca.setText("");
        txtNascimento.setText(new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
        cmbSexo.setSelectedIndex(0);
        txtPai.setText("");
        txtMae.setText("");
        txtNome.requestFocus();
    }
}
