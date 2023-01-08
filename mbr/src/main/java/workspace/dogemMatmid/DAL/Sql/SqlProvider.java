package workspace.dogemMatmid.DAL.Sql;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class SqlProvider {
    protected static SessionFactory sessionFactory = null;

    public SqlProvider() {
        sessionFactory = new Configuration().configure().buildSessionFactory();
    }

    public void tearDown() throws Exception
    {
        sessionFactory.close();
    }
}