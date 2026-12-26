package yyds;

import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛱᲀᛲ {
    public final long ᛲᛲᛸᲈ;
    public final boolean ᛴᛱᛲᛵ;
    public final int ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(135);
    }

    public ᛸᛱᲀᛲ(int i, String str, String str2, String str3, boolean z, boolean z2, long j) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = str2;
        this.ᛸᛲᛵᲁ = str3;
        this.ᲇᛸᛵᛶ = z;
        this.ᛴᛱᛲᛵ = z2;
        this.ᛲᛲᛸᲈ = j;
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
