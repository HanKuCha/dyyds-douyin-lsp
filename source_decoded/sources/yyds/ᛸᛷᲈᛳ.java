package yyds;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᲈᛳ implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ View ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(60);
    }

    public ᛸᛷᲈᛳ(ViewGroup viewGroup, String str) {
        this.ᛲᛲᛸᲈ = viewGroup;
        this.ᲁᲈᲁᛶ = str;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final native void onGlobalLayout();

    public ᛸᛷᲈᛳ(ᛷᲈᛵᛲ r2, View view) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = view;
    }
}
