package workspace.dogemMatmid.Core.Formatter;

import workspace.dogemMatmid.Core.Formatter.Formats.BaseFormat;

public interface Formatable<T extends BaseFormat> {
    public T format(Object[] data);
}
