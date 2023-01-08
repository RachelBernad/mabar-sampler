package workspace.dogemMatmid.DAL.Reader;

import workspace.dogemMatmid.Core.models.Data;

import java.util.ArrayList;

public interface Readable<T extends Data> {
    public ArrayList<T> read();
}
