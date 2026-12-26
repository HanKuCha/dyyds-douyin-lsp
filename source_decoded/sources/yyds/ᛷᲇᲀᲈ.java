package yyds;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᲀᲈ implements ᲈᲁᛶ {
    public final ᛶᛵᲁᛶ ᛶᛴᛵᲁ;
    public final ᲇᛱᛳᛶ ᲈᛵᲇᛶ;

    public ᛷᲇᲀᲈ(ᛴᛶᛲᲀ r4, ᛶᛵᲁᛶ r5) {
        ᲇᛱᛳᛶ r6 = ᛲᲇᲇᛵ.ᛶᛴᛵᲁ;
        ᛶᲈᛴᛵ r0 = ᛶᛲᲁᛴ.ᛶᛴᛵᲁ;
        ᛶᛴᛴᲇ r1 = ᛳᛴᲈᛶ.ᛶᛴᛵᲁ;
        r0.getClass();
        ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r0, r1).ᲇᲀᛴᛸ(ᛲᛲᲈᛶ.ᛴᛱᛲᛵ).ᲇᲀᛴᛸ(new ᛸᛶᲇᲇ(null)));
        new ᛲᛸᛲᲈ((byte) 10);
        this.ᛶᛴᛵᲁ = r5;
        this.ᲈᛵᲇᛶ = r6;
        new ᛸᛲᲁᲀ(this, (byte) 14);
    }

    public final ᛱᛲᛳ ᛶᛴᛵᲁ(ᛵᛳᛲᛱ r8) {
        Typeface typefaceCreate;
        Object objRemove;
        ᲇᛱᛳᛶ r7 = this.ᲈᛵᲇᛶ;
        synchronized (((ᲁᛷᛱᲀ) r7.ᛲᛲᛸᲈ)) {
            ᛱᛲᛳ r1 = (ᛱᛲᛳ) ((ᛵᛳᛲᛵ) r7.ᲁᲈᲁᛶ).ᲈᛵᲇᛶ(r8);
            ᛱᛲᛳ r2 = null;
            if (r1 != null) {
                if (r1.ᛲᛲᛸᲈ) {
                    return r1;
                }
                ᛵᛳᛲᛵ r3 = (ᛵᛳᛲᛵ) r7.ᲁᲈᲁᛶ;
                synchronized (r3.ᲇᛲᛲᛳ) {
                    objRemove = r3.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ.remove(r8);
                    if (objRemove != null) {
                        r3.ᛸᛲᛵᲁ--;
                    }
                }
                if (objRemove != null) {
                    r3.ᛶᛴᛵᲁ(r8, objRemove, null);
                }
            }
            try {
                ᛸᛵᛶᛳ r0 = r8.ᛶᛴᛵᲁ;
                if (r0 == null || (r0 instanceof ᛸᛵᛶᛳ)) {
                    ᛷᛲᲀᛸ r4 = r8.ᲈᛵᲇᛶ;
                    int i = r8.ᲇᛲᛲᛳ;
                    if (i == 0 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4, ᛷᛲᲀᛸ.ᲁᲈᲁᛶ)) {
                        typefaceCreate = Typeface.DEFAULT;
                    } else {
                        typefaceCreate = Typeface.create(Typeface.DEFAULT, r4.ᛴᛱᛲᛵ, i == 1);
                    }
                    r2 = new ᛱᛲᛳ(typefaceCreate);
                }
                if (r2 == null) {
                    throw new IllegalStateException("Could not load font");
                }
                synchronized (((ᲁᛷᛱᲀ) r7.ᛲᛲᛸᲈ)) {
                    if (((ᛵᛳᛲᛵ) r7.ᲁᲈᲁᛶ).ᲈᛵᲇᛶ(r8) == null && r2.ᛲᛲᛸᲈ) {
                        ((ᛵᛳᛲᛵ) r7.ᲁᲈᲁᛶ).ᲇᛲᛲᛳ(r8, r2);
                    }
                }
                return r2;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }

    public final ᛱᛲᛳ ᲈᛵᲇᛶ(ᛸᛵᛶᛳ r4, ᛷᛲᲀᛸ r5, int i, int i2) {
        int i3 = this.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
        if (i3 != 0 && i3 != Integer.MAX_VALUE) {
            r5 = new ᛷᛲᲀᛸ(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(r5.ᛴᛱᛲᛵ + i3, 1, 1000));
        }
        return ᛶᛴᛵᲁ(new ᛵᛳᛲᛱ(r4, r5, i, i2));
    }
}
