package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class ᛲᛳᛳ {
    public final String ᛶᛴᛵᲁ;
    public final WeakReference ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(275);
    }

    public ᛲᛳᛳ(String str, WeakReference weakReference) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027270822596608L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027309477302272L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = weakReference;
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
