package T_A.infraestructura;

import T_A.dominio.*;
import java.util.Objects;

public final class RepositorioDB {

    private final String db;
    private final String user;
    private final String pass;

    public RepositorioDB(String db, String user, String pass) {
        this.db = Objects.requireNonNull(db, "db no puede ser null").trim();
        this.user = user;
        this.pass = pass;
    }

    public RepositorioMySqlDB<TipoAlimento> tipoAlimento() {
    return repo("TipoAlimento",
            "codigo, nombre, categoria, unidadMedida, proveedor, precio, stockDisponible, requiereRefrigeracion",
            rs -> new TipoAlimento(
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("categoria"),
                    rs.getString("unidadMedida"),
                    rs.getString("proveedor"),
                    rs.getDouble("precio"),
                    rs.getInt("stockDisponible"),
                    rs.getBoolean("requiereRefrigeracion")));
}

    public RepositorioMySqlDB<SupervisorLogistica> supervisorLogistica() {
        return repo("supervisorlogistica",
                "codigo, nombre, cedula, telefono, correo, zonaasignada, turno, activo",
                rs -> new SupervisorLogistica(
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getString("cedula"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("zonaasignada"),
                        rs.getString("turno"),
                        rs.getBoolean("activo")));
    }

    public RepositorioMySqlDB<Conductor> conductor() {
        return repo("conductor",
                "codigo, nombre, cedula, telefono, tipolicencia, aniosexperiencia, codigosupervisor, disponible",
                rs -> new Conductor(
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getString("cedula"),
                        rs.getString("telefono"),
                        rs.getString("tipolicencia"),
                        rs.getInt("aniosexperiencia"),
                        rs.getString("codigosupervisor"),
                        rs.getBoolean("disponible")));
    }

    public RepositorioMySqlDB<Cliente> cliente() {
        return repo("cliente",
                "codigo, razonsocial, ruc, tipocliente, telefono, correo, ciudad, activo",
                rs -> new Cliente(
                        rs.getString("codigo"),
                        rs.getString("razonsocial"),
                        rs.getString("ruc"),
                        rs.getString("tipocliente"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("ciudad"),
                        rs.getBoolean("activo")));
    }

    public RepositorioMySqlDB<Local> local() {
        return repo("local",
                "codigo, nombre, tipo, direccion, ciudad, horarioatencion, capacidadkg, tienecamarafria",
                rs -> new Local(
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getString("tipo"),
                        rs.getString("direccion"),
                        rs.getString("ciudad"),
                        rs.getString("horarioatencion"),
                        rs.getInt("capacidadkg"),
                        rs.getBoolean("tienecamarafria")));
    }

    public RepositorioMySqlDB<Transporte> transporte() {
        return repo("transporte",
                "codigo, placa, marca, modelo, tipovehiculo, capacidadkg, tienefrio, estado",
                rs -> new Transporte(
                        rs.getString("codigo"),
                        rs.getString("placa"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("tipovehiculo"),
                        rs.getInt("capacidadkg"),
                        rs.getBoolean("tienefrio"),
                        rs.getString("estado")));
    }

    public RepositorioMySqlDB<Envio> envio() {
        return repo("envio",
                "codigo, fecha, codigocliente, codigoalimento, cantidadkg, codigoorigen, "
                + "codigodestino, codigoconductor, codigosupervisor, codigotransporte, estado",
                rs -> new Envio(
                        rs.getString("codigo"),
                        rs.getString("fecha"),
                        rs.getString("codigocliente"),
                        rs.getString("codigoalimento"),
                        rs.getString("cantidadkg"),
                        rs.getString("codigoorigen"),
                        rs.getString("codigodestino"),
                        rs.getString("codigoconductor"),
                        rs.getString("codigosupervisor"),
                        rs.getDouble("codigotransporte"),
                        rs.getString("estado")));
    }

    private <T> RepositorioMySqlDB<T> repo(String tabla, String cols,
                                          RepositorioMySqlDB.RowMapper<T> mapper) {
        return new RepositorioMySqlDB<>(db, user, pass, tabla, cols, "codigo", mapper);
    }
}