package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛶᲀᛷ {
    public final WeakReference ᛶᛴᛵᲁ;
    public boolean ᲇᛲᛲᛳ;
    public Float ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(158);
    }

    public ᛸᛶᲀᛷ(WeakReference weakReference) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1036964563783680L);
        this.ᛶᛴᛵᲁ = weakReference;
        this.ᲈᛵᲇᛶ = null;
        this.ᲇᛲᛲᛳ = false;
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
