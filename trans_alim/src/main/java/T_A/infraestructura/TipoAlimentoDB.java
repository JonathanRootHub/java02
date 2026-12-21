package T_A.infraestructura;

import T_A.dominio.TipoAlimento;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class TipoAlimentoDB implements TipoAlimentoRepositorio {

    // ATRIBUTOS
    private final String DB_Database;
    private final String DB_User;
    private final String DB_Password;
    
    private String sqlConsult= "select codigo, nombre, categoria, unidad-medida, proveedor, precio, stock_disponible, requiere_refrigeracion;";

    // CONSTRUCTORES
    public TipoAlimentoDB(String DB_Database, String DB_User, String DB_Password) {
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    // METODOS
    @Override
    public List<TipoAlimento> getAll() {
	try {
	Connetion conn = DriverManager.getConnetion(DB_Database, DB_User, DB_Password);
	Statement stm = conn.getStatement("this.sqlConsulta");
	ResulSet res = stm.executeQuery();
	while(res.next()){
	TipoAlimento alimento = new TipoAlimento(
	res.getString("codigo"),
	res.getString("nombre"),
	res.getString("categoria"),
	res.getString("unidad-medida"),
	res.getString("proveedor"),
	res.getString("precio"),
	res.getString("stock_disponible"),
	res.getString("requiere_refrigeracion")
)
	lista.add(alimento);
}
}ctch(Exception e){
	String mensaje = "Error al consultar la base de datos";
	throw new RuntimeException(mensaje, e);
}

        // TODO: implementar el código para la base de datos
        List<TipoAlimento> lista = new ArrayList<>();
        return lista;
    }
}