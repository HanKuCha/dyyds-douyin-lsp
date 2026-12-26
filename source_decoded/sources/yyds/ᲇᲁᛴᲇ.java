package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲁᛴᲇ {
    public final ArrayList ᛴᛱᛲᛵ;
    public final ᛲᛵᲀᛲ ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final long ᲇᛲᛲᛳ;
    public final float ᲇᛸᛵᛶ;
    public final ᛱᛴᛴᛸ ᲈᛵᲇᛶ;

    public ᲇᲁᛴᲇ(ᛲᛵᲀᛲ r2, ᛱᛴᛴᛸ r3, long j) {
        this.ᛶᛴᛵᲁ = r2;
        this.ᲈᛵᲇᛶ = r3;
        this.ᲇᛲᛲᛳ = j;
        ArrayList arrayList = (ArrayList) r3.ᲇᛸᛵᛶ;
        float f = 0.0f;
        this.ᛸᛲᛵᲁ = arrayList.isEmpty() ? 0.0f : ((ᛱᛵᲈᲀ) arrayList.get(0)).ᛶᛴᛵᲁ.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(0);
        if (!arrayList.isEmpty()) {
            ᛱᛵᲈᲀ r4 = (ᛱᛵᲈᲀ) ᲈᛴᛱᛵ.ᛶᛵᛵᛷ(arrayList);
            ᛶᛶᲈᛷ r5 = r4.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ;
            f = r5.ᲈᛵᲇᛶ(r5.ᛴᛱᛲᛵ - 1) + r4.ᛴᛱᛲᛵ;
        }
        this.ᲇᛸᛵᛶ = f;
        this.ᛴᛱᛲᛵ = (ArrayList) r3.ᛸᛲᛵᲁ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᲇᲁᛴᲇ) {
            ᲇᲁᛴᲇ r7 = (ᲇᲁᛴᲇ) obj;
            if (this.ᛶᛴᛵᲁ.equals(r7.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r7.ᲈᛵᲇᛶ && ᛸᲇᛵᛶ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r7.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ == r7.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r7.ᲇᛸᛵᛶ && this.ᛴᛱᛲᛵ.equals(r7.ᛴᛱᛲᛵ)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode() + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛸᛵᛶ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᛸᛳᛱᛷ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31, 31, this.ᲇᛲᛲᛳ), 31), 31);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.ᛶᛴᛵᲁ + ", multiParagraph=" + this.ᲈᛵᲇᛶ + ", size=" + ((Object) ᛸᲇᛵᛶ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ)) + ", firstBaseline=" + this.ᛸᛲᛵᲁ + ", lastBaseline=" + this.ᲇᛸᛵᛶ + ", placeholderRects=" + this.ᛴᛱᛲᛵ + ')';
    }

    public final int ᛶᛴᛵᲁ(int i) {
        int i2;
        ᛱᛴᛴᛸ r1 = this.ᲈᛵᲇᛶ;
        ArrayList arrayList = (ArrayList) r1.ᲇᛸᛵᛶ;
        if (i >= ((ᲇᛶᛷᛵ) ((ᲁᛴᛱᛵ) r1.ᲇᛲᛲᛳ).ᛴᛱᛲᛵ).ᛲᛲᛸᲈ.length()) {
            i2 = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList);
        } else {
            i2 = i < 0 ? 0 : ᛵᛳᲁᲈ.ᲀᛵᛵᲁ(i, arrayList);
        }
        ᛱᛵᲈᲀ r2 = (ᛱᛵᲈᲀ) arrayList.get(i2);
        return r2.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.getLineForOffset(r2.ᛶᛴᛵᲁ(i)) + r2.ᛸᛲᛵᲁ;
    }

    public final float ᛸᛲᛵᲁ(int i) {
        ᛱᛴᛴᛸ r2 = this.ᲈᛵᲇᛶ;
        r2.ᲈᛵᲇᛶ(i);
        ArrayList arrayList = (ArrayList) r2.ᲇᛸᛵᛶ;
        ᛱᛵᲈᲀ r3 = (ᛱᛵᲈᲀ) arrayList.get(ᛵᛳᲁᲈ.ᛷᲈᛸᲀ(i, arrayList));
        ᛱᲁᛲᛱ r0 = r3.ᛶᛴᛵᲁ;
        return r0.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(i - r3.ᛸᛲᛵᲁ) + r3.ᛴᛱᛲᛵ;
    }

    public final int ᲇᛲᛲᛳ(int i) {
        ᛱᛴᛴᛸ r2 = this.ᲈᛵᲇᛶ;
        r2.ᲈᛵᲇᛶ(i);
        ArrayList arrayList = (ArrayList) r2.ᲇᛸᛵᛶ;
        ᛱᛵᲈᲀ r3 = (ᛱᛵᲈᲀ) arrayList.get(ᛵᛳᲁᲈ.ᛷᲈᛸᲀ(i, arrayList));
        ᛱᲁᛲᛱ r0 = r3.ᛶᛴᛵᲁ;
        return r0.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.getLineStart(i - r3.ᛸᛲᛵᲁ) + r3.ᲈᛵᲇᛶ;
    }

    public final int ᲇᛸᛵᛶ(int i) {
        ᛱᛴᛴᛸ r4 = this.ᲈᛵᲇᛶ;
        ᲁᛴᛱᛵ r0 = (ᲁᛴᛱᛵ) r4.ᲇᛲᛲᛳ;
        boolean z = false;
        if (i >= 0 && i <= ((ᲇᛶᛷᛵ) r0.ᛴᛱᛲᛵ).ᛲᛲᛸᲈ.length()) {
            z = true;
        }
        if (!z) {
            StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("offset(", i, ") is out of bounds [0, ");
            sb.append(((ᲇᛶᛷᛵ) r0.ᛴᛱᛲᛵ).ᛲᛲᛸᲈ.length());
            sb.append(']');
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ(sb.toString());
        }
        int length = ((ᲇᛶᛷᛵ) ((ᲁᛴᛱᛵ) r4.ᲇᛲᛲᛳ).ᛴᛱᛲᛵ).ᛲᛲᛸᲈ.length();
        ArrayList arrayList = (ArrayList) r4.ᲇᛸᛵᛶ;
        ᛱᛵᲈᲀ r5 = (ᛱᛵᲈᲀ) arrayList.get(i == length ? ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList) : ᛵᛳᲁᲈ.ᲀᛵᛵᲁ(i, arrayList));
        ᛱᲁᛲᛱ r1 = r5.ᛶᛴᛵᲁ;
        int i2 = r5.ᛶᛴᛵᲁ(i);
        ᛶᛶᲈᛷ r6 = r1.ᛸᛲᛵᲁ;
        return r6.ᲇᛸᛵᛶ.getParagraphDirection(r6.ᲇᛸᛵᛶ.getLineForOffset(i2)) == 1 ? 1 : 2;
    }

    public final int ᲈᛵᲇᛶ(float f) {
        byte b;
        ArrayList arrayList = (ArrayList) this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
        int i = 0;
        if (f > 0.0f) {
            if (f < ((ᛱᛵᲈᲀ) ᲈᛴᛱᛵ.ᛶᛵᛵᛷ(arrayList)).ᛲᛲᛸᲈ) {
                int size = arrayList.size() - 1;
                int i2 = 0;
                while (true) {
                    if (i2 > size) {
                        i = -(i2 + 1);
                        break;
                    }
                    int i3 = (i2 + size) >>> 1;
                    ᛱᛵᲈᲀ r5 = (ᛱᛵᲈᲀ) arrayList.get(i3);
                    if (r5.ᛴᛱᛲᛵ > f) {
                        b = 1;
                    } else {
                        b = r5.ᛲᛲᛸᲈ <= f ? (byte) -1 : (byte) 0;
                    }
                    if (b >= 0) {
                        if (b <= 0) {
                            i = i3;
                            break;
                        }
                        size = i3 - 1;
                    } else {
                        i2 = i3 + 1;
                    }
                }
            } else {
                i = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList);
            }
        }
        ᛱᛵᲈᲀ r7 = (ᛱᛵᲈᲀ) arrayList.get(i);
        int i4 = r7.ᲇᛲᛲᛳ;
        int i5 = r7.ᛸᛲᛵᲁ;
        if (i4 - r7.ᲈᛵᲇᛶ == 0) {
            return i5;
        }
        ᛱᲁᛲᛱ r0 = r7.ᛶᛴᛵᲁ;
        float f2 = f - r7.ᛴᛱᛲᛵ;
        ᛶᛶᲈᛷ r8 = r0.ᛸᛲᛵᲁ;
        return r8.ᲇᛸᛵᛶ.getLineForVertical(((int) f2) - r8.ᛲᛲᛸᲈ) + i5;
    }
}
