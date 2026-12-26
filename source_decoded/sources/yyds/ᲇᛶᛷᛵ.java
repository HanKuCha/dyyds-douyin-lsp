package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᛷᛵ implements CharSequence {
    public final String ᛲᛲᛸᲈ;
    public final List ᛴᛱᛲᛵ;
    public final ArrayList ᛸᛳᛱᛷ;
    public final ArrayList ᲁᲈᲁᛶ;

    static {
        ᲇᛱᛳᛶ r0 = ᛵᛴᲈᛴ.ᛶᛴᛵᲁ;
    }

    public ᲇᛶᛷᛵ(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.ᛴᛱᛲᛵ = list;
        this.ᛲᛲᛸᲈ = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                ᛵᛸᛳᛵ r4 = (ᛵᛸᛳᛵ) list.get(i);
                Object obj = r4.ᛶᛴᛵᲁ;
                if (obj instanceof ᛳᛸᛶᛶ) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(r4);
                } else if (obj instanceof ᛸᛱᛲᛴ) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(r4);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.ᲁᲈᲁᛶ = arrayList;
        this.ᛸᛳᛱᛷ = arrayList2;
        List list2 = arrayList2 != null ? ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(arrayList2, new ᲁᛶᛳᲈ((byte) 8)) : null;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        int i2 = ((ᛵᛸᛳᛵ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list2)).ᲇᛲᛲᛳ;
        int i3 = ᛶᛲᲈᛸ.ᛶᛴᛵᲁ;
        ᛱᛲᛲᛱ r0 = new ᛱᛲᛲᛱ(1);
        r0.ᛶᛴᛵᲁ(i2);
        int size2 = list2.size();
        for (int i4 = 1; i4 < size2; i4++) {
            ᛵᛸᛳᛵ r2 = (ᛵᛸᛳᛵ) list2.get(i4);
            while (true) {
                int i5 = r0.ᲈᛵᲇᛶ;
                if (i5 == 0) {
                    break;
                }
                if (i5 == 0) {
                    ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("IntList is empty.");
                    throw null;
                }
                int i6 = r0.ᛶᛴᛵᲁ[i5 - 1];
                int i7 = r2.ᲈᛵᲇᛶ;
                int i8 = r2.ᲇᛲᛲᛳ;
                if (i7 < i6) {
                    if (i8 <= i6) {
                        break;
                    }
                    ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("Paragraph overlap not allowed, end " + i8 + " should be less than or equal to " + i6);
                    break;
                }
                r0.ᲇᛲᛲᛳ(i5 - 1);
            }
            r0.ᛶᛴᛵᲁ(r2.ᲇᛲᛲᛳ);
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.ᛲᛲᛸᲈ.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛶᛷᛵ)) {
            return false;
        }
        ᲇᛶᛷᛵ r5 = (ᲇᛶᛷᛵ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r5.ᛲᛲᛸᲈ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        int iHashCode = this.ᛲᛲᛸᲈ.hashCode() * 31;
        List list = this.ᛴᛱᛲᛵ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.ᛲᛲᛸᲈ.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i > i2) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("start (" + i + ") should be less or equal to end (" + i2 + ')');
        }
        String str = this.ᛲᛲᛸᲈ;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        int i3 = ᛶᛶᛳᛳ.ᛶᛴᛵᲁ;
        if (i > i2) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("start (" + i + ") should be less than or equal to end (" + i2 + ')');
        }
        List list = this.ᛴᛱᛲᛵ;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                ᛵᛸᛳᛵ r5 = (ᛵᛸᛳᛵ) list.get(i4);
                int i5 = r5.ᲈᛵᲇᛶ;
                int i6 = r5.ᲇᛲᛲᛳ;
                if (ᛶᛶᛳᛳ.ᛶᛴᛵᲁ(i, i2, i5, i6)) {
                    arrayList2.add(new ᛵᛸᛳᛵ(r5.ᛶᛴᛵᲁ, Math.max(i, r5.ᲈᛵᲇᛶ) - i, Math.min(i2, i6) - i, r5.ᛸᛲᛵᲁ));
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return new ᲇᛶᛷᛵ(arrayList, strSubstring);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.ᛲᛲᛸᲈ;
    }

    public /* synthetic */ ᲇᛶᛷᛵ(String str) {
        this(str, ᛶᛳᛲᲇ.ᛴᛱᛲᛵ);
    }

    public ᲇᛶᛷᛵ(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
