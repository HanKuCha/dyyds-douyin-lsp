package yyds;

import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲈᛸᲇᛲ implements Runnable {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ long ᛴᛱᛲᛵ;
    public final /* synthetic */ boolean ᛸᛳᛱᛷ;
    public final /* synthetic */ Class ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(115);
    }

    public /* synthetic */ ᲈᛸᲇᛲ(long j, Object obj, Class cls, boolean z) {
        this.ᛴᛱᛲᛵ = j;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = cls;
        this.ᛸᛳᛱᛷ = z;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
