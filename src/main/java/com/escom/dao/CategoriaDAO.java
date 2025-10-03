package com.escom.dao;

import com.escom.model.Categoria;
import com.escom.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {
    public Integer insert(Categoria c) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_insert_categoria(?, ?)}")) {
            cs.setString(1, c.getNombre());
            cs.setString(2, c.getDescripcion());
            boolean hasResult = cs.execute();
            if (hasResult) try (ResultSet rs = cs.getResultSet()) {
                if (rs.next()) return rs.getInt("nuevo_id");
            }
            return null;
        }
    }

    public boolean update(Categoria c) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_update_categoria(?, ?, ?)}")) {
            cs.setInt(1, c.getId());
            cs.setString(2, c.getNombre());
            cs.setString(3, c.getDescripcion());
            boolean hasResult = cs.execute();
            if (hasResult) try (ResultSet rs = cs.getResultSet()) {
                if (rs.next()) return rs.getInt("filas_afectadas") > 0;
            }
            return false;
        }
    }

    public boolean delete(int id) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_delete_categoria(?)}")) {
            cs.setInt(1, id);
            boolean hasResult = cs.execute();
            if (hasResult) try (ResultSet rs = cs.getResultSet()) {
                if (rs.next()) return rs.getInt("filas_afectadas") > 0;
            }
            return false;
        }
    }

    public Categoria getById(int id) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_get_categoria_by_id(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
            return null;
        }
    }

    public List<Categoria> getAll() throws Exception {
        List<Categoria> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_get_all_categorias()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    private Categoria mapRow(ResultSet rs) throws SQLException {
        return new Categoria(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("descripcion"),
                rs.getTimestamp("fecha_creacion")
        );
    }
}
