package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲈᛲᲈ {
    public final ArrayList ᛶᛴᛵᲁ;
    public WeakReference ᛸᛲᛵᲁ;
    public float ᲇᛲᛲᛳ;
    public boolean ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(155);
    }

    public ᛷᲈᛲᲈ(ArrayList arrayList) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1150703887716352L);
        this.ᛶᛴᛵᲁ = arrayList;
        this.ᲈᛵᲇᛶ = false;
        this.ᲇᛲᛲᛳ = 1.0f;
        this.ᛸᛲᛵᲁ = null;
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
