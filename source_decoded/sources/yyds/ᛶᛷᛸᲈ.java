package yyds;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛷᛸᲈ extends AnimatorListenerAdapter {
    public final /* synthetic */ ᛸᲇᲀᛲ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛳᛵᲁᲈ ᛶᛴᛵᲁ;
    public final /* synthetic */ int ᛸᛲᛵᲁ;
    public final /* synthetic */ View ᲇᛲᛲᛳ;
    public final /* synthetic */ ViewPropertyAnimator ᲇᛸᛵᛶ;
    public final /* synthetic */ int ᲈᛵᲇᛶ;

    public ᛶᛷᛸᲈ(ᛸᲇᲀᛲ r1, ᛳᛵᲁᲈ r2, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛶᛴᛵᲁ = r2;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = view;
        this.ᛸᛲᛵᲁ = i2;
        this.ᲇᛸᛵᛶ = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.ᲈᛵᲇᛶ;
        View view = this.ᲇᛲᛲᛳ;
        if (i != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.ᛸᛲᛵᲁ != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.ᲇᛸᛵᛶ.setListener(null);
        ᛸᲇᲀᛲ r2 = this.ᛴᛱᛲᛵ;
        ᛳᛵᲁᲈ r1 = this.ᛶᛴᛵᲁ;
        r2.ᲇᛲᛲᛳ(r1);
        r2.ᲇᲈᛱᛵ.remove(r1);
        r2.ᛸᛳᛱᛷ();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.ᛴᛱᛲᛵ.getClass();
    }
}
