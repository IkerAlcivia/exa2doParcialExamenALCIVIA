
package controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Producto;


public class ProductoDAO {
    
    public List<Producto> listar() throws SQLException {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT ID,NOMBRE,PRECIO,CANTIDAD FROM producto  ORDER BY ID DESC";
        try ( Connection c = BDUtil.getConnection();  PreparedStatement ps = c.prepareStatement(sql);  ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Producto p = new Producto();
                p.setID(rs.getInt("ID"));
                p.setNOMBRE(rs.getString("Nombre"));
                p.setPRECIO(rs.getDouble("precio"));
                p.setCANTIDAD(rs.getInt("cantidad"));
                
                lista.add(p);
            }
        }
        return lista;
    }
    
}
