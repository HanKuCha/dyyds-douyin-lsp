package yyds;

import android.animation.ValueAnimator;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛲᛵᲀ implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛳᛱᛶᛸ ᲈᛵᲇᛶ;

    public /* synthetic */ ᲀᛲᛵᲀ(ᛳᛱᛶᛸ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.ᛶᛴᛵᲁ;
        ᛳᛱᛶᛸ r1 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛳᲁᛶᛳ) r1.ᲈᛵᲇᛶ).ᲈᛵᲇᛶ.ᛸᛲᛵᲁ(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout = ((ᛳᲁᛶᛳ) r1.ᲈᛵᲇᛶ).ᲈᛵᲇᛶ;
                if (dialogXBaseRelativeLayout != null) {
                    dialogXBaseRelativeLayout.ᛸᛲᛵᲁ(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                break;
        }
    }
}
