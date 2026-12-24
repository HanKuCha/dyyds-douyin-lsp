package yyds;

import com.android.NativeUtil;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲀᛳᛱᛴ implements ᲀᛲᛷᛴ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(284);
    }

    public /* synthetic */ ᲀᛳᛱᛴ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    public static /* synthetic */ void ᲈᛵᲇᛶ(Object obj, Object obj2, long j, Object obj3) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(j);
        sb.append(obj3);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Override // yyds.ᲀᛲᛷᛴ
    public final native void ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r1);
}
