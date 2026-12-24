package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class ᲇᲁᛴᛵ {
    public final WeakReference ᛶᛴᛵᲁ;
    public float ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(129);
    }

    public ᲇᲁᛴᛵ(WeakReference weakReference, float f) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-963692421713920L);
        this.ᛶᛴᛵᲁ = weakReference;
        this.ᲈᛵᲇᛶ = f;
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
