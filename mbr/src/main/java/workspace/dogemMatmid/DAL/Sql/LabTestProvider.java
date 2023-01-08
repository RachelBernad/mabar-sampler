package workspace.dogemMatmid.DAL.Sql;

import org.dom4j.tree.BackedList;
import org.hibernate.Query;
import org.hibernate.Session;
import workspace.dogemMatmid.Core.models.LabTest;
import workspace.dogemMatmid.Core.models.LabTestSerology;
import workspace.dogemMatmid.Core.models.MadaReport;

import java.util.Collection;
import java.util.Date;
import java.util.List;

public class LabTestProvider {

    SqlProvider sqlProvider;

    public LabTestProvider(SqlProvider sqlProvider)
    {
        this.sqlProvider = sqlProvider;
    }

    public Collection<LabTest> getLabTestsBetweenTimes(Date start, Date end) {
        Session session = SqlProvider.sessionFactory.openSession();
        Query query = session.getNamedQuery( "LabTest.BetweenTimes");
        query.setDate( 0, start );
        query.setDate(1, end);
        return (List<LabTest>) query.list();
    }
}
