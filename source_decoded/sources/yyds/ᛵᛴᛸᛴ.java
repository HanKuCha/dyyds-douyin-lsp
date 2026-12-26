package yyds;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛴᛸᛴ {
    public int ᛶᛴᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public ᛵᛴᛸᛴ(ᛵᛷᲇᛶ r2) {
        this.ᛶᛴᛵᲁ = Integer.MIN_VALUE;
        this.ᲇᛲᛲᛳ = new Rect();
        this.ᲈᛵᲇᛶ = r2;
    }

    public static ᛵᛴᛸᛴ ᲈᛵᲇᛶ(ᛵᛷᲇᛶ r1, int i) {
        if (i == 0) {
            return new ᛴᲁᲀᛴ(r1, (byte) 0);
        }
        byte b = 1;
        if (i == 1) {
            return new ᛴᲁᲀᛴ(r1, b);
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("invalid orientation");
        return null;
    }

    public abstract int ᛲᛲᛸᲈ(View view);

    public abstract int ᛲᛴᲁᛷ(View view);

    public abstract int ᛴᛱᛲᛵ(View view);

    public abstract void ᛵᛷᛶ(int i);

    public void ᛵᲇᛴᲇ(ᛶᲇᛳᲈ r1) {
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public abstract int ᛶᛲᲁᲀ();

    public void ᛶᛴᛵᲁ(ᛶᲇᛳᲈ r1) {
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public abstract int ᛷᲈᛸᲀ();

    public abstract int ᛸᛲᛵᲁ(View view);

    public abstract int ᛸᛳᛱᛷ();

    public void ᛸᛳᛶᲁ() {
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public ᛷᛲᲈᛲ ᛸᛴᲈᛳ(ᛶᲇᛳᲈ r1) {
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public abstract int ᲀᛵᛵᲁ();

    public abstract int ᲁᛱᲇᛳ();

    public void ᲁᛵᲀᛵ(ᛶᲇᛳᲈ r1) {
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public abstract int ᲁᲈᛳᛸ();

    public abstract int ᲁᲈᲁᛶ();

    public void ᲇᛲᛲᛳ(ᛶᲇᛳᲈ r1) {
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public abstract int ᲇᛸᛵᛶ(View view);

    public abstract int ᲇᲈᛱᛵ(View view);

    public void ᲈᛶᛱᛳ() {
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public ᛵᛴᛸᛴ(String str, int i, String str2) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = str2;
    }
}
