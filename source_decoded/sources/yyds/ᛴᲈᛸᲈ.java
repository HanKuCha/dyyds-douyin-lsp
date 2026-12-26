package yyds;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲈᛸᲈ extends AnimatorListenerAdapter {
    public final /* synthetic */ byte ᛶᛴᛵᲁ = 1;
    public final /* synthetic */ ViewPropertyAnimator ᛸᛲᛵᲁ;
    public final /* synthetic */ View ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛸᲇᲀᛲ ᲇᛸᛵᛶ;
    public final /* synthetic */ ᛳᛵᲁᲈ ᲈᛵᲇᛶ;

    public ᛴᲈᛸᲈ(ᛸᲇᲀᛲ r2, ᛳᛵᲁᲈ r3, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.ᲇᛸᛵᛶ = r2;
        this.ᲈᛵᲇᛶ = r3;
        this.ᛸᛲᛵᲁ = viewPropertyAnimator;
        this.ᲇᛲᛲᛳ = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.ᛶᛴᛵᲁ) {
            case 1:
                this.ᲇᛲᛲᛳ.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.ᛶᛴᛵᲁ;
        ᛳᛵᲁᲈ r0 = this.ᲈᛵᲇᛶ;
        ᛸᲇᲀᛲ r1 = this.ᲇᛸᛵᛶ;
        ViewPropertyAnimator viewPropertyAnimator = this.ᛸᛲᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                viewPropertyAnimator.setListener(null);
                this.ᲇᛲᛲᛳ.setAlpha(1.0f);
                r1.ᲇᛲᛲᛳ(r0);
                r1.ᛵᛷᛶ.remove(r0);
                r1.ᛸᛳᛱᛷ();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                r1.ᲇᛲᛲᛳ(r0);
                r1.ᛲᛴᲁᛷ.remove(r0);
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

    public ᛴᲈᛸᲈ(ᛸᲇᲀᛲ r2, ᛳᛵᲁᲈ r3, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.ᲇᛸᛵᛶ = r2;
        this.ᲈᛵᲇᛶ = r3;
        this.ᲇᛲᛲᛳ = view;
        this.ᛸᛲᛵᲁ = viewPropertyAnimator;
    }
}
