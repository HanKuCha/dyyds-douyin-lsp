package yyds;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲀᛶᲇ implements Animator.AnimatorListener {
    public final ValueAnimator ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛳᛵᲁᲈ ᛲᛴᲁᛷ;
    public final byte ᛴᛱᛲᛵ;
    public float ᛶᛲᲁᲀ;
    public final float ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public float ᛸᛳᛱᛷ;
    public float ᲀᛵᛵᲁ;
    public final /* synthetic */ int ᲁᛱᲇᛳ;
    public boolean ᲁᲈᲁᛶ;
    public final float ᲇᛲᛲᛳ;
    public final ᛳᛵᲁᲈ ᲇᛸᛵᛶ;
    public final /* synthetic */ ᲇᛷᛱᛴ ᲇᲈᛱᛵ;
    public final float ᲈᛵᲇᛶ;
    public boolean ᛷᲈᛸᲀ = false;
    public boolean ᲁᲈᛳᛸ = false;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛲᲀᛶᲇ(ᲇᛷᛱᛴ r1, ᛳᛵᲁᲈ r2, int i, float f, float f2, float f3, float f4, int i2, ᛳᛵᲁᲈ r9) {
        this.ᲇᲈᛱᛵ = r1;
        this.ᲁᛱᲇᛳ = i2;
        this.ᛲᛴᲁᛷ = r9;
        this.ᛴᛱᛲᛵ = i;
        this.ᲇᛸᛵᛶ = r2;
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = f3;
        this.ᛸᛲᛵᲁ = f4;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.ᛲᛲᛸᲈ = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ᲁᛱ(this, (byte) 1));
        valueAnimatorOfFloat.setTarget(r2.ᛶᛴᛵᲁ);
        valueAnimatorOfFloat.addListener(this);
        this.ᛶᛲᲁᲀ = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.ᛶᛲᲁᲀ = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ᛶᛴᛵᲁ(animator);
        if (this.ᛷᲈᛸᲀ) {
            return;
        }
        int i = this.ᲁᛱᲇᛳ;
        ᛳᛵᲁᲈ r0 = this.ᛲᛴᲁᛷ;
        ᲇᛷᛱᛴ r1 = this.ᲇᲈᛱᛵ;
        if (i <= 0) {
            r1.ᛶᛲᲁᲀ.ᛶᛴᛵᲁ(r1.ᛸᛳᛶᲁ, r0);
        } else {
            r1.ᛶᛴᛵᲁ.add(r0.ᛶᛴᛵᲁ);
            this.ᲁᲈᲁᛶ = true;
            if (i > 0) {
                r1.ᛸᛳᛶᲁ.post(new ᛲᲀᛱᲁ(r1, this, i));
            }
        }
        View view = r1.ᲈᛴᛱᲇ;
        View view2 = r0.ᛶᛴᛵᲁ;
        if (view == view2 && view2 == view) {
            r1.ᲈᛴᛱᲇ = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    public final void ᛶᛴᛵᲁ(Animator animator) {
        if (!this.ᲁᲈᛳᛸ) {
            this.ᲇᛸᛵᛶ.ᛲᛴᲁᛷ(true);
        }
        this.ᲁᲈᛳᛸ = true;
    }
}
