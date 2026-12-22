package T_A.infraestructura;

import T_A.dominio.TipoAlimento;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TipoAlimentoDB implements TipoAlimentoRepositorio {

    // ATRIBUTOS
    private final String DB_Database;
    private final String DB_User;
    private final String DB_Password;

    private static final String COLUMNAS =
            "codigo, nombre, categoria, unidadMedida, proveedor, precio, stockDisponible, requiereRefrigeracion";

    private final String sqlConsulta =
            "SELECT " + COLUMNAS + " FROM TipoAlimento";

    private final String sqlConsultaPorCodigo =
            "SELECT " + COLUMNAS + " FROM TipoAlimento WHERE codigo = ?";

    // CONSTRUCTORES
    public TipoAlimentoDB(String DB_Database, String DB_User, String DB_Password) {
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    // METODOS
    @Override
    public List<TipoAlimento> getAll() {
        List<TipoAlimento> lista = new ArrayList<>();
        String url = construirUrlJdbc(DB_Database);

        try (Connection conn = DriverManager.getConnection(url, DB_User, DB_Password);
             PreparedStatement ps = conn.prepareStatement(sqlConsulta);
             ResultSet res = ps.executeQuery()) {

            while (res.next()) {
                lista.add(mapearTipoAlimento(res));
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al consultar la base de datos", e);
        }

        return lista;
    }

    public TipoAlimento getByCodigo(String codigo) {
        String url = construirUrlJdbc(DB_Database);

        try (Connection conn = DriverManager.getConnection(url, DB_User, DB_Password);
             PreparedStatement ps = conn.prepareStatement(sqlConsultaPorCodigo)) {

            ps.setString(1, codigo);

            try (ResultSet res = ps.executeQuery()) {
                if (res.next()) {
                    return mapearTipoAlimento(res);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al consultar el registro con codigo: " + codigo, e);
        }

        return null;
    }

    private TipoAlimento mapearTipoAlimento(ResultSet res) throws SQLException {
        return new TipoAlimento(
                res.getString("codigo"),
                res.getString("nombre"),
                res.getString("categoria"),
                res.getString("unidadMedida"),
                res.getString("proveedor"),
                res.getDouble("precio"),
                res.getInt("stockDisponible"),
                res.getBoolean("requiereRefrigeracion")
        );
    }

    private String construirUrlJdbc(String dbOrUrl) {
        if (dbOrUrl != null && dbOrUrl.startsWith("jdbc:")) {
            return dbOrUrl;
        }
        return "jdbc:mysql://localhost:3308/" + dbOrUrl + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    }
}