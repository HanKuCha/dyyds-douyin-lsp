package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛶᲀᛱ {
    public final WeakReference ᛶᛴᛵᲁ;
    public float ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(231);
    }

    public ᛴᛶᲀᛱ(WeakReference weakReference, float f) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-999658477850624L);
        this.ᛶᛴᛵᲁ = weakReference;
        this.ᲈᛵᲇᛶ = f;
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
