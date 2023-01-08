package workspace.dogemMatmid.Core;

import workspace.dogemMatmid.Core.models.LabTest;
import workspace.dogemMatmid.Core.models.MadaReport;
import workspace.dogemMatmid.DAL.Sql.LabTestProvider;
import workspace.dogemMatmid.DAL.Sql.MadaReportsProvider;
import workspace.dogemMatmid.DAL.Sql.SqlProvider;
import workspace.dogemMatmid.DAL.Writer.elastic.ElasticWriter;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class PipelineManager {

    protected ElasticWriter elasticWriter;
    LabTestProvider labTestProvider;
    MadaReportsProvider madaReportsProvider;

    public PipelineManager(){
    }

    public void Build()
    {
        //elasticWriter = New Elastic
        SqlProvider sqlProvider = new SqlProvider();
        this.labTestProvider = new LabTestProvider(sqlProvider);
        this.madaReportsProvider = new MadaReportsProvider(sqlProvider);
    }

    public void Run(String cancellationToken)
    {
        final Timer timer = new Timer();
// Note that timer has been declared final, to allow use in anon. class below
        timer.schedule( new TimerTask()
                        {
                            @Override
                            public void run() {
                                Instant now = Instant.now();
                                List<MadaReport> madaReportList = (List<MadaReport>) madaReportsProvider.getMadaReportsBetweenTimes(
                                        Date.from(now.minus(10, ChronoUnit.MINUTES)),
                                        Date.from(now)
                                );
                                List<LabTest> labTest = (List<LabTest>) labTestProvider.getLabTestsBetweenTimes(
                                        Date.from(now.minus(10, ChronoUnit.MINUTES)),
                                        Date.from(now)
                                );

                                // elastic
                            }



                        }, 1000 * 10 * 60, 1000 * 10 * 60
        );
    }

}
