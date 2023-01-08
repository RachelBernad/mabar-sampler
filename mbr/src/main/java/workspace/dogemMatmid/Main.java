package workspace.dogemMatmid;

import workspace.dogemMatmid.Core.PipelineManager;
import workspace.dogemMatmid.Core.models.LabTest;
import workspace.dogemMatmid.Core.models.PositivePerson;
import workspace.dogemMatmid.Core.models.MadaReport;
import workspace.dogemMatmid.Core.Mappers.PositiveCoronaBuilder;
import workspace.dogemMatmid.Core.Mappers.TransformLabTestsUtil;
import workspace.dogemMatmid.DAL.Reader.LabTestsCsvReader;
import workspace.dogemMatmid.DAL.Reader.ReportsCsvReader;
import workspace.dogemMatmid.Core.Formatter.LabTestXmlFormatter;
import workspace.dogemMatmid.DAL.Writer.json.JsonFileSizeWriter;
import workspace.dogemMatmid.DAL.Writer.xml.XmlNumberRecordsWriter;

import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
        PipelineManager pipelineManager = new PipelineManager();
        pipelineManager.Build();
        pipelineManager.Run(null);
    }
}
