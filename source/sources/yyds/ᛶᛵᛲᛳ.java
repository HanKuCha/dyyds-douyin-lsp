package yyds;

import android.app.Activity;
import android.widget.ScrollView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛵᛲᛳ extends ScrollView {
    public final int ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(146);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛵᛲᛳ(Activity activity, int i) {
        super(activity);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1068816041250816L);
        this.ᛴᛱᛲᛵ = i;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final native void onMeasure(int i, int i2);
}
