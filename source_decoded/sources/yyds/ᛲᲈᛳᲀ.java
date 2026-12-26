package yyds;

import java.text.BreakIterator;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᛳᲀ extends ᛱᛸᛷᲁ {
    public static ᛲᲈᛳᲀ ᛷᲈᛸᲀ;
    public static ᛲᲈᛳᲀ ᲀᛵᛵᲁ;
    public static ᛲᲈᛳᲀ ᲁᲈᛳᛸ;
    public Object ᛸᛳᛱᛷ;
    public final /* synthetic */ byte ᲁᲈᲁᛶ;

    public final boolean ᛲᛴᲁᛷ(int i) {
        if (i <= 0 || !ᲇᲈᛱᛵ(i - 1)) {
            return false;
        }
        String str = (String) this.ᛴᛱᛲᛵ;
        if (str == null) {
            str = null;
        }
        return i == str.length() || !ᲇᲈᛱᛵ(i);
    }

    public final void ᛶᛲᲁᲀ(String str) {
        switch (this.ᲁᲈᲁᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                this.ᛴᛱᛲᛵ = str;
                BreakIterator breakIterator = (BreakIterator) this.ᛸᛳᛱᛷ;
                (breakIterator != null ? breakIterator : null).setText(str);
                break;
            default:
                this.ᛴᛱᛲᛵ = str;
                BreakIterator breakIterator2 = (BreakIterator) this.ᛸᛳᛱᛷ;
                (breakIterator2 != null ? breakIterator2 : null).setText(str);
                break;
        }
    }

    @Override // yyds.ᛱᛸᛷᲁ
    public final int[] ᲀᛵᛵᲁ(int i) {
        int i2;
        switch (this.ᲁᲈᲁᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                String str = (String) this.ᛴᛱᛲᛵ;
                if (str == null) {
                    str = null;
                }
                int length = str.length();
                if (length <= 0 || i <= 0) {
                    return null;
                }
                if (i > length) {
                    i = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.ᛸᛳᛱᛷ;
                    if (breakIterator == null) {
                        breakIterator = null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i);
                    BreakIterator breakIterator2 = (BreakIterator) this.ᛸᛳᛱᛷ;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            breakIterator2 = null;
                        }
                        int iPreceding = breakIterator2.preceding(i);
                        if (iPreceding != -1) {
                            return ᲁᲈᲁᛶ(iPreceding, i);
                        }
                        return null;
                    }
                    if (breakIterator2 == null) {
                        breakIterator2 = null;
                    }
                    i = breakIterator2.preceding(i);
                } while (i != -1);
                return null;
            case 1:
                String str2 = (String) this.ᛴᛱᛲᛵ;
                if (str2 == null) {
                    str2 = null;
                }
                int length2 = str2.length();
                if (length2 <= 0 || i <= 0) {
                    return null;
                }
                if (i > length2) {
                    i = length2;
                }
                while (i > 0 && !ᲇᲈᛱᛵ(i - 1) && !ᛲᛴᲁᛷ(i)) {
                    BreakIterator breakIterator3 = (BreakIterator) this.ᛸᛳᛱᛷ;
                    if (breakIterator3 == null) {
                        breakIterator3 = null;
                    }
                    i = breakIterator3.preceding(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.ᛸᛳᛱᛷ;
                if (breakIterator4 == null) {
                    breakIterator4 = null;
                }
                int iPreceding2 = breakIterator4.preceding(i);
                if (iPreceding2 == -1 || !ᲇᲈᛱᛵ(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !ᲇᲈᛱᛵ(iPreceding2 - 1)) {
                    return ᲁᲈᲁᛶ(iPreceding2, i);
                }
                return null;
            default:
                String str3 = (String) this.ᛴᛱᛲᛵ;
                if (str3 == null) {
                    str3 = null;
                }
                if (str3.length() <= 0 || i <= 0) {
                    return null;
                }
                String str4 = (String) this.ᛴᛱᛲᛵ;
                if (str4 == null) {
                    str4 = null;
                }
                int length3 = str4.length();
                ᲇᲁᛴᲇ r1 = (ᲇᲁᛴᲇ) this.ᛸᛳᛱᛷ;
                if (i > length3) {
                    if (r1 == null) {
                        r1 = null;
                    }
                    String str5 = (String) this.ᛴᛱᛲᛵ;
                    if (str5 == null) {
                        str5 = null;
                    }
                    i2 = r1.ᛶᛴᛵᲁ(str5.length());
                } else {
                    if (r1 == null) {
                        r1 = null;
                    }
                    int i3 = r1.ᛶᛴᛵᲁ(i);
                    i2 = ᲁᲈᛳᛸ(i3, 1) + 1 == i ? i3 : i3 - 1;
                }
                if (i2 >= 0) {
                    return ᲁᲈᲁᛶ(ᲁᲈᛳᛸ(i2, 2), ᲁᲈᛳᛸ(i2, 1) + 1);
                }
                return null;
        }
    }

    public final int ᲁᲈᛳᛸ(int i, int i2) {
        ᲇᲁᛴᲇ r0 = (ᲇᲁᛴᲇ) this.ᛸᛳᛱᛷ;
        if (r0 == null) {
            r0 = null;
        }
        int i3 = r0.ᲇᛲᛲᛳ(i);
        ᲇᲁᛴᲇ r2 = (ᲇᲁᛴᲇ) this.ᛸᛳᛱᛷ;
        if (r2 == null) {
            r2 = null;
        }
        int i4 = r2.ᲇᛸᛵᛶ(i3);
        ᲇᲁᛴᲇ r3 = (ᲇᲁᛴᲇ) this.ᛸᛳᛱᛷ;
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
        switch (this.ᲁᲈᲁᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                String str = (String) this.ᛴᛱᛲᛵ;
                if (str == null) {
                    str = null;
                }
                int length = str.length();
                if (length <= 0 || i >= length) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.ᛸᛳᛱᛷ;
                    if (breakIterator == null) {
                        breakIterator = null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i);
                    BreakIterator breakIterator2 = (BreakIterator) this.ᛸᛳᛱᛷ;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            breakIterator2 = null;
                        }
                        int iFollowing = breakIterator2.following(i);
                        if (iFollowing != -1) {
                            return ᲁᲈᲁᛶ(i, iFollowing);
                        }
                        return null;
                    }
                    if (breakIterator2 == null) {
                        breakIterator2 = null;
                    }
                    i = breakIterator2.following(i);
                } while (i != -1);
                return null;
            case 1:
                String str2 = (String) this.ᛴᛱᛲᛵ;
                if (str2 == null) {
                    str2 = null;
                }
                if (str2.length() <= 0) {
                    return null;
                }
                String str3 = (String) this.ᛴᛱᛲᛵ;
                if (str3 == null) {
                    str3 = null;
                }
                if (i >= str3.length()) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                while (!ᲇᲈᛱᛵ(i) && (!ᲇᲈᛱᛵ(i) || (i != 0 && ᲇᲈᛱᛵ(i - 1)))) {
                    BreakIterator breakIterator3 = (BreakIterator) this.ᛸᛳᛱᛷ;
                    if (breakIterator3 == null) {
                        breakIterator3 = null;
                    }
                    i = breakIterator3.following(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.ᛸᛳᛱᛷ;
                if (breakIterator4 == null) {
                    breakIterator4 = null;
                }
                int iFollowing2 = breakIterator4.following(i);
                if (iFollowing2 == -1 || !ᛲᛴᲁᛷ(iFollowing2)) {
                    return null;
                }
                return ᲁᲈᲁᛶ(i, iFollowing2);
            default:
                String str4 = (String) this.ᛴᛱᛲᛵ;
                if (str4 == null) {
                    str4 = null;
                }
                if (str4.length() <= 0) {
                    return null;
                }
                String str5 = (String) this.ᛴᛱᛲᛵ;
                if (str5 == null) {
                    str5 = null;
                }
                if (i >= str5.length()) {
                    return null;
                }
                ᲇᲁᛴᲇ r0 = (ᲇᲁᛴᲇ) this.ᛸᛳᛱᛷ;
                if (i < 0) {
                    if (r0 == null) {
                        r0 = null;
                    }
                    i2 = r0.ᛶᛴᛵᲁ(0);
                } else {
                    if (r0 == null) {
                        r0 = null;
                    }
                    int i3 = r0.ᛶᛴᛵᲁ(i);
                    i2 = ᲁᲈᛳᛸ(i3, 2) == i ? i3 : i3 + 1;
                }
                ᲇᲁᛴᲇ r1 = (ᲇᲁᛴᲇ) this.ᛸᛳᛱᛷ;
                if (r1 == null) {
                    r1 = null;
                }
                if (i2 < r1.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ) {
                    return ᲁᲈᲁᛶ(ᲁᲈᛳᛸ(i2, 2), ᲁᲈᛳᛸ(i2, 1) + 1);
                }
                return null;
        }
    }

    public final boolean ᲇᲈᛱᛵ(int i) {
        if (i < 0) {
            return false;
        }
        String str = (String) this.ᛴᛱᛲᛵ;
        if (str == null) {
            str = null;
        }
        if (i >= str.length()) {
            return false;
        }
        String str2 = (String) this.ᛴᛱᛲᛵ;
        return Character.isLetterOrDigit((str2 != null ? str2 : null).codePointAt(i));
    }
}
