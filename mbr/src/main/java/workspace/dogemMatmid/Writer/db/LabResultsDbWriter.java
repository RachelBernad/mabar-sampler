package workspace.dogemMatmid.Writer.db;

import workspace.dogemMatmid.DataStructures.Data;

import java.util.ArrayList;
import java.util.Date;

public abstract class LabResultsDbWriter<T extends Data> extends DBWriter<T> {

    public LabResultsDbWriter(ArrayList<T> data, String dbName) {
        super(data, dbName);
    }
}
