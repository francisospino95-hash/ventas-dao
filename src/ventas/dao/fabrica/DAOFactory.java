
package ventas.dao.fabrica;

import ventas.dao.ClienteDAO;
import ventas.dao.impl.ClienteDAOImpl;

public class DAOFactory {

    private DAOFactory(){}

    public static ClienteDAO obtenerClienteDAO(){
        return new ClienteDAOImpl();
    }
}
