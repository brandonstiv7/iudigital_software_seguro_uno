package IUDIGITAL.ui;

import IUDIGITAL.dao.DAOException;
import IUDIGITAL.dao.FuncionarioDAO;
import IUDIGITAL.dao.FuncionarioDAOImpl;
import IUDIGITAL.model.Funcionario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FuncionarioFrame extends JFrame {
    private FuncionarioDAO dao = new FuncionarioDAOImpl();
    private JTable table;
    private DefaultTableModel tableModel;

    public FuncionarioFrame() {
        setTitle("Gestión de Funcionarios - IUDIGITAL");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
        loadData();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{"ID","Tipo ID","Número","Nombres","Apellidos","Estado Civil","Sexo","Teléfono","Fecha Nac"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        JScrollPane sp = new JScrollPane(table);

        JButton btnNuevo = new JButton("Nuevo");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JPanel pBtns = new JPanel();
        pBtns.add(btnNuevo);
        pBtns.add(btnEditar);
        pBtns.add(btnEliminar);

        btnNuevo.addActionListener(e -> mostrarDialogoCrear());
        btnEditar.addActionListener(e -> mostrarDialogoEditar());
        btnEliminar.addActionListener(e -> eliminarSeleccion());

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(sp, BorderLayout.CENTER);
        getContentPane().add(pBtns, BorderLayout.SOUTH);
    }

    private void loadData() {
        try {
            List<Funcionario> lista = dao.listar();
            tableModel.setRowCount(0);
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            for (Funcionario f : lista) {
                String fn = f.getFechaNacimiento() != null ? f.getFechaNacimiento().format(fmt) : "";
                tableModel.addRow(new Object[]{
                        f.getId(), f.getTipoIdentificacion(), f.getNumeroIdentificacion(),
                        f.getNombres(), f.getApellidos(), f.getEstadoCivil(), f.getSexo(),
                        f.getTelefono(), fn
                });
            }
        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Error cargando datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarDialogoCrear() {
        FuncionarioDialog d = new FuncionarioDialog(this);
        d.setVisible(true);
        if (d.isSaved()) {
            loadData();
        }
    }

    private void mostrarDialogoEditar() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Selecciona un funcionario"); return; }
        int id = (int) tableModel.getValueAt(row, 0);
        try {
            Funcionario f = dao.obtenerPorId(id);
            if (f == null) { JOptionPane.showMessageDialog(this, "Funcionario no encontrado"); return; }
            FuncionarioDialog d = new FuncionarioDialog(this, f);
            d.setVisible(true);
            if (d.isSaved()) loadData();
        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarSeleccion() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Selecciona un funcionario"); return; }
        int id = (int) tableModel.getValueAt(row, 0);
        int opt = JOptionPane.showConfirmDialog(this, "Eliminar funcionario id " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opt == JOptionPane.YES_OPTION) {
            try {
                dao.eliminar(id);
                loadData();
            } catch (DAOException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FuncionarioFrame().setVisible(true);
        });
    }
}
