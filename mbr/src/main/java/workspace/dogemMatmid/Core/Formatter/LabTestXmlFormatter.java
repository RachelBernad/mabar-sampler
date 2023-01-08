package workspace.dogemMatmid.Core.Formatter;

import workspace.dogemMatmid.Core.Formatter.Formats.LabTestXmlFormat;

public class LabTestXmlFormatter extends Formatter<LabTestXmlFormat>{
    @Override
    public LabTestXmlFormat format(Object[] data) {
        return new LabTestXmlFormat(data);
    }
}
