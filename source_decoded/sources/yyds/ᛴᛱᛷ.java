package yyds;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛴᛱᛷ extends ᛱᛲᛱᛴ {
    public Rect[][] ᛲᛲᛸᲈ;
    public Rect[][] ᛴᛱᛲᛵ;
    public ᛱᛵᲁᲇ ᛸᛲᛵᲁ;
    public final WindowInsets ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;

    public ᛴᛱᛷ(ᲀᲇᲈᲇ r2, WindowInsets windowInsets) {
        super(r2);
        this.ᛸᛲᛵᲁ = null;
        this.ᛴᛱᛲᛵ = new Rect[10][];
        this.ᛲᛲᛸᲈ = new Rect[10][];
        this.ᲇᛲᛲᛳ = windowInsets;
    }

    public static boolean ᛲᲀᛳᛶ(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    private Rect[] ᛳᲈᲁᛲ(ᛱᛵᲁᲇ r6) {
        ArrayList arrayList = new ArrayList();
        int i = r6.ᛶᛴᛵᲁ;
        int i2 = r6.ᛸᛲᛵᲁ;
        int i3 = r6.ᲇᛲᛲᛳ;
        int i4 = r6.ᲈᛵᲇᛶ;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, r6.ᛶᛴᛵᲁ, 0));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, 0, i4));
        }
        if (i3 != 0) {
            arrayList.add(new Rect(0 - i3, 0, 0, 0));
        }
        if (i2 != 0) {
            arrayList.add(new Rect(0, 0 - i2, 0, 0));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private ᛲᲁᲇ ᛶᛱᛳᛸ(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.ᲇᲈᛱᛵ()) {
            return ᛲᲁᲇ.ᛶᛴᛵᲁ(point.x, point.y, true, 0, 0, 0, 0);
        }
        ᲀᛶᲈᛴ r1 = ᲁᛲᲇᛳ.ᲁᲈᛳᛸ(display, 0);
        ᲀᛶᲈᛴ r2 = ᲁᛲᲇᛳ.ᲁᲈᛳᛸ(display, 1);
        ᲀᛶᲈᛴ r3 = ᲁᛲᲇᛳ.ᲁᲈᛳᛸ(display, 2);
        ᲀᛶᲈᛴ r12 = ᲁᛲᲇᛳ.ᲁᲈᛳᛸ(display, 3);
        return ᛲᲁᲇ.ᛶᛴᛵᲁ(point.x, point.y, false, r1 != null ? r1.ᲈᛵᲇᛶ : 0, r2 != null ? r2.ᲈᛵᲇᛶ : 0, r3 != null ? r3.ᲈᛵᲇᛶ : 0, r12 != null ? r12.ᲈᛵᲇᛶ : 0);
    }

    private static List<Rect> ᲇᲈᛷᲈ(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[ᛱᛶᲀᲁ.ᲈᛶᛱᛳ(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public List<Rect> ᛴᛱᛲᛵ(int i) {
        return ᲇᲈᛷᲈ(this.ᛲᛲᛸᲈ, i);
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public void ᛵᲇᛴᲇ(int i) {
        this.ᲇᛸᛵᛶ = i;
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public void ᛶᛲᲁᲀ() {
        for (int i = 1; i <= 512; i <<= 1) {
            int i2 = ᛱᛶᲀᲁ.ᲈᛶᛱᛳ(i);
            this.ᛴᛱᛲᛵ[i2] = ᛳᲈᲁᛲ(ᲁᲈᲁᛶ(i));
            if (i != 8) {
                this.ᛲᛲᛸᲈ[i2] = ᛳᲈᲁᛲ(ᛸᛳᛱᛷ(i));
            }
        }
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public final ᛱᛵᲁᲇ ᛷᲈᛸᲀ() {
        ᛱᛵᲁᲇ r0 = this.ᛸᛲᛵᲁ;
        if (r0 != null) {
            return r0;
        }
        WindowInsets windowInsets = this.ᲇᛲᛲᛳ;
        ᛱᛵᲁᲇ r1 = ᛱᛵᲁᲇ.ᛶᛴᛵᲁ(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.ᛸᛲᛵᲁ = r1;
        return r1;
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public abstract ᛱᛵᲁᲇ ᛸᛳᛱᛷ(int i);

    @Override // yyds.ᛱᛲᛱᛴ
    public void ᛸᛳᛶᲁ(ᛲᲁᲇ r1) {
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public void ᛸᛴᲈᛳ(Rect[][] rectArr) {
        this.ᛴᛱᛲᛵ = (Rect[][]) rectArr.clone();
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public void ᲁᛵᲀᛵ(ᛱᛵᲁᲇ[] r1) {
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public void ᲁᲈᛳᛸ(View view) {
        ᛶᛱᛳᛸ(view);
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public abstract ᛱᛵᲁᲇ ᲁᲈᲁᛶ(int i);

    @Override // yyds.ᛱᛲᛱᛴ
    public List<Rect> ᲇᛸᛵᛶ(int i) {
        return ᲇᲈᛷᲈ(this.ᛴᛱᛲᛵ, i);
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public boolean ᲇᲈᛱᛵ() {
        return this.ᲇᛲᛲᛳ.isRound();
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public void ᲈᛴᛱᲇ(Rect[][] rectArr) {
        this.ᛲᛲᛸᲈ = (Rect[][]) rectArr.clone();
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public void ᲈᛶᛱᛳ(ᲀᲇᲈᲇ r1) {
    }
}
