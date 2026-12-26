package yyds;

import android.app.Activity;
import android.view.View;
import android.view.WindowInsets;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᛲᛲᛲ implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ ᲇᛶᛱ ᛶᛴᛵᲁ;
    public final /* synthetic */ Activity ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(167);
    }

    public /* synthetic */ ᛶᛲᛲᛲ(ᲇᛶᛱ r1, Activity activity) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = activity;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final native WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets);
}
