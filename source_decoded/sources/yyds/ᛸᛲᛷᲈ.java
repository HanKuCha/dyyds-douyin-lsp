package yyds;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛸᛲᛷᲈ {
    public final ᲇᛸᛸᲇ ᛲᛲᛸᲈ;
    public int ᛲᛴᲁᛷ;
    public View ᛴᛱᛲᛵ;
    public boolean ᛶᛲᲁᲀ;
    public int ᛶᛴᛵᲁ = -1;
    public PointF ᛷᲈᛸᲀ;
    public boolean ᛸᛲᛵᲁ;
    public final LinearInterpolator ᛸᛳᛱᛷ;
    public final DecelerateInterpolator ᲀᛵᛵᲁ;
    public float ᲁᛱᲇᛳ;
    public final DisplayMetrics ᲁᲈᛳᛸ;
    public boolean ᲁᲈᲁᛶ;
    public ᛵᛷᲇᛶ ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public int ᲇᲈᛱᛵ;
    public ᛶᲇᛸᛵ ᲈᛵᲇᛶ;

    public ᛸᛲᛷᲈ(Context context) {
        ᲇᛸᛸᲇ r1 = new ᲇᛸᛸᲇ();
        r1.ᛸᛲᛵᲁ = -1;
        r1.ᛴᛱᛲᛵ = false;
        r1.ᛲᛲᛸᲈ = 0;
        r1.ᛶᛴᛵᲁ = 0;
        r1.ᲈᛵᲇᛶ = 0;
        r1.ᲇᛲᛲᛳ = Integer.MIN_VALUE;
        r1.ᲇᛸᛵᛶ = null;
        this.ᛲᛲᛸᲈ = r1;
        this.ᛸᛳᛱᛷ = new LinearInterpolator();
        this.ᲀᛵᛵᲁ = new DecelerateInterpolator();
        this.ᛶᛲᲁᲀ = false;
        this.ᛲᛴᲁᛷ = 0;
        this.ᲇᲈᛱᛵ = 0;
        this.ᲁᲈᛳᛸ = context.getResources().getDisplayMetrics();
    }

    public static int ᛶᛴᛵᲁ(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            return 0;
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public final void ᛲᛲᛸᲈ() {
        if (this.ᲇᛸᛵᛶ) {
            this.ᲇᛸᛵᛶ = false;
            this.ᲇᲈᛱᛵ = 0;
            this.ᛲᛴᲁᛷ = 0;
            this.ᛷᲈᛸᲀ = null;
            this.ᲈᛵᲇᛶ.ᛱᲀᛲᲀ.ᛶᛴᛵᲁ = -1;
            this.ᛴᛱᛲᛵ = null;
            this.ᛶᛴᛵᲁ = -1;
            this.ᛸᛲᛵᲁ = false;
            ᛵᛷᲇᛶ r0 = this.ᲇᛲᛲᛳ;
            if (r0.ᲇᛸᛵᛶ == this) {
                r0.ᲇᛸᛵᛶ = null;
            }
            this.ᲇᛲᛲᛳ = null;
            this.ᲈᛵᲇᛶ = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public void ᛴᛱᛲᛵ(View view, ᲇᛸᛸᲇ r12) {
        int i;
        int i2;
        PointF pointF = this.ᛷᲈᛸᲀ;
        int i3 = -1;
        int i4 = 0;
        if (pointF != null) {
            float f = pointF.x;
            if (f != 0.0f) {
                i = f > 0.0f ? 1 : -1;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        ᛵᛷᲇᛶ r5 = this.ᲇᛲᛲᛳ;
        if (r5 == null || !r5.ᛸᛲᛵᲁ()) {
            i2 = 0;
        } else {
            ᲈᲁᲀᲀ r6 = (ᲈᲁᲀᲀ) view.getLayoutParams();
            i2 = ᛶᛴᛵᲁ(ᛵᛷᲇᛶ.ᛳᲈᲁᛲ(view) - ((ViewGroup.MarginLayoutParams) r6).leftMargin, ᛵᛷᲇᛶ.ᲁᛵᛵᛶ(view) + ((ViewGroup.MarginLayoutParams) r6).rightMargin, r5.ᲀᲈᛳᲁ(), r5.ᲁᛱᲇᛳ - r5.ᛶᲈᛸ(), i);
        }
        PointF pointF2 = this.ᛷᲈᛸᲀ;
        if (pointF2 != null) {
            float f2 = pointF2.y;
            if (f2 == 0.0f) {
                i3 = 0;
            } else if (f2 > 0.0f) {
                i3 = 1;
            }
        } else {
            i3 = 0;
        }
        ᛵᛷᲇᛶ r4 = this.ᲇᛲᛲᛳ;
        if (r4 != null && r4.ᲇᛸᛵᛶ()) {
            ᲈᲁᲀᲀ r3 = (ᲈᲁᲀᲀ) view.getLayoutParams();
            i4 = ᛶᛴᛵᲁ(ᛵᛷᲇᛶ.ᲇᲀᛴᛸ(view) - ((ViewGroup.MarginLayoutParams) r3).topMargin, ᛵᛷᲇᛶ.ᲇᲈᛷᲈ(view) + ((ViewGroup.MarginLayoutParams) r3).bottomMargin, r4.ᛵᛸᛵᛴ(), r4.ᛲᛴᲁᛷ - r4.ᲇᛵᲀᛷ(), i3);
        }
        int iCeil = (int) Math.ceil(((double) ᲇᛲᛲᛳ((int) Math.sqrt((i4 * i4) + (i2 * i2)))) / 0.3356d);
        if (iCeil > 0) {
            r12.ᛶᛴᛵᲁ = -i2;
            r12.ᲈᛵᲇᛶ = -i4;
            r12.ᲇᛲᛲᛳ = iCeil;
            r12.ᲇᛸᛵᛶ = this.ᲀᛵᛵᲁ;
            r12.ᛴᛱᛲᛵ = true;
        }
    }

    public final PointF ᛸᛲᛵᲁ(int i) {
        Object obj = this.ᲇᛲᛲᛳ;
        if (obj instanceof ᛷᛱᛴᛲ) {
            return ((ᛷᛱᛴᛲ) obj).ᛶᛴᛵᲁ(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + ᛷᛱᛴᛲ.class.getCanonicalName());
        return null;
    }

    public int ᲇᛲᛲᛳ(int i) {
        float fAbs = Math.abs(i);
        if (!this.ᛶᛲᲁᲀ) {
            this.ᲁᛱᲇᛳ = ᲈᛵᲇᛶ(this.ᲁᲈᛳᛸ);
            this.ᛶᛲᲁᲀ = true;
        }
        return (int) Math.ceil(fAbs * this.ᲁᛱᲇᛳ);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    public final void ᲇᛸᛵᛶ(int i, int i2) {
        PointF pointF;
        ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
        if (this.ᛶᛴᛵᲁ == -1 || r0 == null) {
            ᛲᛲᛸᲈ();
        }
        if (this.ᛸᛲᛵᲁ && this.ᛴᛱᛲᛵ == null && this.ᲇᛲᛲᛳ != null && (pointF = ᛸᛲᛵᲁ(this.ᛶᛴᛵᲁ)) != null) {
            float f = pointF.x;
            if (f != 0.0f || pointF.y != 0.0f) {
                r0.ᛲᛲᛱᲀ((int) Math.signum(f), (int) Math.signum(pointF.y), null);
            }
        }
        this.ᛸᛲᛵᲁ = false;
        View view = this.ᛴᛱᛲᛵ;
        ᲇᛸᛸᲇ r6 = this.ᛲᛲᛸᲈ;
        if (view != null) {
            this.ᲈᛵᲇᛶ.getClass();
            ᛳᛵᲁᲈ r5 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
            if ((r5 != null ? r5.ᛸᛲᛵᲁ() : -1) == this.ᛶᛴᛵᲁ) {
                View view2 = this.ᛴᛱᛲᛵ;
                ᲈᛱᲁᛵ r3 = r0.ᛱᲀᛲᲀ;
                ᛴᛱᛲᛵ(view2, r6);
                r6.ᛶᛴᛵᲁ(r0);
                ᛲᛲᛸᲈ();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.ᛴᛱᛲᛵ = null;
            }
        }
        if (this.ᲇᛸᛵᛶ) {
            ᲈᛱᲁᛵ r2 = r0.ᛱᲀᛲᲀ;
            if (this.ᲈᛵᲇᛶ.ᲁᛵᲀᛵ.ᛸᛴᲈᛳ() == 0) {
                ᛲᛲᛸᲈ();
            } else {
                int i3 = this.ᛲᛴᲁᛷ;
                int i4 = i3 - i;
                if (i3 * i4 <= 0) {
                    i4 = 0;
                }
                this.ᛲᛴᲁᛷ = i4;
                int i5 = this.ᲇᲈᛱᛵ;
                int i6 = i5 - i2;
                if (i5 * i6 <= 0) {
                    i6 = 0;
                }
                this.ᲇᲈᛱᛵ = i6;
                if (i4 == 0 && i6 == 0) {
                    PointF pointF2 = ᛸᛲᛵᲁ(this.ᛶᛴᛵᲁ);
                    if (pointF2 != null) {
                        float f2 = pointF2.x;
                        if (f2 == 0.0f && pointF2.y == 0.0f) {
                            r6.ᛸᛲᛵᲁ = this.ᛶᛴᛵᲁ;
                            ᛲᛲᛸᲈ();
                        } else {
                            float f3 = pointF2.y;
                            float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
                            float f4 = pointF2.x / fSqrt;
                            pointF2.x = f4;
                            float f5 = pointF2.y / fSqrt;
                            pointF2.y = f5;
                            this.ᛷᲈᛸᲀ = pointF2;
                            this.ᛲᛴᲁᛷ = (int) (f4 * 10000.0f);
                            this.ᲇᲈᛱᛵ = (int) (f5 * 10000.0f);
                            int i7 = ᲇᛲᛲᛳ(10000);
                            int i8 = (int) (this.ᛲᛴᲁᛷ * 1.2f);
                            int i9 = (int) (this.ᲇᲈᛱᛵ * 1.2f);
                            r6.ᛶᛴᛵᲁ = i8;
                            r6.ᲈᛵᲇᛶ = i9;
                            r6.ᲇᛲᛲᛳ = (int) (i7 * 1.2f);
                            r6.ᲇᛸᛵᛶ = this.ᛸᛳᛱᛷ;
                            r6.ᛴᛱᛲᛵ = true;
                        }
                    } else {
                        r6.ᛸᛲᛵᲁ = this.ᛶᛴᛵᲁ;
                        ᛲᛲᛸᲈ();
                    }
                }
            }
            boolean z = r6.ᛸᛲᛵᲁ >= 0;
            r6.ᛶᛴᛵᲁ(r0);
            if (z && this.ᲇᛸᛵᛶ) {
                this.ᛸᛲᛵᲁ = true;
                r0.ᛲᛲᛱᲀ.ᲈᛵᲇᛶ();
            }
        }
    }

    public float ᲈᛵᲇᛶ(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }
}
