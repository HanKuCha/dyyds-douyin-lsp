package yyds;

import com.android.NativeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛱᲇᛶ {
    public final boolean ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public final Object ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final Aweme ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(211);
    }

    public ᛷᛱᲇᛶ(Object obj, Aweme aweme, Object obj2, String str, int i, int i2, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1145571401797632L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1145614351470592L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1145640121274368L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1145687365914624L);
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = aweme;
        this.ᲇᛲᛲᛳ = obj2;
        this.ᛸᛲᛵᲁ = str;
        this.ᲇᛸᛵᛶ = i;
        this.ᛴᛱᛲᛵ = i2;
        this.ᛲᛲᛸᲈ = z;
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
