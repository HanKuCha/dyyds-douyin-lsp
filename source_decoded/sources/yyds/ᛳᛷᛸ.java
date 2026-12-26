package yyds;

import android.view.View;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᛷᛸ implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(172);
    }

    public /* synthetic */ ᛳᛷᛸ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final native void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8);
}
