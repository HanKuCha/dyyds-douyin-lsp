package yyds;

import android.view.View;
import com.android.NativeUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᛱᲈ implements View.OnAttachStateChangeListener {
    public final /* synthetic */ AtomicBoolean ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛷᛲᲁᛶ ᛴᛱᛲᛵ;
    public final /* synthetic */ String ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(6);
    }

    public ᛸᛷᛱᲈ(ᛷᛲᲁᛶ r1, AtomicBoolean atomicBoolean, String str) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = atomicBoolean;
        this.ᲁᲈᲁᛶ = str;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final native void onViewAttachedToWindow(View view);

    @Override // android.view.View.OnAttachStateChangeListener
    public final native void onViewDetachedFromWindow(View view);
}
