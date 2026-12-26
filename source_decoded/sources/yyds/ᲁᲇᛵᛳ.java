package yyds;

import android.view.ViewTreeObserver;
import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᲇᛵᛳ implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ᲈᛷᛵᲁ ᛲᛲᛸᲈ;
    public final /* synthetic */ WeakReference ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(46);
    }

    public /* synthetic */ ᲁᲇᛵᛳ(WeakReference weakReference, ᲈᛷᛵᲁ r2) {
        this.ᛴᛱᛲᛵ = weakReference;
        this.ᛲᛲᛸᲈ = r2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final native boolean onPreDraw();
}
