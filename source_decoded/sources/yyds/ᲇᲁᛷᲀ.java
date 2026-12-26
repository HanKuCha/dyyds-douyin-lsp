package yyds;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᲁᛷᲀ {
    public static final ᲈᲇᛱᲈ ᛶᛴᛵᲁ;
    public static final ᲈᲇᛱᲈ ᲈᛵᲇᛶ;

    static {
        ᲈᲇᛱᲈ r0 = new ᲈᲇᛱᲈ("\"\\".getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ));
        r0.ᲁᲈᲁᛶ = "\"\\";
        ᛶᛴᛵᲁ = r0;
        ᲈᲇᛱᲈ r1 = new ᲈᲇᛱᲈ("\t ,=".getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ));
        r1.ᲁᲈᲁᛶ = "\t ,=";
        ᲈᛵᲇᛶ = r1;
    }

    public static final boolean ᛶᛴᛵᲁ(ᛸᲈᛸᛷ r4) {
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ, "HEAD")) {
            return false;
        }
        int i = r4.ᛸᛳᛱᛷ;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || ᲀᛶᛱᛵ.ᲇᛸᛵᛶ(r4) != -1) {
            return true;
        }
        String str = r4.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ("Transfer-Encoding");
        if (str == null) {
            str = null;
        }
        return "chunked".equalsIgnoreCase(str);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0224  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    public static final void ᛸᛲᛵᲁ(ᛴᛶᛲᲀ r36, ᲀᛳᛱᲈ r37, ᛱᛳᛸᲈ r38) {
        ᛶᛵᲀᲇ r3;
        ᛶᛵᲀᲇ r16;
        String strSubstring;
        if (r36 == ᛴᛶᛲᲀ.ᲀᛵᛵᲁ) {
            return;
        }
        Pattern pattern = ᛶᛵᲀᲇ.ᛷᲈᛸᲀ;
        int size = r38.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if ("Set-Cookie".equalsIgnoreCase(ᛸᲁᛴᛵ.ᛲᛲᛸᲈ(r38, i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(ᛸᲁᛴᛵ.ᛸᛳᛱᛷ(r38, i));
            }
        }
        List listUnmodifiableList = arrayList != null ? Collections.unmodifiableList(arrayList) : null;
        List list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        List list2 = listUnmodifiableList == null ? list : listUnmodifiableList;
        int size2 = list2.size();
        ArrayList arrayList2 = null;
        for (int i2 = 0; i2 < size2; i2++) {
            String str = (String) list2.get(i2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
            char c = ';';
            int i3 = ᛷᲇᛱᛳ.ᛸᛲᛵᲁ(str, ';', 0, str.length());
            char c2 = '=';
            int i4 = ᛷᲇᛱᛳ.ᛸᛲᛵᲁ(str, '=', 0, i3);
            if (i4 != i3) {
                int i5 = ᛷᲇᛱᛳ.ᛲᛲᛸᲈ(str, 0, i4);
                String strSubstring2 = str.substring(i5, ᛷᲇᛱᛳ.ᲁᲈᲁᛶ(str, i5, i4));
                if (strSubstring2.length() != 0 && ᛷᲇᛱᛳ.ᛴᛱᛲᛵ(strSubstring2) == -1) {
                    int i6 = ᛷᲇᛱᛳ.ᛲᛲᛸᲈ(str, i4 + 1, i3);
                    String strSubstring3 = str.substring(i6, ᛷᲇᛱᛳ.ᲁᲈᲁᛶ(str, i6, i3));
                    if (ᛷᲇᛱᛳ.ᛴᛱᛲᛵ(strSubstring3) == -1) {
                        int i7 = i3 + 1;
                        int length = str.length();
                        long j = 253402300799999L;
                        boolean z = false;
                        boolean z2 = false;
                        boolean z3 = false;
                        long j2 = 253402300799999L;
                        String str2 = null;
                        String strSubstring4 = null;
                        long j3 = -1;
                        boolean z4 = true;
                        String str3 = null;
                        while (true) {
                            if (i7 >= length) {
                                if (j3 == Long.MIN_VALUE) {
                                    j = Long.MIN_VALUE;
                                } else if (j3 != -1) {
                                    long j4 = jCurrentTimeMillis + (j3 <= 9223372036854775L ? j3 * 1000 : Long.MAX_VALUE);
                                    if (j4 >= jCurrentTimeMillis && j4 <= 253402300799999L) {
                                        j = j4;
                                    }
                                } else {
                                    j = j2;
                                }
                                String str4 = r37.ᛸᛲᛵᲁ;
                                if (str2 != null) {
                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str4, str2) && (!ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str4, str2, false) || str4.charAt((str4.length() - str2.length()) - 1) != '.' || ᛸᛶᲈᛳ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(str4))) {
                                        r16 = null;
                                    }
                                    r3 = r16;
                                    break;
                                }
                                str2 = str4;
                                if (str4.length() == str2.length() || ᛲᛱᛴᛲ.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(str2) != null) {
                                    if (strSubstring4 == null || !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(strSubstring4, "/", false)) {
                                        String str5 = r37.ᲈᛵᲇᛶ();
                                        int i8 = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(str5, '/', 0, 6);
                                        strSubstring4 = i8 != 0 ? str5.substring(0, i8) : "/";
                                    }
                                    r16 = new ᛶᛵᲀᲇ(strSubstring2, strSubstring3, j, str2, strSubstring4, z, z2, z3, z4, str3);
                                } else {
                                    r16 = null;
                                }
                                r3 = r16;
                                break;
                            }
                            int i9 = ᛷᲇᛱᛳ.ᛸᛲᛵᲁ(str, c, i7, length);
                            int i10 = ᛷᲇᛱᛳ.ᛸᛲᛵᲁ(str, c2, i7, i9);
                            int i11 = ᛷᲇᛱᛳ.ᛲᛲᛸᲈ(str, i7, i10);
                            String strSubstring5 = str.substring(i11, ᛷᲇᛱᛳ.ᲁᲈᲁᛶ(str, i11, i10));
                            if (i10 < i9) {
                                int i12 = ᛷᲇᛱᛳ.ᛲᛲᛸᲈ(str, i10 + 1, i9);
                                strSubstring = str.substring(i12, ᛷᲇᛱᛳ.ᲁᲈᲁᛶ(str, i12, i9));
                            } else {
                                strSubstring = "";
                            }
                            if (strSubstring5.equalsIgnoreCase("expires")) {
                                try {
                                    j2 = ᲁᛱᛶᛷ.ᲇᲈᛷᲈ(strSubstring.length(), strSubstring);
                                    z3 = true;
                                } catch (NumberFormatException | IllegalArgumentException unused) {
                                }
                            } else if (strSubstring5.equalsIgnoreCase("max-age")) {
                                try {
                                    long j5 = Long.parseLong(strSubstring);
                                    j3 = j5 <= 0 ? Long.MIN_VALUE : j5;
                                } catch (NumberFormatException e) {
                                    if (!Pattern.compile("-?\\d+").matcher(strSubstring).matches()) {
                                        throw e;
                                    }
                                    j3 = ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(strSubstring, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                }
                                z3 = true;
                            } else if (strSubstring5.equalsIgnoreCase("domain")) {
                                if (ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(strSubstring, ".", false)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                String str6 = ᛸᛶᲈᛳ.ᲈᛵᲇᛶ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(strSubstring, "."));
                                if (str6 == null) {
                                    throw new IllegalArgumentException();
                                }
                                str2 = str6;
                                z4 = false;
                            } else if (strSubstring5.equalsIgnoreCase("path")) {
                                strSubstring4 = strSubstring;
                            } else if (strSubstring5.equalsIgnoreCase("secure")) {
                                z = true;
                            } else if (strSubstring5.equalsIgnoreCase("httponly")) {
                                z2 = true;
                            } else if (strSubstring5.equalsIgnoreCase("samesite")) {
                                str3 = strSubstring;
                            }
                            i7 = i9 + 1;
                            c = ';';
                            c2 = '=';
                        }
                    } else {
                        r3 = null;
                    }
                } else {
                    r3 = null;
                }
            } else {
                r3 = null;
            }
            if (r3 != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(r3);
            }
        }
        List listUnmodifiableList2 = arrayList2 != null ? Collections.unmodifiableList(arrayList2) : null;
        if (listUnmodifiableList2 != null) {
            list = listUnmodifiableList2;
        }
        list.isEmpty();
    }

    public static final String ᲇᛲᛲᛳ(ᲀᛷᛴᛴ r4) {
        long j = r4.ᛸᛲᛵᲁ(ᲈᛵᲇᛶ);
        if (j == -1) {
            j = r4.ᛲᛲᛸᲈ;
        }
        if (j != 0) {
            return r4.ᛵᛷᛶ(j, ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
        }
        return null;
    }

    public static final boolean ᲇᛸᛵᛶ(ᲀᛷᛴᛴ r3) throws EOFException {
        boolean z = false;
        while (!r3.ᲈᛵᲇᛶ()) {
            byte b = r3.ᲇᛲᛲᛳ(0L);
            if (b != 44) {
                if (b != 32 && b != 9) {
                    break;
                }
                r3.ᲇᛸᛵᛶ();
            } else {
                r3.ᲇᛸᛵᛶ();
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f5 A[EDGE_INSN: B:69:0x00f5->B:57:0x00f5 BREAK  A[LOOP:2: B:20:0x0067->B:56:0x00f2], SYNTHETIC] */
    public static final void ᲈᛵᲇᛶ(ᲀᛷᛴᛴ r17, ArrayList arrayList) {
        String str;
        while (true) {
            String str2 = null;
            while (true) {
                if (str2 == null) {
                    ᲇᛸᛵᛶ(r17);
                    str2 = ᲇᛲᛲᛳ(r17);
                    if (str2 == null) {
                        return;
                    }
                }
                boolean z = ᲇᛸᛵᛶ(r17);
                String str3 = ᲇᛲᛲᛳ(r17);
                if (str3 == null) {
                    if (r17.ᲈᛵᲇᛶ()) {
                        arrayList.add(new ᛶᛷᛲᛶ(str2, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ));
                        return;
                    }
                    return;
                }
                int i = ᛷᲇᛱᛳ.ᛶᛲᲁᲀ(r17);
                boolean z2 = ᲇᛸᛵᛶ(r17);
                if (z || !(z2 || r17.ᲈᛵᲇᛶ())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int i2 = ᛷᲇᛱᛳ.ᛶᛲᲁᲀ(r17) + i;
                    while (true) {
                        if (str3 != null) {
                            if (i2 != 0) {
                                break;
                                break;
                            } else if (i2 <= 1) {
                                return;
                            } else {
                                return;
                            }
                        }
                        str3 = ᲇᛲᛲᛳ(r17);
                        if (!ᲇᛸᛵᛶ(r17)) {
                            i2 = ᛷᲇᛱᛳ.ᛶᛲᲁᲀ(r17);
                            if (i2 != 0) {
                                break;
                            }
                            if (i2 <= 1 || ᲇᛸᛵᛶ(r17)) {
                                return;
                            }
                            if (r17.ᲈᛵᲇᛶ() || r17.ᲇᛲᛲᛳ(0L) != 34) {
                                str = ᲇᛲᛲᛳ(r17);
                            } else {
                                if (r17.ᲇᛸᛵᛶ() != 34) {
                                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Failed requirement.");
                                    return;
                                }
                                ᲀᛷᛴᛴ r6 = new ᲀᛷᛴᛴ();
                                while (true) {
                                    long j = r17.ᛸᛲᛵᲁ(ᛶᛴᛵᲁ);
                                    if (j != -1) {
                                        if (r17.ᲇᛲᛲᛳ(j) == 34) {
                                            r6.ᛶᛲᲁᲀ(j, r17);
                                            r17.ᲇᛸᛵᛶ();
                                            str = r6.ᛸᛳᛶᲁ();
                                            break;
                                        } else if (r17.ᛲᛲᛸᲈ != j + 1) {
                                            r6.ᛶᛲᲁᲀ(j, r17);
                                            r17.ᲇᛸᛵᛶ();
                                            r6.ᛶᛲᲁᲀ(1L, r17);
                                        }
                                    }
                                    str = null;
                                    break;
                                }
                            }
                            if (str == null || ((String) linkedHashMap.put(str3, str)) != null) {
                                return;
                            }
                            if (!ᲇᛸᛵᛶ(r17) && !r17.ᲈᛵᲇᛶ()) {
                                return;
                            } else {
                                str3 = null;
                            }
                        } else {
                            break;
                        }
                    }
                    arrayList.add(new ᛶᛷᛲᛶ(str2, linkedHashMap));
                    str2 = str3;
                } else {
                    arrayList.add(new ᛶᛷᛲᛶ(str2, Collections.singletonMap(null, str3 + ᲇᛱᛴᛱ.ᛵᛱᛲᛴ(i, "="))));
                }
            }
        }
    }
}
