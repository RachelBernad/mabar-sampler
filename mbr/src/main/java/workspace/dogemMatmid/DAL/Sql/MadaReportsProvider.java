package workspace.dogemMatmid.DAL.Sql;

import org.hibernate.Query;
import org.hibernate.Session;
import workspace.dogemMatmid.Core.models.MadaReport;

import java.util.Collection;
import java.util.Date;
import java.util.List;

public class MadaReportsProvider{

    SqlProvider sqlProvider;

    public MadaReportsProvider(SqlProvider sqlProvider)
    {
        this.sqlProvider = sqlProvider;
    }

    public Collection<MadaReport> getMadaReportsBetweenTimes(Date start, Date end) {
        Session session = SqlProvider.sessionFactory.openSession();
        Query query = session.getNamedQuery( "MadaReport.BetweenTimes");
        query.setDate( 0, start );
        query.setDate(1, end);
        return (List<MadaReport>) query.list();
    }
}
