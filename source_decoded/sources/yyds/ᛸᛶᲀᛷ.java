package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛶᲀᛷ {
    public final WeakReference ᛶᛴᛵᲁ;
    public Float ᲈᛵᲇᛶ = null;
    public boolean ᲇᛲᛲᛳ = false;

    static {
        NativeUtil.classesInit0(158);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛸᛶᲀᛷ(WeakReference weakReference) {
        this.ᛶᛴᛵᲁ = weakReference;
    }
}
