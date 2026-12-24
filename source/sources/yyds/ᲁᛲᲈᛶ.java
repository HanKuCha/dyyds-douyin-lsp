package yyds;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛲᲈᛶ extends AnimatorListenerAdapter {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public ᲁᛲᲈᛶ(ᛴᛸᛵᛶ r1, View view) {
        this.ᛶᛴᛵᲁ = (byte) 2;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.ᲁᛵᛵᛶ = null;
                actionBarOverlayLayout.ᲇᲈᛱᛵ = false;
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                ((ᛴᛸᛵᛶ) obj).ᲈᛵᲇᛶ();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.ᲁᛵᛵᛶ = null;
                actionBarOverlayLayout.ᲇᲈᛱᛵ = false;
                break;
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-956395272278016L);
                ᲈᲁᛴᲈ r4 = (ᲈᲁᛴᲈ) obj;
                if (r4.ᲈᛴᛱᲇ == animator) {
                    r4.ᲈᛴᛱᲇ = null;
                    r4.ᛵᲇᛴᲇ = 0.0f;
                    r4.ᛸᛴᲈᛳ = 1.0f;
                    r4.invalidateSelf();
                }
                break;
            default:
                ((ᛴᛸᛵᛶ) obj).ᛶᛴᛵᲁ();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.ᛶᛴᛵᲁ) {
            case 2:
                ((ᛴᛸᛵᛶ) this.ᲈᛵᲇᛶ).ᲇᛲᛲᛳ();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ ᲁᛲᲈᛶ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }
}
