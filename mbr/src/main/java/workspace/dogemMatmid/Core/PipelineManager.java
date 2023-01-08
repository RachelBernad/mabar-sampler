package workspace.dogemMatmid.Core;

import workspace.dogemMatmid.Core.Mappers.PositiveCoronaBuilder;
import workspace.dogemMatmid.Core.models.LabTest;
import workspace.dogemMatmid.Core.models.MadaReport;
import workspace.dogemMatmid.Core.models.PositivePerson;
import workspace.dogemMatmid.DAL.Sql.LabTestProvider;
import workspace.dogemMatmid.DAL.Sql.MadaReportsProvider;
import workspace.dogemMatmid.DAL.Sql.SqlProvider;
import workspace.dogemMatmid.DAL.Writer.elastic.ElasticWriter;

import java.io.IOException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class PipelineManager {

    protected ElasticWriter elasticWriter;
    LabTestProvider labTestProvider;
    MadaReportsProvider madaReportsProvider;

    public PipelineManager() {
    }

    public void Build() {
        elasticWriter = new ElasticWriter();
        SqlProvider sqlProvider = new SqlProvider();
        this.labTestProvider = new LabTestProvider(sqlProvider);
        this.madaReportsProvider = new MadaReportsProvider(sqlProvider);
    }

    public void Run(String cancellationToken) {
        final Timer timer = new Timer();
// Note that timer has been declared final, to allow use in anon. class below
        timer.schedule(new TimerTask() {
                           @Override
                           public void run() {
                               Instant now = Instant.now();
                               ArrayList<MadaReport> madaReportList = (ArrayList<MadaReport>) madaReportsProvider.getMadaReportsBetweenTimes(
                                       Date.from(now.minus(10, ChronoUnit.MINUTES)),
                                       Date.from(now)
                               );
                               ArrayList<LabTest> labTest = (ArrayList<LabTest>) labTestProvider.getLabTestsBetweenTimes(
                                       Date.from(now.minus(10, ChronoUnit.MINUTES)),
                                       Date.from(now)
                               );

                               ArrayList<PositivePerson> positivePeople = new PositiveCoronaBuilder().build(labTest, madaReportList);

                               try {
                                   elasticWriter.write(positivePeople, "positive-people");
                                   elasticWriter.write(labTest, "lab-tests");
                               } catch (IOException e) {
                                   throw new RuntimeException(e);
                               }
                           }


                       }, 1000 * 10 * 60, 1000 * 10 * 60
        );
    }

}
