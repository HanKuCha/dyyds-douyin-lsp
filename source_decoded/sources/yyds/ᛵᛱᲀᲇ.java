package yyds;

import com.android.NativeUtil;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᲀᲇ {
    public final Object ᛶᛴᛵᲁ;
    public final ᛳᲇᲈᛲ ᛸᛲᛵᲁ;
    public final ConcurrentHashMap ᲇᛲᛲᛳ = new ConcurrentHashMap();
    public final ᛳᛵᛴ ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(205);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛵᛱᲀᲇ(Object obj, ᛳᛵᛴ r4) {
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = r4;
        this.ᛸᛲᛵᲁ = new ᛳᲇᲈᛲ(r4.ᛶᛴᛵᲁ, (byte) 3);
    }
}
