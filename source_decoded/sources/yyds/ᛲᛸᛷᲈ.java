package yyds;

import android.view.View;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᛸᛷᲈ implements Runnable {
    public final /* synthetic */ float ᛲᛲᛸᲈ;
    public final /* synthetic */ View ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(118);
    }

    public /* synthetic */ ᛲᛸᛷᲈ(View view, float f) {
        this.ᛴᛱᛲᛵ = view;
        this.ᛲᛲᛸᲈ = f;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
