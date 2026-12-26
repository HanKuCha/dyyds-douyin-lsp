package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᛲᛴ extends ᛱᛸᛷᲁ {
    public static ᛵᛳᛲᛴ ᲀᛵᛵᲁ;
    public ᛵᛲᛸ ᛸᛳᛱᛷ;
    public ᲇᲁᛴᲇ ᲁᲈᲁᛶ;

    @Override // yyds.ᛱᛸᛷᲁ
    public final int[] ᲀᛵᛵᲁ(int i) {
        int i2;
        String str = (String) this.ᛴᛱᛲᛵ;
        if (str == null) {
            str = null;
        }
        if (str.length() > 0 && i > 0) {
            try {
                ᛵᛲᛸ r0 = this.ᛸᛳᛱᛷ;
                if (r0 == null) {
                    r0 = null;
                }
                ᲀᛸᛱᲇ r1 = r0.ᛲᛲᛸᲈ();
                int iRound = Math.round(r1.ᛸᛲᛵᲁ - r1.ᲈᛵᲇᛶ);
                String str2 = (String) this.ᛴᛱᛲᛵ;
                if (str2 == null) {
                    str2 = null;
                }
                int length = str2.length();
                if (length <= i) {
                    i = length;
                }
                ᲇᲁᛴᲇ r2 = this.ᲁᲈᲁᛶ;
                if (r2 == null) {
                    r2 = null;
                }
                int i3 = r2.ᛶᛴᛵᲁ(i);
                ᲇᲁᛴᲇ r3 = this.ᲁᲈᲁᛶ;
                if (r3 == null) {
                    r3 = null;
                }
                float f = r3.ᛸᛲᛵᲁ(i3) - iRound;
                if (f > 0.0f) {
                    ᲇᲁᛴᲇ r4 = this.ᲁᲈᲁᛶ;
                    if (r4 == null) {
                        r4 = null;
                    }
                    i2 = r4.ᲈᛵᲇᛶ(f);
                } else {
                    i2 = 0;
                }
                String str3 = (String) this.ᛴᛱᛲᛵ;
                if (i == (str3 != null ? str3 : null).length() && i2 < i3) {
                    i2++;
                }
                return ᲁᲈᲁᛶ(ᲁᲈᛳᛸ(i2, 2), i);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    public final int ᲁᲈᛳᛸ(int i, int i2) {
        ᲇᲁᛴᲇ r0 = this.ᲁᲈᲁᛶ;
        if (r0 == null) {
            r0 = null;
        }
        int i3 = r0.ᲇᛲᛲᛳ(i);
        ᲇᲁᛴᲇ r2 = this.ᲁᲈᲁᛶ;
        if (r2 == null) {
            r2 = null;
        }
        int i4 = r2.ᲇᛸᛵᛶ(i3);
        ᲇᲁᛴᲇ r3 = this.ᲁᲈᲁᛶ;
        if (i2 != i4) {
            return (r3 != null ? r3 : null).ᲇᛲᛲᛳ(i);
        }
        ᛱᛴᛴᛸ r4 = (r3 != null ? r3 : null).ᲈᛵᲇᛶ;
        r4.ᲈᛵᲇᛶ(i);
        ArrayList arrayList = (ArrayList) r4.ᲇᛸᛵᛶ;
        ᛱᛵᲈᲀ r5 = (ᛱᛵᲈᲀ) arrayList.get(ᛵᛳᲁᲈ.ᛷᲈᛸᲀ(i, arrayList));
        return (r5.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ(i - r5.ᛸᛲᛵᲁ) + r5.ᲈᛵᲇᛶ) - 1;
    }

    @Override // yyds.ᛱᛸᛷᲁ
    public final int[] ᲇᛸᛵᛶ(int i) {
        int i2;
        String str = (String) this.ᛴᛱᛲᛵ;
        if (str == null) {
            str = null;
        }
        if (str.length() > 0) {
            String str2 = (String) this.ᛴᛱᛲᛵ;
            if (str2 == null) {
                str2 = null;
            }
            if (i < str2.length()) {
                try {
                    ᛵᛲᛸ r0 = this.ᛸᛳᛱᛷ;
                    if (r0 == null) {
                        r0 = null;
                    }
                    ᲀᛸᛱᲇ r1 = r0.ᛲᛲᛸᲈ();
                    int iRound = Math.round(r1.ᛸᛲᛵᲁ - r1.ᲈᛵᲇᛶ);
                    if (i <= 0) {
                        i = 0;
                    }
                    ᲇᲁᛴᲇ r2 = this.ᲁᲈᲁᛶ;
                    if (r2 == null) {
                        r2 = null;
                    }
                    int i3 = r2.ᛶᛴᛵᲁ(i);
                    ᲇᲁᛴᲇ r3 = this.ᲁᲈᲁᛶ;
                    if (r3 == null) {
                        r3 = null;
                    }
                    float f = r3.ᛸᛲᛵᲁ(i3) + iRound;
                    ᲇᲁᛴᲇ r4 = this.ᲁᲈᲁᛶ;
                    if (r4 == null) {
                        r4 = null;
                    }
                    float f2 = r4.ᛸᛲᛵᲁ(r4.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ - 1);
                    ᲇᲁᛴᲇ r5 = this.ᲁᲈᲁᛶ;
                    if (f < f2) {
                        i2 = (r5 != null ? r5 : null).ᲈᛵᲇᛶ(f);
                    } else {
                        i2 = (r5 != null ? r5 : null).ᲈᛵᲇᛶ.ᲈᛵᲇᛶ;
                    }
                    return ᲁᲈᲁᛶ(i, ᲁᲈᛳᛸ(i2 - 1, 1) + 1);
                } catch (IllegalStateException unused) {
                }
            }
        }
        return null;
    }
}
