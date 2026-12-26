package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᲁᛷ {
    public final WeakReference ᛶᛴᛵᲁ;
    public final WeakReference ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(68);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᲁᲇᲁᛷ(WeakReference weakReference, WeakReference weakReference2) {
        this.ᛶᛴᛵᲁ = weakReference;
        this.ᲈᛵᲇᛶ = weakReference2;
    }
}
