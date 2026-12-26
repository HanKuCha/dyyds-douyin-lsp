package yyds;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲈᲇᲇ extends AnimatorListenerAdapter {
    public final /* synthetic */ ᲀᛳᛲᛴ ᛶᛴᛵᲁ;
    public final /* synthetic */ ᲈᲁᛴᲈ ᲇᛲᛲᛳ;
    public final /* synthetic */ View ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(194);
    }

    public ᛴᲈᲇᲇ(ᲀᛳᛲᛴ r1, View view, ᲈᲁᛴᲈ r3) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = view;
        this.ᲇᛲᛲᛳ = r3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final native void onAnimationEnd(Animator animator);
}
