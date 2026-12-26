package yyds;

import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛱᛸ {
    public final Object ᛶᛴᛵᲁ;
    public final boolean ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(207);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛱᲁᛱᛸ(Object obj, String str, int i, boolean z) {
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = z;
    }
}
