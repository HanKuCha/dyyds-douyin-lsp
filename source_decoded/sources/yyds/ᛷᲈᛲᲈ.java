package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲈᛲᲈ {
    public final ArrayList ᛶᛴᛵᲁ;
    public boolean ᲈᛵᲇᛶ = false;
    public float ᲇᛲᛲᛳ = 1.0f;
    public WeakReference ᛸᛲᛵᲁ = null;

    static {
        NativeUtil.classesInit0(155);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛷᲈᛲᲈ(ArrayList arrayList) {
        this.ᛶᛴᛵᲁ = arrayList;
    }
}
