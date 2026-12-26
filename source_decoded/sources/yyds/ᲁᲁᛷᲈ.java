package yyds;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.view.Gravity;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲁᛷᲈ implements ComponentCallbacks {
    public WeakReference ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ᛷᛷᲈᛸ r1;
        ᛲᛸᲀᲁ r3;
        ᛷᛷᲈᛸ r9;
        ᛲᛸᲀᲁ r13;
        ᛲᛸᲀᲁ r12;
        int i = this.ᛴᛱᛲᛵ;
        int i2 = configuration.orientation;
        if (i != i2) {
            this.ᛴᛱᛲᛵ = i2;
            WeakReference weakReference = this.ᛲᛲᛸᲈ;
            if (weakReference == null || (r1 = (ᛷᛷᲈᛸ) weakReference.get()) == null) {
                return;
            }
            int i3 = this.ᛴᛱᛲᛵ;
            if (r1.ᛴᛱᛲᛵ) {
                final ᛴᲀᲁᛴ r4 = r1.ᛸᛳᛱᛷ;
                if (r4 != null && (r3 = r4.ᛲᛲᛸᲈ) != null && (r9 = r4.ᛴᛱᛲᛵ) != null) {
                    WindowManager.LayoutParams layoutParams = r9.ᲇᛸᛵᛶ;
                    int i4 = r4.ᲀᛵᛵᲁ;
                    int i5 = r4.ᛷᲈᛸᲀ;
                    int i6 = r4.ᲁᲈᛳᛸ;
                    int i7 = r4.ᛶᛲᲁᲀ;
                    int width = (r9 == null || (r12 = r9.ᲇᛲᛲᛳ) == null) ? 0 : r12.getWidth();
                    ᛷᛷᲈᛸ r14 = r4.ᛴᛱᛲᛵ;
                    int height = (r14 == null || (r13 = r14.ᲇᛲᛲᛳ) == null) ? 0 : r13.getHeight();
                    int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.gravity, r3.getLayoutDirection());
                    int i8 = layoutParams.x;
                    int i9 = layoutParams.y;
                    int i10 = absoluteGravity & 7;
                    if (i10 != 3) {
                        i8 = i10 == 5 ? (i4 - i6) - i8 : i8 + (((i4 - i6) - width) / 2);
                    }
                    int i11 = absoluteGravity & 112;
                    if (i11 != 48) {
                        i9 = i11 == 80 ? (i5 - i7) - i9 : i9 + (((i5 - i7) - height) / 2);
                    }
                    final float f = ᛴᲀᲁᛴ.ᛶᛴᛵᲁ(i8, Math.max(i4 - width, 0));
                    final float f2 = ᛴᲀᲁᛴ.ᛶᛴᛵᲁ(i9, Math.max(i5 - height, 0));
                    final int i12 = width;
                    final int i13 = height;
                    r9.ᲇᛸᛵᛶ(100L, new Runnable() { // from class: yyds.ᲈᛷᲀᛵ
                        @Override // java.lang.Runnable
                        public final void run() {
                            ᛴᲀᲁᛴ r0 = r4;
                            r0.ᛴᛱᛲᛵ();
                            r0.ᲇᛸᛵᛶ();
                            int i14 = r0.ᲀᛵᛵᲁ;
                            int i15 = r0.ᛷᲈᛸᲀ;
                            int i16 = i14 - i12;
                            int i17 = i15 - i13;
                            int i18 = i16 <= 0 ? 0 : (int) (i16 * f);
                            int i19 = i17 <= 0 ? 0 : (int) (i17 * f2);
                            int iMax = Math.max(0, Math.min(i18, i16));
                            int iMax2 = Math.max(0, Math.min(i19, i17));
                            ᛷᛷᲈᛸ r2 = r0.ᛴᛱᛲᛵ;
                            if (r2 != null) {
                                WindowManager.LayoutParams layoutParams2 = r2.ᲇᛸᛵᛶ;
                                if (layoutParams2.gravity == 51 && layoutParams2.x == iMax && layoutParams2.y == iMax2) {
                                    return;
                                }
                                layoutParams2.x = iMax;
                                layoutParams2.y = iMax2;
                                layoutParams2.gravity = 51;
                                r2.ᲁᲈᛳᛸ();
                            }
                        }
                    });
                }
                r1.ᲇᛸᛵᛶ(110L, new ᲁᲁᛸᛳ(r1, i3, (byte) 3));
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
