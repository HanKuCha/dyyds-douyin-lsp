package yyds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛶᲈᛳ extends ᲇᛱᛴᛱ {
    public static List ᛱᲀᛲᲀ(CharSequence charSequence, char[] cArr) {
        byte b = 1;
        if (cArr.length == 1) {
            return ᛳᛵᲀᛶ(charSequence, String.valueOf(cArr[0]), 0);
        }
        ᛶᛵᛵᛷ(0);
        ᛳᛱᛳᛷ r6 = new ᛳᛱᛳᛷ(new ᛴᲀᲈᲁ(charSequence, 0, new ᲁᲈᛳᛸ(cArr, (byte) 13)), b);
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(r6, 10));
        Iterator it = r6.iterator();
        while (true) {
            ᛴᛴᲁᲁ r1 = (ᛴᛴᲁᲁ) it;
            if (!r1.hasNext()) {
                return arrayList;
            }
            ᲁᛴᛲᲇ r2 = (ᲁᛴᛲᲇ) r1.next();
            arrayList.add(charSequence.subSequence(r2.ᛴᛱᛲᛵ, r2.ᛲᛲᛸᲈ + 1).toString());
        }
    }

    public static String ᛲᛲᛱᲀ(String str, String str2) {
        return ᛸᛲᲁᲀ(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static String ᛲᛶᲀᲀ(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            if (!ᲁᲇᲁᲈ.ᛷᲀᛴᛱ(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static String ᛲᛸᛱᛷ(String str, char... cArr) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = ᲁᲇᲁᲈ.ᛷᲀᛴᛱ(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static boolean ᛲᲁᛷᛶ(CharSequence charSequence) {
        for (int i = 0; i < charSequence.length(); i++) {
            if (!ᛶᛸᛵᛶ.ᛱᛸᛷᛸ(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final int ᛳᛱᲈᛳ(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        ᲇᛳᲇᛸ r4;
        CharSequence charSequence3 = charSequence2;
        int i3 = i;
        int i4 = i2;
        if (z2) {
            int i5 = ᛶᛷᛷᛶ(charSequence);
            if (i3 > i5) {
                i3 = i5;
            }
            if (i4 < 0) {
                i4 = 0;
            }
            r4 = new ᲇᛳᲇᛸ(i3, i4, -1);
        } else {
            if (i3 < 0) {
                i3 = 0;
            }
            int length = charSequence.length();
            if (i4 > length) {
                i4 = length;
            }
            r4 = new ᲁᛴᛲᲇ(i3, i4, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i6 = r4.ᲁᲈᲁᛶ;
        int i7 = r4.ᛲᛲᛸᲈ;
        int i8 = r4.ᛴᛱᛲᛵ;
        if (z3 && (charSequence3 instanceof String)) {
            if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
                int i9 = i8;
                while (true) {
                    String str = (String) charSequence3;
                    String str2 = (String) charSequence;
                    int length2 = str.length();
                    if (!(!z ? str.regionMatches(0, str2, i9, length2) : str.regionMatches(z, 0, str2, i9, length2))) {
                        if (i9 == i7) {
                            break;
                        }
                        i9 += i6;
                    } else {
                        return i9;
                    }
                }
            }
        } else if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
            int i10 = i8;
            while (!ᛸᲀᲇᛲ(charSequence3, 0, charSequence, i10, charSequence3.length(), z)) {
                if (i10 != i7) {
                    i10 += i6;
                    charSequence3 = charSequence2;
                }
            }
            return i10;
        }
        return -1;
    }

    public static final List ᛳᛵᲀᛶ(CharSequence charSequence, String str, int i) {
        ᛶᛵᛵᛷ(i);
        int i2 = ᲀᛱᛶ(charSequence, str, 0, false);
        if (i2 == -1 || i == 1) {
            return Collections.singletonList(charSequence.toString());
        }
        boolean z = i > 0;
        int i3 = 10;
        if (z && i <= 10) {
            i3 = i;
        }
        ArrayList arrayList = new ArrayList(i3);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, i2).toString());
            length = str.length() + i2;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            i2 = ᲀᛱᛶ(charSequence, str, length, false);
        } while (i2 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static String ᛳᛶᲇᛵ(int i, String str) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static boolean ᛳᲁᲇ(CharSequence charSequence, char c) {
        return ᛷᲀᛸᛶ(charSequence, c, 0, 2) >= 0;
    }

    public static boolean ᛴᛸᲁᛷ(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        if (charSequence2 instanceof String) {
            if (ᲇᛳᛸᛱ(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (ᛳᛱᲈᛳ(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static List ᛵᛵᛴ(String str, String[] strArr, int i) {
        int i2 = (i & 4) != 0 ? 0 : 2;
        byte b = 1;
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                return ᛳᛵᲀᛶ(str, str2, i2);
            }
        }
        ᛶᛵᛵᛷ(i2);
        ᛳᛱᛳᛷ r5 = new ᛳᛱᛳᛷ(new ᛴᲀᲈᲁ(str, i2, new ᲁᲈᛳᛸ(Arrays.asList(strArr), (byte) 14)), b);
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(r5, 10));
        Iterator it = r5.iterator();
        while (true) {
            ᛴᛴᲁᲁ r0 = (ᛴᛴᲁᲁ) it;
            if (!r0.hasNext()) {
                return arrayList;
            }
            ᲁᛴᛲᲇ r1 = (ᲁᛴᛲᲇ) r0.next();
            arrayList.add(str.subSequence(r1.ᛴᛱᛲᛵ, r1.ᛲᛲᛸᲈ + 1).toString());
        }
    }

    public static String ᛶᛱᛸᛲ(int i, String str) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static String ᛶᛱᲇᛶ(String str, char c, String str2) {
        int i = ᲀᛷᛲᲈ(str, c, 0, 6);
        return i == -1 ? str2 : str.substring(i + 1, str.length());
    }

    public static final void ᛶᛵᛵᛷ(int i) {
        if (i >= 0) {
            return;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Limit must be non-negative, but was "));
    }

    public static int ᛶᛷᛷᛶ(CharSequence charSequence) {
        return charSequence.length() - 1;
    }

    public static String ᛷᛵᲈᛱ(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!ᲁᲇᲁᲈ.ᛷᲀᛴᛱ(cArr, str.charAt(i))) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    public static int ᛷᲀᛸᛶ(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return !(charSequence instanceof String) ? ᛷᲇᛲᛷ(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static final int ᛷᲇᛲᛷ(CharSequence charSequence, char[] cArr, int i, boolean z) {
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Array is empty.");
                return 0;
            }
            if (length == 1) {
                return ((String) charSequence).indexOf(cArr[0], i);
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Array has more than one element.");
            return 0;
        }
        if (i < 0) {
            i = 0;
        }
        int i2 = ᛶᛷᛷᛶ(charSequence);
        if (i > i2) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (ᛶᛸᛵᛶ.ᲁᛱᲇᛳ(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == i2) {
                return -1;
            }
            i++;
        }
    }

    public static String ᛸᛲᛱᲀ(String str) {
        CharSequence charSequenceSubSequence;
        if (8 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(8);
            int length = 8 - str.length();
            int i = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static boolean ᛸᛲᲁᲀ(CharSequence charSequence, String str) {
        return charSequence instanceof String ? ᲇᛱᛴᛱ.ᲁᛱᲀᲈ((String) charSequence, str, false) : ᛸᲀᲇᛲ(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static String ᛸᛷᛶᛳ(String str, char c) {
        int i = ᛷᲀᛸᛶ(str, c, 0, 6);
        return i == -1 ? str : str.substring(0, i);
    }

    public static CharSequence ᛸᛸᛶᲈ(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = ᛶᛸᛵᛶ.ᛱᛸᛷᛸ(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static final boolean ᛸᲀᲇᛲ(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!ᛶᛸᛵᛶ.ᲁᛱᲇᛳ(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static int ᛸᲁᲈᲀ(String str, int i, String str2) {
        return str.lastIndexOf(str2, (i & 2) != 0 ? ᛶᛷᛷᛶ(str) : 0);
    }

    public static final int ᲀᛱᛶ(CharSequence charSequence, String str, int i, boolean z) {
        return (z || !(charSequence instanceof String)) ? ᛳᛱᲈᛳ(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static int ᲀᛷᛲᲈ(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = ᛶᛷᛷᛶ(charSequence);
        }
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(cArr[0], i);
        }
        int i3 = ᛶᛷᛷᛶ(charSequence);
        if (i > i3) {
            i = i3;
        }
        while (-1 < i) {
            if (ᛶᛸᛵᛶ.ᲁᛱᲇᛳ(cArr[0], charSequence.charAt(i), false)) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static /* synthetic */ int ᲇᛳᛸᛱ(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return ᲀᛱᛶ(charSequence, str, i, z);
    }

    public static String ᲇᛴᲈᲈ(String str, String str2) {
        return ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, str2, false) ? str.substring(str2.length()) : str;
    }

    public static CharSequence ᲇᲀᛵᛴ(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!ᛶᛸᛵᛶ.ᛱᛸᛷᛸ(charSequence.charAt(i))) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    public static List ᲈᛴᛸᲀ(CharSequence charSequence) {
        ᲈᛵᛱᲀ r0 = new ᲈᛵᛱᲀ(charSequence);
        if (!r0.hasNext()) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        Object next = r0.next();
        if (!r0.hasNext()) {
            return Collections.singletonList(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (r0.hasNext()) {
            arrayList.add(r0.next());
        }
        return arrayList;
    }

    public static String ᲈᛵᛷᛶ(String str, char c) {
        int i = ᛷᲀᛸᛶ(str, c, 0, 6);
        return i == -1 ? str : str.substring(i + 1, str.length());
    }
}
