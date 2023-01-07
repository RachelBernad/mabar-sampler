package workspace.dogemMatmid.Reader;

import workspace.dogemMatmid.DataStructures.Data;

import java.util.ArrayList;

public interface Readable<T extends Data> {
    public ArrayList<T> read();
}
