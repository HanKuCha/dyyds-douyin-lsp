package yyds;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲁᲁᲈ extends AnimatorListenerAdapter {
    public boolean ᛶᛴᛵᲁ = false;
    public final /* synthetic */ ᲀᲈᛱᲇ ᲈᛵᲇᛶ;

    public ᛷᲁᲁᲈ(ᲀᲈᛱᲇ r1) {
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.ᛶᛴᛵᲁ = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.ᛶᛴᛵᲁ) {
            this.ᛶᛴᛵᲁ = false;
            return;
        }
        ᲀᲈᛱᲇ r2 = this.ᲈᛵᲇᛶ;
        if (((Float) r2.ᛳᲈᲁᛲ.getAnimatedValue()).floatValue() == 0.0f) {
            r2.ᛲᲀᛳᛶ = (byte) 0;
            r2.ᲀᛵᛵᲁ(0);
        } else {
            r2.ᛲᲀᛳᛶ = (byte) 2;
            r2.ᲁᛵᲀᛵ.invalidate();
        }
    }
}
