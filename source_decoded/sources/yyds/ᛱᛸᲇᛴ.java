package yyds;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᲇᛴ implements Runnable {
    public final /* synthetic */ ᛳᲁᛶᛳ ᛲᛲᛸᲈ;
    public final /* synthetic */ int ᛴᛱᛲᛵ;

    public ᛱᛸᲇᛴ(ᛳᲁᛶᛳ r1, int i) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᛴᛱᛲᛵ = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ᛸᛸᛶᲀ r2;
        byte b;
        ᛳᲁᛶᛳ r0 = this.ᛲᛲᛸᲈ;
        ᛵᲀᛲᲀ r1 = r0.ᛸᛳᛱᛷ;
        int i = this.ᛴᛱᛲᛵ;
        r1.ᛷᲀᛴᛱ = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (r0.ᛸᛲᛵᲁ != null) {
            int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
            byte b2 = 0;
            if (i2 == 0) {
                ᛸᛸᛶᲀ r11 = r0.ᛸᛲᛵᲁ;
                if (r11.ᛴᛱᛲᛵ == 0) {
                    return;
                }
                r11.ᛶᲈᛸ = false;
                r11.ᛸᛴᲈᛳ = (byte) 0;
                r11.ᛳᲈᲁᛲ = 0;
                r11.ᛲᲀᛳᛶ = 0;
                r11.ᛴᛱᛲᛵ = (byte) 0;
                ᛲᲈᛳᲈ r3 = r11.ᛸᛳᛱᛷ;
                if (r3 != null) {
                    r3.ᛸᛲᛵᲁ = false;
                }
                ᛲᲈᛳᲈ r4 = r11.ᲀᛵᛵᲁ;
                if (r4 != null) {
                    r4.ᛸᛲᛵᲁ = false;
                }
                r11.ᛵᛷᛶ = false;
                r11.ᲈᛵᲇᛶ();
                return;
            }
            byte b3 = 1;
            if (i2 == 1) {
                ᛸᛸᛶᲀ r5 = r0.ᛸᛲᛵᲁ;
                byte b4 = r5.ᛴᛱᛲᛵ;
                if (b4 != 1) {
                    if (b4 == 4) {
                        r5.ᛸᛲᛵᲁ(1.0f);
                        r5.ᲇᛵᲀᛷ = new ᛱᛲᛲᛶ(r5, (byte) 2);
                    } else {
                        r5.ᲇᛲᛲᛳ(1, new AccelerateDecelerateInterpolator());
                    }
                }
            } else if (i2 == 2) {
                ᛸᛸᛶᲀ r6 = r0.ᛸᛲᛵᲁ;
                byte b5 = r6.ᛴᛱᛲᛵ;
                if (b5 != 2) {
                    if (b5 == 4) {
                        r6.ᛸᛲᛵᲁ(1.0f);
                        r6.ᲇᛵᲀᛷ = new ᛱᛲᛲᛶ(r6, (byte) 3);
                    } else {
                        r6.ᲇᛲᛲᛳ(2, new AccelerateInterpolator(2.0f));
                    }
                }
            } else if (i2 == 3 && (b = (r2 = r0.ᛸᛲᛵᲁ).ᛴᛱᛲᛵ) != 3) {
                if (b == 4) {
                    r2.ᛸᛲᛵᲁ(1.0f);
                    r2.ᲇᛵᲀᛷ = new ᛱᛲᛲᛶ(r2, (byte) 4);
                } else {
                    r2.ᲇᛲᛲᛳ(3, new DecelerateInterpolator(2.0f));
                }
            }
            RelativeLayout relativeLayout = r0.ᲇᛲᛲᛳ;
            if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
                r0.ᛸᛲᛵᲁ.ᲀᲈᛳᲁ = new ᛱᲁᛵᲈ(this, b2);
                return;
            }
            new ᛶᛷᛵᛴ((byte) 3).ᛴᛱᛲᛵ(r1);
            r0.ᲇᛲᛲᛳ();
            long j = r1.ᛵᛸᛵᛴ;
            if (j > 0) {
                ᛱᛴᲀᲁ.ᛵᛸᛵᛴ(j, new ᛱᲁᛵᲈ(this, b3));
            }
        }
    }
}
