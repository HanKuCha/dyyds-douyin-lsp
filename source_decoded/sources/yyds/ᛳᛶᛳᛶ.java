package yyds;

import android.view.View;
import android.view.ViewGroup;
import com.android.app.CustomConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᛳᛶ {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public final CustomConstraintLayout ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public final /* synthetic */ CustomConstraintLayout ᲁᲈᲁᛶ;
    public int ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public ᛳᛶᛳᛶ(CustomConstraintLayout customConstraintLayout, CustomConstraintLayout customConstraintLayout2) {
        this.ᲁᲈᲁᛶ = customConstraintLayout;
        this.ᛶᛴᛵᲁ = customConstraintLayout2;
    }

    public static boolean ᛶᛴᛵᲁ(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
        }
        return false;
    }

    public final void ᲈᛵᲇᛶ(ᛷᛶᲈᛲ r18, ᛵᲇᛵᛷ r19) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        int iMax2;
        int i;
        boolean z;
        int baseline;
        int i2;
        ᲀᲁᛷᲁ r3 = r18.ᛷᲀᛴᛱ;
        ᲀᲁᛷᲁ r4 = r18.ᛵᛸᛵᛴ;
        if (r18.ᲇᛴᲈᲈ == 8) {
            r19.ᲇᛸᛵᛶ = 0;
            r19.ᛴᛱᛲᛵ = 0;
            r19.ᛲᛲᛸᲈ = 0;
            return;
        }
        if (r18.ᛸᛲᲁᲀ != null) {
            int i3 = r19.ᛶᛴᛵᲁ;
            int i4 = r19.ᲈᛵᲇᛶ;
            int i5 = r19.ᲇᛲᛲᛳ;
            int i6 = r19.ᛸᛲᛵᲁ;
            int i7 = this.ᲈᛵᲇᛶ + this.ᲇᛲᛲᛳ;
            int i8 = this.ᛸᛲᛵᲁ;
            View view = r18.ᛸᲀᲇᛲ;
            int i9 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i3);
            if (i9 == 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
            } else if (i9 == 1) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.ᛴᛱᛲᛵ, i8, -2);
            } else if (i9 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.ᛴᛱᛲᛵ, i8, -2);
                boolean z2 = r18.ᛸᛳᛶᲁ == 1;
                byte b = r19.ᲀᛵᛵᲁ;
                if (b == 1 || b == 2) {
                    boolean z3 = view.getMeasuredHeight() == r18.ᛸᛳᛱᛷ();
                    if (r19.ᲀᛵᛵᲁ == 2 || !z2 || ((z2 && z3) || r18.ᲇᲈᛷᲈ())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(r18.ᛲᛴᲁᛷ(), 1073741824);
                    }
                }
            } else if (i9 != 3) {
                iMakeMeasureSpec = 0;
            } else {
                int i10 = this.ᛴᛱᛲᛵ;
                int i11 = r4 != null ? r4.ᛲᛲᛸᲈ : 0;
                if (r3 != null) {
                    i11 += r3.ᛲᛲᛸᲈ;
                }
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i8 + i11, -1);
            }
            int i12 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i4);
            if (i12 == 0) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
            } else if (i12 == 1) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.ᛲᛲᛸᲈ, i7, -2);
            } else if (i12 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.ᛲᛲᛸᲈ, i7, -2);
                boolean z4 = r18.ᲁᛵᲀᛵ == 1;
                byte b2 = r19.ᲀᛵᛵᲁ;
                if (b2 == 1 || b2 == 2) {
                    boolean z5 = view.getMeasuredWidth() == r18.ᛲᛴᲁᛷ();
                    if (r19.ᲀᛵᛵᲁ == 2 || !z4 || ((z4 && z5) || r18.ᛳᲈᲁᛲ())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(r18.ᛸᛳᛱᛷ(), 1073741824);
                    }
                }
            } else if (i12 != 3) {
                iMakeMeasureSpec2 = 0;
            } else {
                int i13 = this.ᛲᛲᛸᲈ;
                int i14 = r4 != null ? r18.ᲁᛱᲀᲈ.ᛲᛲᛸᲈ : 0;
                if (r3 != null) {
                    i14 += r18.ᛵᛱᛲᛴ.ᛲᛲᛸᲈ;
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i13, i7 + i14, -1);
            }
            ᛱᛳᲁᲇ r5 = r18.ᛸᛲᲁᲀ;
            CustomConstraintLayout customConstraintLayout = this.ᲁᲈᲁᛶ;
            if (r5 != null && ᛸᛴᛷᛷ.ᲀᛵᛵᲁ(customConstraintLayout.ᲁᛱᲇᛳ, 256) && view.getMeasuredWidth() == r18.ᛲᛴᲁᛷ() && view.getMeasuredWidth() < r5.ᛲᛴᲁᛷ() && view.getMeasuredHeight() == r18.ᛸᛳᛱᛷ() && view.getMeasuredHeight() < r5.ᛸᛳᛱᛷ() && view.getBaseline() == r18.ᛲᲁᛷᛶ && !r18.ᛶᛱᛳᛸ() && ᛶᛴᛵᲁ(r18.ᲀᲈᛳᲁ, iMakeMeasureSpec, r18.ᛲᛴᲁᛷ()) && ᛶᛴᛵᲁ(r18.ᛶᲈᛸ, iMakeMeasureSpec2, r18.ᛸᛳᛱᛷ())) {
                r19.ᲇᛸᛵᛶ = r18.ᛲᛴᲁᛷ();
                r19.ᛴᛱᛲᛵ = r18.ᛸᛳᛱᛷ();
                r19.ᛲᛲᛸᲈ = r18.ᛲᲁᛷᛶ;
                return;
            }
            boolean z6 = i3 == 3;
            boolean z7 = i4 == 3;
            boolean z8 = i4 == 4 || i4 == 1;
            boolean z9 = i3 == 4 || i3 == 1;
            boolean z10 = z6 && r18.ᛳᛱᲈᛳ > 0.0f;
            boolean z11 = z7 && r18.ᛳᛱᲈᛳ > 0.0f;
            if (view == null) {
                return;
            }
            ᛶᛵᲁᲀ r13 = (ᛶᛵᲁᲀ) view.getLayoutParams();
            byte b3 = r19.ᲀᛵᛵᲁ;
            if (b3 != 1 && b3 != 2 && z6 && r18.ᛸᛳᛶᲁ == 0 && z7 && r18.ᲁᛵᲀᛵ == 0) {
                i2 = -1;
                z = false;
                baseline = 0;
                iMax2 = 0;
                iMax = 0;
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                r18.ᲀᲈᛳᲁ = iMakeMeasureSpec;
                r18.ᛶᲈᛸ = iMakeMeasureSpec2;
                r18.ᛲᛲᛸᲈ = false;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                int baseline2 = view.getBaseline();
                int i15 = r18.ᛵᲇᛴᲇ;
                iMax = i15 > 0 ? Math.max(i15, measuredWidth) : measuredWidth;
                int i16 = r18.ᛸᛴᲈᛳ;
                if (i16 > 0) {
                    iMax = Math.min(i16, iMax);
                }
                int i17 = r18.ᛶᛱᛳᛸ;
                iMax2 = i17 > 0 ? Math.max(i17, measuredHeight) : measuredHeight;
                int i18 = iMakeMeasureSpec2;
                int i19 = r18.ᲇᲈᛷᲈ;
                if (i19 > 0) {
                    iMax2 = Math.min(i19, iMax2);
                }
                if (!ᛸᛴᛷᛷ.ᲀᛵᛵᲁ(customConstraintLayout.ᲁᛱᲇᛳ, 1)) {
                    if (z10 && z8) {
                        iMax = (int) ((iMax2 * r18.ᛳᛱᲈᛳ) + 0.5f);
                    } else if (z11 && z9) {
                        iMax2 = (int) ((iMax / r18.ᛳᛱᲈᛳ) + 0.5f);
                    }
                }
                if (measuredWidth != iMax) {
                    i = 1073741824;
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                } else if (measuredHeight != iMax2) {
                    i = 1073741824;
                } else {
                    baseline = baseline2;
                    i2 = -1;
                    z = false;
                }
                int iMakeMeasureSpec3 = measuredHeight != iMax2 ? View.MeasureSpec.makeMeasureSpec(iMax2, i) : i18;
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                r18.ᲀᲈᛳᲁ = iMakeMeasureSpec;
                r18.ᛶᲈᛸ = iMakeMeasureSpec3;
                z = false;
                r18.ᛲᛲᛸᲈ = false;
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = measuredWidth2;
                iMax2 = measuredHeight2;
                i2 = -1;
            }
            boolean z12 = baseline != i2 ? true : z;
            r19.ᛸᛳᛱᛷ = (iMax == r19.ᲇᛲᛲᛳ && iMax2 == r19.ᛸᛲᛵᲁ) ? z : true;
            boolean z13 = r13.ᲈᛴᛸᲀ ? true : z12;
            if (z13 && baseline != -1 && r18.ᛲᲁᛷᛶ != baseline) {
                r19.ᛸᛳᛱᛷ = true;
            }
            r19.ᲇᛸᛵᛶ = iMax;
            r19.ᛴᛱᛲᛵ = iMax2;
            r19.ᲁᲈᲁᛶ = z13;
            r19.ᛲᛲᛸᲈ = baseline;
        }
    }
}
