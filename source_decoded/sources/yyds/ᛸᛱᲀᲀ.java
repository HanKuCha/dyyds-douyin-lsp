package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᛱᲀᲀ {
    public static final /* synthetic */ long ᲈᛵᲇᛶ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᛸᛱᲀᲀ.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public ᲇᛴᛸᛲ[] ᛶᛴᛵᲁ;

    public final void ᛶᛴᛵᲁ(ᲇᛴᛸᛲ r7) {
        r7.ᛸᛲᛵᲁ((ᛸᲇᛱᛵ) this);
        ᲇᛴᛸᛲ[] r0 = this.ᛶᛴᛵᲁ;
        if (r0 == null) {
            r0 = new ᲇᛴᛸᛲ[4];
            this.ᛶᛴᛵᲁ = r0;
        } else if (ᲈᛵᲇᛶ() >= r0.length) {
            r0 = (ᲇᛴᛸᛲ[]) Arrays.copyOf(r0, ᲈᛵᲇᛶ() << 1);
            this.ᛶᛴᛵᲁ = r0;
        }
        int i = ᲈᛵᲇᛶ();
        ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.putIntVolatile(this, ᲈᛵᲇᛶ, i + 1);
        r0[i] = r7;
        r7.ᛲᛲᛸᲈ = i;
        while (i > 0) {
            Object[] objArr = this.ᛶᛴᛵᲁ;
            int i2 = (i - 1) / 2;
            if (objArr[i2].compareTo(objArr[i]) <= 0) {
                return;
            }
            ᛸᛲᛵᲁ(i, i2);
            i = i2;
        }
    }

    public final void ᛸᛲᛵᲁ(int i, int i2) {
        ᲇᛴᛸᛲ[] r2 = this.ᛶᛴᛵᲁ;
        ᲇᛴᛸᛲ r0 = r2[i2];
        ᲇᛴᛸᛲ r1 = r2[i];
        r2[i] = r0;
        r2[i2] = r1;
        r0.ᛲᛲᛸᲈ = i;
        r1.ᛲᛲᛸᲈ = i2;
    }

    public final ᲇᛴᛸᛲ ᲇᛲᛲᛳ(int i) {
        Object[] objArr = this.ᛶᛴᛵᲁ;
        ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.putIntVolatile(this, ᲈᛵᲇᛶ, ᲈᛵᲇᛶ() - 1);
        if (i < ᲈᛵᲇᛶ()) {
            ᛸᛲᛵᲁ(i, ᲈᛵᲇᛶ());
            int i2 = (i - 1) / 2;
            if (i > 0 && objArr[i].compareTo(objArr[i2]) < 0) {
                ᛸᛲᛵᲁ(i, i2);
                while (i2 > 0) {
                    Object[] objArr2 = this.ᛶᛴᛵᲁ;
                    int i3 = (i2 - 1) / 2;
                    if (objArr2[i3].compareTo(objArr2[i2]) <= 0) {
                        break;
                    }
                    ᛸᛲᛵᲁ(i2, i3);
                    i2 = i3;
                }
            } else {
                while (true) {
                    int i4 = i << 1;
                    int i5 = i4 + 1;
                    if (i5 >= ᲈᛵᲇᛶ()) {
                        break;
                    }
                    Object[] objArr3 = this.ᛶᛴᛵᲁ;
                    int i6 = i4 + 2;
                    if (i6 >= ᲈᛵᲇᛶ() || objArr3[i6].compareTo(objArr3[i5]) >= 0) {
                        i6 = i5;
                    }
                    if (objArr3[i].compareTo(objArr3[i6]) <= 0) {
                        break;
                    }
                    ᛸᛲᛵᲁ(i, i6);
                    i = i6;
                }
            }
        }
        ᲇᛴᛸᛲ r8 = objArr[ᲈᛵᲇᛶ()];
        r8.ᛸᛲᛵᲁ(null);
        r8.ᛲᛲᛸᲈ = -1;
        objArr[ᲈᛵᲇᛶ()] = null;
        return r8;
    }

    public final int ᲈᛵᲇᛶ() {
        return ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(this, ᲈᛵᲇᛶ);
    }
}
