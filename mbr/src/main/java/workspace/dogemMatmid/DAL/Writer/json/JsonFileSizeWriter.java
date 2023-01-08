package workspace.dogemMatmid.DAL.Writer.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import workspace.dogemMatmid.Core.Formatter.Formats.BaseFormat;
import workspace.dogemMatmid.Core.Formatter.Formats.JsonFormat;
import workspace.dogemMatmid.DAL.Writer.FileWriter.SizeFileWriter;

import java.util.ArrayList;

public class JsonFileSizeWriter extends SizeFileWriter {
    private static final String fileType = ".json";

    public JsonFileSizeWriter(ArrayList data, String writeTo, double sizeInMb) {
        super(data, writeTo, new ObjectMapper(), fileType, sizeInMb);
    }

    @Override
    public BaseFormat formatData(Object[] data) {
        return new JsonFormat(data);
    }
}
