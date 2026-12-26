package yyds;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛲᛶ implements Runnable {
    public final /* synthetic */ ᛸᛸᛶᲀ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛱᛲᛲᛶ(ᛸᛸᛶᲀ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛸᛸᛶᲀ r3 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r3.performHapticFeedback(0);
                break;
            case 1:
                r3.performHapticFeedback(3);
                break;
            case 2:
                r3.ᲇᛲᛲᛳ(1, new AccelerateDecelerateInterpolator());
                break;
            case 3:
                r3.ᲇᛲᛲᛳ(2, new AccelerateInterpolator(2.0f));
                break;
            case 4:
                r3.ᲇᛲᛲᛳ(3, new DecelerateInterpolator(2.0f));
                break;
            default:
                r3.ᲇᛲᛲᛳ(r3.ᛴᛱᛲᛵ, r3.ᛱᛸᛷᛸ);
                break;
        }
    }
}
