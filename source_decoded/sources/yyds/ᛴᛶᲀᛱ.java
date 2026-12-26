package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛶᲀᛱ {
    public final WeakReference ᛶᛴᛵᲁ;
    public float ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(231);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛴᛶᲀᛱ(WeakReference weakReference, float f) {
        this.ᛶᛴᛵᲁ = weakReference;
        this.ᲈᛵᲇᛶ = f;
    }
}
