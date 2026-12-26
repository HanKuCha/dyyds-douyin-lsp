package yyds;

import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᛳᛸ {
    public String ᛶᛴᛵᲁ;
    public long ᲇᛲᛲᛳ;
    public String ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(110);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛴᲀᛳᛸ(long j, String str, String str2) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = j;
    }

    public /* synthetic */ ᛴᲀᛳᛸ() {
        this(0L, "", "");
    }
}
