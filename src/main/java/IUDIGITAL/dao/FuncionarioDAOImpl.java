package IUDIGITAL.dao;

import IUDIGITAL.model.Funcionario;
import IUDIGITAL.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAOImpl implements FuncionarioDAO {

    @Override
    public List<Funcionario> listar() throws DAOException {
        String sql = "SELECT id, tipo_identificacion, numero_identificacion, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento FROM funcionarios";
        List<Funcionario> lista = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Funcionario f = mapRow(rs);
                lista.add(f);
            }
        } catch (SQLException ex) {
            throw new DAOException("Error listando funcionarios", ex);
        }
        return lista;
    }

    @Override
    public Funcionario obtenerPorId(int id) throws DAOException {
        String sql = "SELECT id, tipo_identificacion, numero_identificacion, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento FROM funcionarios WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                } else {
                    return null;
                }
            }
        } catch (SQLException ex) {
            throw new DAOException("Error obteniendo funcionario por id", ex);
        }
    }

    @Override
    public void crear(Funcionario f) throws DAOException {
        String sql = "INSERT INTO funcionarios (tipo_identificacion, numero_identificacion, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento, fecha_ingreso) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, CURRENT_DATE())";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, f.getTipoIdentificacion());
            ps.setString(2, f.getNumeroIdentificacion());
            ps.setString(3, f.getNombres());
            ps.setString(4, f.getApellidos());
            ps.setString(5, f.getEstadoCivil());
            ps.setString(6, f.getSexo());
            ps.setString(7, f.getDireccion());
            ps.setString(8, f.getTelefono());
            if (f.getFechaNacimiento() != null) ps.setDate(9, Date.valueOf(f.getFechaNacimiento()));
            else ps.setNull(9, Types.DATE);
            ps.executeUpdate();
            try (ResultSet gk = ps.getGeneratedKeys()) {
                if (gk.next()) f.setId(gk.getInt(1));
            }
        } catch (SQLException ex) {
            System.err.println("❌ Error SQL al crear funcionario:");
            ex.printStackTrace(); // muestra todo el detalle del error
            throw new DAOException("Error creando funcionario: " + ex.getMessage(), ex);
        }

    }

    @Override
    public void actualizar(Funcionario f) throws DAOException {
        String sql = "UPDATE funcionarios SET tipo_identificacion=?, numero_identificacion=?, nombres=?, apellidos=?, estado_civil=?, sexo=?, direccion=?, telefono=?, fecha_nacimiento=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, f.getTipoIdentificacion());
            ps.setString(2, f.getNumeroIdentificacion());
            ps.setString(3, f.getNombres());
            ps.setString(4, f.getApellidos());
            ps.setString(5, f.getEstadoCivil());
            ps.setString(6, f.getSexo());
            ps.setString(7, f.getDireccion());
            ps.setString(8, f.getTelefono());
            if (f.getFechaNacimiento() != null) ps.setDate(9, Date.valueOf(f.getFechaNacimiento()));
            else ps.setNull(9, Types.DATE);
            ps.setInt(10, f.getId());
            int r = ps.executeUpdate();
            if (r == 0) throw new DAOException("No se actualizó ningún registro, id: " + f.getId());
        } catch (SQLException ex) {
            throw new DAOException("Error actualizando funcionario", ex);
        }
    }

    @Override
    public void eliminar(int id) throws DAOException {
        String sql = "DELETE FROM funcionarios WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            int r = ps.executeUpdate();
            if (r == 0) throw new DAOException("No se encontró el funcionario para eliminar, id: " + id);
        } catch (SQLException ex) {
            throw new DAOException("Error eliminando funcionario", ex);
        }
    }

    private Funcionario mapRow(ResultSet rs) throws SQLException {
        Funcionario f = new Funcionario();
        f.setId(rs.getInt("id"));
        f.setTipoIdentificacion(rs.getString("tipo_identificacion"));
        f.setNumeroIdentificacion(rs.getString("numero_identificacion"));
        f.setNombres(rs.getString("nombres"));
        f.setApellidos(rs.getString("apellidos"));
        f.setEstadoCivil(rs.getString("estado_civil"));
        f.setSexo(rs.getString("sexo"));
        f.setDireccion(rs.getString("direccion"));
        f.setTelefono(rs.getString("telefono"));
        Date d = rs.getDate("fecha_nacimiento");
        if (d != null) f.setFechaNacimiento(d.toLocalDate());
        return f;
    }
}
