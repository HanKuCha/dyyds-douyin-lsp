package yyds;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᛸᛶ extends AnimatorListenerAdapter {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲇᛲᛲᛳ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(100);
    }

    public /* synthetic */ ᛷᲇᛸᛶ(Object obj, Object obj2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛲᛲᛳ = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final native void onAnimationEnd(Animator animator);
}
