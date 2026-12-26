package yyds;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛱ implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᲁᛱ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                ᲀᲈᛱᲇ r1 = (ᲀᲈᛱᲇ) obj;
                r1.ᲇᛲᛲᛳ.setAlpha(iFloatValue);
                r1.ᛸᛲᛵᲁ.setAlpha(iFloatValue);
                r1.ᲁᛵᲀᛵ.invalidate();
                break;
            case 1:
                ((ᛲᲀᛶᲇ) obj).ᛶᛲᲁᲀ = valueAnimator.getAnimatedFraction();
                break;
            default:
                ᛸᛸᛶᲀ r2 = (ᛸᛸᛶᲀ) obj;
                r2.ᲇᲀᛴᛸ = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r2.invalidate();
                break;
        }
    }
}
