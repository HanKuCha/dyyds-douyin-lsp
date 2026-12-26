package yyds;

import android.view.View;
import com.android.NativeUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᲁᛳᛲ implements View.OnLayoutChangeListener {
    public final /* synthetic */ ᛷᛲᲁᛶ ᛶᛴᛵᲁ;
    public final /* synthetic */ String ᲇᛲᛲᛳ;
    public final /* synthetic */ AtomicBoolean ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(61);
    }

    public /* synthetic */ ᛸᲁᛳᛲ(ᛷᛲᲁᛶ r1, AtomicBoolean atomicBoolean, String str) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = atomicBoolean;
        this.ᲇᛲᛲᛳ = str;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final native void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8);
}
