
package com.escom.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {
    private Integer id;
    private String nombre;
    private String descripcion;
    private Timestamp fechaCreacion;

    @Override
    public String toString() {
        return nombre; // Mostramos solo el nombre en el JComboBox
    }
}
