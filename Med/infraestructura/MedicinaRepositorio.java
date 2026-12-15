package Med.infraestructura;

import java.util.List;
import Med.dominio.Medicina;

public interface MedicinaRepositorio{
	
	public List<Medicina> getAll();
	
}