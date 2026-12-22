package T_A.infraestructura;

import java.util.*;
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

    // Los valores llegan en el mismo orden que las columnas (el código es el primero)
    public void guardar(List<Object> valores) throws SQLException {
        String marcas = String.join(",", Collections.nCopies(valores.size(), "?"));
        ejecutar("INSERT INTO " + tabla + " (" + columnas + ") VALUES (" + marcas + ")", valores);
    }

    public void actualizar(List<Object> valores) throws SQLException {
        String[] cols = columnas.split(",\\s*");
        String cambios = String.join("=?, ", Arrays.copyOfRange(cols, 1, cols.length)) + "=?";
        List<Object> datos = new ArrayList<>(valores.subList(1, valores.size()));
        datos.add(valores.get(0));
        ejecutar("UPDATE " + tabla + " SET " + cambios + " WHERE " + colCodigo + " = ?", datos);
    }

    public void borrar(String codigo) throws SQLException {
        ejecutar("DELETE FROM " + tabla + " WHERE " + colCodigo + " = ?", List.of(codigo));
    }

    /** Valores de un registro tal como están en la base, o null si no existe. */
    public List<String> buscar(String codigo) throws SQLException {
        String sql = "SELECT " + columnas + " FROM " + tabla + " WHERE " + colCodigo + " = ?";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                List<String> fila = new ArrayList<>();
                for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) fila.add(rs.getString(i));
                return fila;
            }
        }
    }

    private void ejecutar(String sql, List<?> datos) throws SQLException {
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < datos.size(); i++) ps.setObject(i + 1, datos.get(i));
            if (ps.executeUpdate() == 0) throw new SQLException("No existe ese código.");
        }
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