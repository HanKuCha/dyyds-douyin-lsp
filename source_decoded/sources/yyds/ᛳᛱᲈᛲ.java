package yyds;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛱᲈᛲ implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛳᛱᛶᛸ ᲈᛵᲇᛶ;

    public /* synthetic */ ᛳᛱᲈᛲ(ᛳᛱᛶᛸ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.ᛶᛴᛵᲁ;
        ᛳᛱᛶᛸ r1 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲇᲇᛶᲀ) r1.ᲈᛵᲇᛶ).ᲈᛵᲇᛶ.ᛸᛲᛵᲁ(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ((ᲇᲇᛶᲀ) r1.ᲈᛵᲇᛶ).ᲈᛵᲇᛶ.ᛸᛲᛵᲁ(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
