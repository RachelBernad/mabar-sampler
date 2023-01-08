package workspace.dogemMatmid.DAL.Writer.db;

import workspace.dogemMatmid.Core.models.Data;

import java.util.ArrayList;

public abstract class LabResultsDbWriter<T extends Data> extends DBWriter<T> {

    public LabResultsDbWriter(ArrayList<T> data, String dbName) {
        super(data, dbName);
    }
}
