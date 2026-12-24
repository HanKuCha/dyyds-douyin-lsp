package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲈᛲᲁᛳ implements ᛵᛷᛳᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛴᛶᛱᛵ ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᲈᛵᲇᛶ;

    public /* synthetic */ ᲈᛲᲁᛳ(ᛷᛷᛳᛸ r1, ᛴᛶᛱᛵ r2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = r2;
    }

    @Override // yyds.ᛵᛷᛳᲁ
    public final boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r18) {
        byte b = this.ᛶᛴᛵᲁ;
        ᛴᛶᛱᛵ r9 = this.ᲇᛲᛲᛳ;
        ᛷᛷᛳᛸ r0 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int i = ((ᛴᲈᲁᛷ) r18).ᛷᲇᛲᛷ;
                r0.ᛴᛱᛲᛵ = i;
                r9.ᲇᛲᛲᛳ.setText((CharSequence) r9.ᲈᛵᲇᛶ.get(i));
                ArrayList arrayList = r9.ᛶᛴᛵᲁ;
                arrayList.set(r9.ᲇᛸᛵᛶ, String.valueOf(i));
                r9.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(arrayList);
                String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-100154887114752L).concat(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-100189246853120L), null, null, null, 62));
                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, strConcat, -940568317792256L) != 0) {
                    int length = strConcat.length();
                    int i2 = 0;
                    while (i2 < length) {
                        int i3 = i2 + 2000;
                        if (i3 > length) {
                            i3 = length;
                        }
                        String strSubstring = strConcat.substring(i2, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i2 = i3;
                    }
                }
                break;
            default:
                int i4 = ((ᛴᲈᲁᛷ) r18).ᛷᲇᛲᛷ;
                r0.ᛴᛱᛲᛵ = i4;
                r9.ᲇᛲᛲᛳ.setText((CharSequence) r9.ᲈᛵᲇᛶ.get(i4));
                ArrayList arrayList2 = r9.ᛶᛴᛵᲁ;
                arrayList2.set(r9.ᲇᛸᛵᛶ, String.valueOf(i4));
                r9.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(arrayList2);
                String strConcat2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-99940138749952L).concat(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-99974498488320L), null, null, null, 62));
                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, strConcat2, -940568317792256L) != 0) {
                    int length2 = strConcat2.length();
                    int i5 = 0;
                    while (i5 < length2) {
                        int i6 = i5 + 2000;
                        if (i6 > length2) {
                            i6 = length2;
                        }
                        String strSubstring2 = strConcat2.substring(i5, i6);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                        i5 = i6;
                    }
                }
                break;
        }
        return false;
    }
}
