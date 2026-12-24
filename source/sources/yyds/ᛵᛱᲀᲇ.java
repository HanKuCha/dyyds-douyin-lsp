package yyds;

import com.android.NativeUtil;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛱᲀᲇ {
    public final Object ᛶᛴᛵᲁ;
    public final ᛳᲇᲈᛲ ᛸᛲᛵᲁ;
    public final ConcurrentHashMap ᲇᛲᛲᛳ;
    public final ᛳᛵᛴ ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(205);
    }

    public ᛵᛱᲀᲇ(Object obj, ᛳᛵᛴ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1198661492543488L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1198691557314560L);
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = new ConcurrentHashMap();
        this.ᛸᛲᛵᲁ = new ᛳᲇᲈᛲ(r4.ᛶᛴᛵᲁ, (byte) 3);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
