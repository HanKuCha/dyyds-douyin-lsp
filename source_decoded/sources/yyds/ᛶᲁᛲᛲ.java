package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲁᛲᛲ implements Runnable {
    public final /* synthetic */ int ᛲᛲᛸᲈ;
    public final /* synthetic */ WeakReference ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᛲᛷ ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(203);
    }

    public ᛶᲁᛲᛲ(WeakReference weakReference, int i, ᛶᛲᛷ r3, ᛷᛷᛳᛸ r4) {
        this.ᛴᛱᛲᛵ = weakReference;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
