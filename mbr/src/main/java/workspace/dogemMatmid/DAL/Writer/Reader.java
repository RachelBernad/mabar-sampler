package workspace.dogemMatmid.DAL.Writer;

import workspace.dogemMatmid.Core.models.Data;

import java.util.ArrayList;

public abstract class Reader<T extends Data> implements Writable {
    protected ArrayList<T> data;

    public Reader(ArrayList<T> data) {
        this.data = data;
    }
}
