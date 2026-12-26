package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛳᛳ {
    public final String ᛶᛴᛵᲁ;
    public final WeakReference ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(275);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛲᛳᛳ(String str, WeakReference weakReference) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = weakReference;
    }
}
