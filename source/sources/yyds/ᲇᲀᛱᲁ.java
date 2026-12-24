package yyds;

import android.view.View;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᲇᲀᛱᲁ {
    public static final ᛱᲁᛲᲇ ᛲᛲᛸᲈ = new ᛱᲁᛲᲇ((byte) 0);
    public static final ᛱᲁᛲᲇ ᲁᲈᲁᛶ = new ᛱᲁᛲᲇ((byte) 1);
    public int ᛴᛱᛲᛵ;

    public ᲇᲀᛱᲁ() {
        this.ᛴᛱᛲᛵ = -1;
    }

    public static void ᛴᛱᛲᛵ(ᛶᲇᛸᛵ r6, ᛳᛵᲁᲈ r7, float f, float f2, boolean z) {
        View view = r7.ᛶᛴᛵᲁ;
        if (z && view.getTag(1711866550) == null) {
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            Float fValueOf = Float.valueOf(view.getElevation());
            int childCount = r6.getChildCount();
            float f3 = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = r6.getChildAt(i);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    float elevation = childAt.getElevation();
                    if (elevation > f3) {
                        f3 = elevation;
                    }
                }
            }
            view.setElevation(f3 + 1.0f);
            view.setTag(1711866550, fValueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    public static int ᛸᛲᛵᲁ(int i, int i2) {
        int i3 = i & 789516;
        if (i3 == 0) {
            return i;
        }
        int i4 = i & (~i3);
        if (i2 != 0) {
            int i5 = i3 << 1;
            i4 |= (-789517) & i5;
            i3 = i5 & 789516;
        }
        return i4 | (i3 << 2);
    }

    public static int ᲈᛵᲇᛶ(int i, int i2) {
        int i3 = i & 3158064;
        if (i3 == 0) {
            return i;
        }
        int i4 = i & (~i3);
        if (i2 != 0) {
            int i5 = i3 >> 1;
            i4 |= (-3158065) & i5;
            i3 = i5 & 3158064;
        }
        return i4 | (i3 >> 2);
    }

    public void ᛲᛲᛸᲈ(ᛵᛵᛳᲁ r1) {
    }

    public void ᛶᛲᲁᲀ() {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-360575934140416L);
    }

    public void ᛶᛴᛵᲁ(ᛶᲇᛸᛵ r2, ᛳᛵᲁᲈ r3) {
        View view = r3.ᛶᛴᛵᲁ;
        Object tag = view.getTag(1711866550);
        if (tag instanceof Float) {
            float fFloatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            view.setElevation(fFloatValue);
        }
        view.setTag(1711866550, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public void ᛷᲈᛸᲀ(ᛳᛵᲁᲈ r1, int i) {
    }

    public void ᛸᛳᛱᛷ() {
    }

    public abstract ᲀᲇᲈᲇ ᲀᛵᛵᲁ(ᲀᲇᲈᲇ r1, List list);

    public ᲁᛱᛸᛱ ᲁᲈᛳᛸ(ᛵᛵᛳᲁ r1, ᲁᛱᛸᛱ r2) {
        return r2;
    }

    public abstract boolean ᲁᲈᲁᛶ(ᛶᲇᛸᛵ r1, ᛳᛵᲁᲈ r2, ᛳᛵᲁᲈ r3);

    public final int ᲇᛸᛵᛶ(ᛶᲇᛸᛵ r4, int i, int i2, long j) {
        int dimensionPixelSize = this.ᛴᛱᛲᛵ;
        if (dimensionPixelSize == -1) {
            dimensionPixelSize = r4.getResources().getDimensionPixelSize(1711734942);
            this.ᛴᛱᛲᛵ = dimensionPixelSize;
        }
        int interpolation = (int) (ᛲᛲᛸᲈ.getInterpolation(j <= 2000 ? j / 2000.0f : 1.0f) * ((int) (ᲁᲈᲁᛶ.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)) * ((int) Math.signum(i2)) * dimensionPixelSize)));
        if (interpolation == 0) {
            return i2 > 0 ? 1 : -1;
        }
        return interpolation;
    }

    public ᲇᲀᛱᲁ(int i) {
        this.ᛴᛱᛲᛵ = i;
    }
}
