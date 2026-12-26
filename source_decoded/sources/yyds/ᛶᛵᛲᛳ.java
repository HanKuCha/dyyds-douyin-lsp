package yyds;

import android.app.Activity;
import android.widget.ScrollView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᛲᛳ extends ScrollView {
    public final int ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(146);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final native void onMeasure(int i, int i2);

    public ᛶᛵᛲᛳ(Activity activity, int i) {
        super(activity);
        this.ᛴᛱᛲᛵ = i;
    }
}
