package com.escom.dao;

import com.escom.model.Evento;
import com.escom.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventoDAO {

    public Integer insert(Evento e) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_insert_evento(?, ?, ?, ?)}")) {
            cs.setString(1, e.getNombre());
            cs.setString(2, e.getDescripcion());
            cs.setDate(3, e.getFecha());
            cs.setInt(4, e.getCategoriaId());
            boolean hasResult = cs.execute();
            if (hasResult) try (ResultSet rs = cs.getResultSet()) {
                if (rs.next()) return rs.getInt("nuevo_id");
            }
            return null;
        }
    }

    public boolean update(Evento e) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_update_evento(?, ?, ?, ?, ?)}")) {
            cs.setInt(1, e.getId());
            cs.setString(2, e.getNombre());
            cs.setString(3, e.getDescripcion());
            cs.setDate(4, e.getFecha());
            cs.setInt(5, e.getCategoriaId());
            boolean hasResult = cs.execute();
            if (hasResult) try (ResultSet rs = cs.getResultSet()) {
                if (rs.next()) return rs.getInt("filas_afectadas") > 0;
            }
            return false;
        }
    }

    public boolean delete(int id) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_delete_evento(?)}")) {
            cs.setInt(1, id);
            boolean hasResult = cs.execute();
            if (hasResult) try (ResultSet rs = cs.getResultSet()) {
                if (rs.next()) return rs.getInt("filas_afectadas") > 0;
            }
            return false;
        }
    }

    public Evento getById(int id) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_get_evento_by_id(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
            return null;
        }
    }

    public List<Evento> getAll() throws Exception {
        List<Evento> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_get_all_eventos()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    private Evento mapRow(ResultSet rs) throws SQLException {
        return new Evento(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("descripcion"),
                rs.getDate("fecha"),
                rs.getInt("categoria_id"),
                rs.getString("categoria_nombre")
        );
    }
}
