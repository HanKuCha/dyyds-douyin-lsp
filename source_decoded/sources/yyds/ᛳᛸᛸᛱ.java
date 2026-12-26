package yyds;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.android.NativeUtil;
import com.bytedance.im.core.model.Message;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᛸᛸᛱ implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float ᛲᛲᛸᲈ;
    public final /* synthetic */ float ᛴᛱᛲᛵ;
    public final /* synthetic */ ᲀᛳᛲᛴ ᛶᛴᛵᲁ;
    public final /* synthetic */ ᲈᲁᛴᲈ ᛸᛲᛵᲁ;
    public final /* synthetic */ Message ᲇᛲᛲᛳ;
    public final /* synthetic */ Rect ᲇᛸᛵᛶ;
    public final /* synthetic */ View ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(190);
    }

    public /* synthetic */ ᛳᛸᛸᛱ(ᲀᛳᛲᛴ r1, View view, Message message, ᲈᲁᛴᲈ r4, Rect rect, float f, float f2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = view;
        this.ᲇᛲᛲᛳ = message;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = rect;
        this.ᛴᛱᛲᛵ = f;
        this.ᛲᛲᛸᲈ = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final native void onAnimationUpdate(ValueAnimator valueAnimator);
}
