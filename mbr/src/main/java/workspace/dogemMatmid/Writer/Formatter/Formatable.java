package workspace.dogemMatmid.Writer.Formatter;

import workspace.dogemMatmid.Writer.Formatter.Formats.BaseFormat;

public interface Formatable<T extends BaseFormat> {
    public T format(Object[] data);
}
