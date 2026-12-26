package yyds;

import android.animation.ValueAnimator;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛵᛷᛲᲈ implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ᛱᲀᛱᛳ ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛵᛷᛱᛵ ᲇᛲᛲᛳ;
    public final /* synthetic */ ValueAnimator ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(165);
    }

    public /* synthetic */ ᛵᛷᛲᲈ(ᛱᲀᛱᛳ r1, ValueAnimator valueAnimator, ᛵᛷᛱᛵ r3) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = valueAnimator;
        this.ᲇᛲᛲᛳ = r3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final native void onAnimationUpdate(ValueAnimator valueAnimator);
}
