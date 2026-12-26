package yyds;

import android.animation.ValueAnimator;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᛳᛵᛶ implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᲈᲁᛴᲈ ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(34);
    }

    public /* synthetic */ ᛳᛳᛵᛶ(ᲈᲁᛴᲈ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final native void onAnimationUpdate(ValueAnimator valueAnimator);
}
