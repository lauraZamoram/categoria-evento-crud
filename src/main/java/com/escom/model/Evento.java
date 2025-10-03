package com.escom.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Evento {
    private Integer id;
    private String nombre;
    private String descripcion;
    private Date fecha;
    private Integer categoriaId;
    private String categoriaNombre; // para mostrar en la tabla
}
