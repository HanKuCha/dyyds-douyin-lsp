package yyds;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛸᲁ extends AnimatorListenerAdapter {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ View ᛸᛲᛵᲁ;
    public final /* synthetic */ ViewPropertyAnimator ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛸᲇᲀᛲ ᲇᛸᛵᛶ;
    public final /* synthetic */ ᲀᛶᛲᛶ ᲈᛵᲇᛶ;

    public /* synthetic */ ᛵᛸᛸᲁ(ᛸᲇᲀᛲ r1, ᲀᛶᛲᛶ r2, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲇᛸᛵᛶ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = viewPropertyAnimator;
        this.ᛸᛲᛵᲁ = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.ᛶᛴᛵᲁ;
        ᲀᛶᛲᛶ r0 = this.ᲈᛵᲇᛶ;
        ᛸᲇᲀᛲ r1 = this.ᲇᛸᛵᛶ;
        View view = this.ᛸᛲᛵᲁ;
        ViewPropertyAnimator viewPropertyAnimator = this.ᲇᛲᛲᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                r1.ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ);
                r1.ᛸᛳᛶᲁ.remove(r0.ᛶᛴᛵᲁ);
                r1.ᛸᛳᛱᛷ();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                r1.ᲇᛲᛲᛳ(r0.ᲈᛵᲇᛶ);
                r1.ᛸᛳᛶᲁ.remove(r0.ᲈᛵᲇᛶ);
                r1.ᛸᛳᛱᛷ();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                this.ᲇᛸᛵᛶ.getClass();
                break;
            default:
                this.ᲇᛸᛵᛶ.getClass();
                break;
        }
    }
}
