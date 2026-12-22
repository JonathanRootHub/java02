package T_A.infraestructura;

import java.sql.*;
import java.util.*;

public class RepositorioMySqlDB<T> {

    @FunctionalInterface
    public interface RowMapper<T> {
        T map(ResultSet rs) throws SQLException;
    }

    @FunctionalInterface
    private interface ParamBinder {
        void bind(PreparedStatement ps) throws SQLException;
    }

    private final String url;
    private final String user;
    private final String pass;
    private final String tabla;
    private final String columnas;
    private final String colCodigo;
    private final RowMapper<T> mapper;

    public RepositorioMySqlDB(String db, String user, String pass,
                              String tabla, String columnas, String colCodigo,
                              RowMapper<T> mapper) {
        String bdLimpia = normalizarBaseDatos(db);
        this.url = "jdbc:mysql://localhost:3308/" + bdLimpia
                + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        this.user = user;
        this.pass = pass;
        this.tabla = tabla;
        this.columnas = columnas;
        this.colCodigo = colCodigo;
        this.mapper = mapper;
    }

    private static String normalizarBaseDatos(String db) {
        if (db == null || db.isBlank()) {
            throw new IllegalArgumentException("El nombre de la base de datos (DB_Database) está vacío.");
        }
        String limpia = db.trim();
        String prefijo = "mysql:driver:";
        if (limpia.toLowerCase(Locale.ROOT).startsWith(prefijo)) {
            limpia = limpia.substring(prefijo.length()).trim();
        }
        if (limpia.isEmpty()) {
            throw new IllegalArgumentException("Nombre de base de datos inválido: " + db);
        }
        return limpia;
    }

    public List<T> getAll() {
        return consultar("SELECT " + columnas + " FROM " + tabla, null);
    }

    public T getByCodigo(String codigo) {
        String sql = "SELECT " + columnas + " FROM " + tabla + " WHERE " + colCodigo + " = ?";
        List<T> res = consultar(sql, ps -> ps.setString(1, codigo));
        return res.isEmpty() ? null : res.get(0);
    }

    private List<T> consultar(String sql, ParamBinder binder) {
        List<T> lista = new	 ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass);
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                if (binder != null) binder.bind(ps);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        lista.add(mapper.map(rs));
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error consultando " + tabla + " | SQL: " + sql, e);
        }
        return lista;
    }
}