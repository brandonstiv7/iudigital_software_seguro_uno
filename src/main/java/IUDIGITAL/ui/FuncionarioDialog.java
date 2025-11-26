package IUDIGITAL.ui;

import IUDIGITAL.dao.DAOException;
import IUDIGITAL.dao.FuncionarioDAO;
import IUDIGITAL.dao.FuncionarioDAOImpl;
import IUDIGITAL.model.Funcionario;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class FuncionarioDialog extends JDialog {
    private JTextField txtTipoId = new JTextField(10);
    private JTextField txtNumId = new JTextField(15);
    private JTextField txtNombres = new JTextField(20);
    private JTextField txtApellidos = new JTextField(20);
    private JTextField txtEstadoCivil = new JTextField(15);
    private JTextField txtSexo = new JTextField(2);
    private JTextField txtDireccion = new JTextField(30);
    private JTextField txtTelefono = new JTextField(15);
    private JTextField txtFechaNac = new JTextField(10);

    private boolean saved = false;
    private FuncionarioDAO dao = new FuncionarioDAOImpl();
    private Funcionario funcionario;

    public FuncionarioDialog(Frame owner) {
        super(owner, "Nuevo Funcionario", true);
        init(null);
    }
    public FuncionarioDialog(Frame owner, Funcionario f) {
        super(owner, "Editar Funcionario", true);
        init(f);
    }

    private void init(Funcionario f) {
        this.funcionario = f;
        JPanel p = new JPanel(new GridLayout(0,2,5,5));
        p.add(new JLabel("Tipo ID:")); p.add(txtTipoId);
        p.add(new JLabel("Número ID:")); p.add(txtNumId);
        p.add(new JLabel("Nombres:")); p.add(txtNombres);
        p.add(new JLabel("Apellidos:")); p.add(txtApellidos);
        p.add(new JLabel("Estado Civil:")); p.add(txtEstadoCivil);
        p.add(new JLabel("Sexo (M/F/O):")); p.add(txtSexo);
        p.add(new JLabel("Dirección:")); p.add(txtDireccion);
        p.add(new JLabel("Teléfono:")); p.add(txtTelefono);
        p.add(new JLabel("Fecha Nac (yyyy-MM-dd):")); p.add(txtFechaNac);

        if (f != null) {
            txtTipoId.setText(f.getTipoIdentificacion());
            txtNumId.setText(f.getNumeroIdentificacion());
            txtNombres.setText(f.getNombres());
            txtApellidos.setText(f.getApellidos());
            txtEstadoCivil.setText(f.getEstadoCivil());
            txtSexo.setText(f.getSexo());
            txtDireccion.setText(f.getDireccion());
            txtTelefono.setText(f.getTelefono());
            if (f.getFechaNacimiento() != null) txtFechaNac.setText(f.getFechaNacimiento().toString());
        }

        JButton btnSave = new JButton("Guardar");
        JButton btnCancel = new JButton("Cancelar");
        btnSave.addActionListener(e -> onSave());
        btnCancel.addActionListener(e -> { saved = false; setVisible(false); });

        JPanel pBtns = new JPanel();
        pBtns.add(btnSave);
        pBtns.add(btnCancel);

        getContentPane().add(p, BorderLayout.CENTER);
        getContentPane().add(pBtns, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(getOwner());
    }

    private void onSave() {
        try {
            Funcionario f = funcionario != null ? funcionario : new Funcionario();
            f.setTipoIdentificacion(txtTipoId.getText().trim());
            f.setNumeroIdentificacion(txtNumId.getText().trim());
            f.setNombres(txtNombres.getText().trim());
            f.setApellidos(txtApellidos.getText().trim());
            f.setEstadoCivil(txtEstadoCivil.getText().trim());
            f.setSexo(txtSexo.getText().trim());
            f.setDireccion(txtDireccion.getText().trim());
            f.setTelefono(txtTelefono.getText().trim());
            String fnStr = txtFechaNac.getText().trim();
            if (!fnStr.isEmpty()) {
                try {
                    f.setFechaNacimiento(LocalDate.parse(fnStr));
                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(this, "Formato fecha inválido. Use yyyy-MM-dd");
                    return;
                }
            }
            if (f.getId() == 0) dao.crear(f);
            else dao.actualizar(f);
            saved = true;
            setVisible(false);
        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Error guardando: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isSaved() { return saved; }
}
