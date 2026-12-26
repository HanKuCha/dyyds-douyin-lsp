package yyds;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛴᛲ {
    public static final boolean[] ᛲᲀᛳᛶ;
    public static final boolean[] ᛳᲈᲁᛲ;
    public static final boolean[] ᛶᛱᛳᛸ;
    public static final boolean[] ᲁᛵᛵᛶ;
    public static final boolean[] ᲇᲈᛷᲈ;
    public int ᛲᛲᛸᲈ;
    public final boolean ᛲᛴᲁᛷ;
    public String ᛴᛱᛲᛵ;
    public final boolean ᛵᛷᛶ;
    public final boolean ᛵᲇᛴᲇ;
    public final boolean ᛶᛲᲁᲀ;
    public char ᛶᛴᛵᲁ;
    public final boolean ᛷᲈᛸᲀ;
    public final ᛳᲇᲈᛲ ᛸᛲᛵᲁ;
    public final boolean ᛸᛳᛱᛷ;
    public final boolean ᛸᛳᛶᲁ;
    public int ᛸᛴᲈᛳ;
    public final boolean ᲀᛵᛵᲁ;
    public final boolean ᲁᛱᲇᛳ;
    public final boolean ᲁᛵᲀᛵ;
    public final boolean ᲁᲈᛳᛸ;
    public final boolean ᲁᲈᲁᛶ;
    public String ᲇᛲᛲᛳ;
    public Object ᲇᛸᛵᛶ;
    public final boolean ᲇᲈᛱᛵ;
    public String ᲈᛴᛱᲇ;
    public int ᲈᛵᲇᛶ = 0;
    public final boolean ᲈᛶᛱᛳ;

    static {
        boolean[] zArr = new boolean[126];
        ᛶᛱᛳᛸ = zArr;
        boolean[] zArr2 = new boolean[126];
        ᲇᲈᛷᲈ = zArr2;
        boolean[] zArr3 = new boolean[126];
        ᛳᲈᲁᛲ = zArr3;
        boolean[] zArr4 = new boolean[126];
        ᛲᲀᛳᛶ = zArr4;
        boolean[] zArr5 = new boolean[126];
        ᲁᛵᛵᛶ = zArr5;
        zArr3[26] = true;
        zArr3[58] = true;
        zArr4[26] = true;
        zArr4[125] = true;
        zArr4[44] = true;
        zArr2[26] = true;
        zArr2[93] = true;
        zArr2[44] = true;
        zArr5[26] = true;
        zArr[58] = true;
        zArr[44] = true;
        zArr[26] = true;
        zArr[125] = true;
        zArr[93] = true;
    }

    public ᛵᛴᛲ(int i) {
        ᛳᲇᲈᛲ r1 = new ᛳᲇᲈᛲ((byte) 6);
        r1.ᲇᛲᛲᛳ = new char[15];
        r1.ᲈᛵᲇᛶ = -1;
        this.ᛸᛲᛵᲁ = r1;
        this.ᛸᛳᛱᛷ = (i & 4) > 0;
        this.ᲀᛵᛵᲁ = (i & 2) > 0;
        this.ᛷᲈᛸᲀ = (i & 1) > 0;
        this.ᛲᛴᲁᛷ = (i & 8) > 0;
        this.ᛵᛷᛶ = (i & 16) > 0;
        this.ᲁᲈᲁᛶ = (i & 32) > 0;
        this.ᲁᲈᛳᛸ = (i & 64) > 0;
        this.ᲇᲈᛱᛵ = (i & 128) > 0;
        this.ᛶᛲᲁᲀ = (i & 768) != 768;
        this.ᲁᛱᲇᛳ = (i & 512) == 0;
        this.ᛸᛳᛶᲁ = (i & 1024) > 0;
        this.ᲁᛵᲀᛵ = (i & 2048) > 0;
        this.ᲈᛶᛱᛳ = (i & 4096) > 0;
        this.ᛵᲇᛴᲇ = false;
    }

    public final Object ᛲᛲᛸᲈ(ᛶᛶᛲᛵ r5) throws ᛴᛷᛱᛷ {
        while (true) {
            char c = this.ᛶᛴᛵᲁ;
            if (c != '\t' && c != '\n') {
                boolean z = this.ᲀᛵᛵᲁ;
                boolean[] zArr = ᲁᛵᛵᛶ;
                switch (c) {
                    case '\r':
                    case ' ':
                        break;
                    case '\"':
                    case '\'':
                        ᛶᛲᲁᲀ();
                        return r5.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ);
                    case '-':
                        Object obj = ᲀᛵᛵᲁ(zArr);
                        this.ᲇᛸᛵᛶ = obj;
                        return r5.ᲈᛵᲇᛶ(obj);
                    case 'N':
                        ᛸᛳᛱᛷ(zArr);
                        if (!this.ᛸᛳᛱᛷ) {
                            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                        }
                        if ("NaN".equals(this.ᛴᛱᛲᛵ)) {
                            return r5.ᲈᛵᲇᛶ(Float.valueOf(Float.NaN));
                        }
                        if (z) {
                            return r5.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ);
                        }
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                    case '[':
                        return ᛴᛱᛲᛵ(r5);
                    case ']':
                    case '}':
                        break;
                    case 'f':
                        ᛸᛳᛱᛷ(zArr);
                        if ("false".equals(this.ᛴᛱᛲᛵ)) {
                            return r5.ᲈᛵᲇᛶ(Boolean.FALSE);
                        }
                        if (z) {
                            return r5.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ);
                        }
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                    case 'n':
                        ᛸᛳᛱᛷ(zArr);
                        if ("null".equals(this.ᛴᛱᛲᛵ)) {
                            return null;
                        }
                        if (z) {
                            return r5.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ);
                        }
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                    case 't':
                        ᛸᛳᛱᛷ(zArr);
                        if ("true".equals(this.ᛴᛱᛲᛵ)) {
                            return r5.ᲈᛵᲇᛶ(Boolean.TRUE);
                        }
                        if (z) {
                            return r5.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ);
                        }
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                    case '{':
                        return ᛷᲈᛸᲀ(r5);
                    default:
                        switch (c) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                Object obj2 = ᲀᛵᛵᲁ(zArr);
                                this.ᲇᛸᛵᛶ = obj2;
                                return r5.ᲈᛵᲇᛶ(obj2);
                            case ':':
                                break;
                            default:
                                ᛸᛳᛱᛷ(zArr);
                                if (z) {
                                    return r5.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ);
                                }
                                throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                        }
                        break;
                }
            }
            ᲇᛸᛵᛶ();
        }
        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
    }

    public final char ᛲᛴᲁᛷ(int i) throws ᛴᛷᛱᛷ {
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = i3 << 4;
            ᲇᛸᛵᛶ();
            char c = this.ᛶᛴᛵᲁ;
            if (c <= '9' && c >= '0') {
                i2 = c - '0';
            } else if (c <= 'F' && c >= 'A') {
                i2 = c - '7';
            } else {
                if (c < 'a' || c > 'f') {
                    if (c == 26) {
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 3, "EOF");
                    }
                    throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 4, Character.valueOf(this.ᛶᛴᛵᲁ));
                }
                i2 = c - 'W';
            }
            i3 = i2 + i5;
        }
        return (char) i3;
    }

    public final Object ᛴᛱᛲᛵ(ᛶᛶᛲᛵ r9) throws ᛴᛷᛱᛷ {
        char c;
        if (this.ᛶᛴᛵᲁ != '[') {
            throw new RuntimeException("Internal Error");
        }
        if (this.ᲈᛶᛱᛳ) {
            int i = this.ᲈᛵᲇᛶ + 1;
            this.ᲈᛵᲇᛶ = i;
            if (i > 400) {
                throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 7, Character.valueOf(this.ᛶᛴᛵᲁ));
            }
        }
        Object obj = r9.ᲇᛲᛲᛳ();
        ᲇᛸᛵᛶ();
        char c2 = this.ᛶᛴᛵᲁ;
        boolean z = this.ᲁᲈᛳᛸ;
        if (c2 == ',' && !z) {
            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
        }
        while (true) {
            boolean z2 = false;
            while (true) {
                c = this.ᛶᛴᛵᲁ;
                if (c != '\t' && c != '\n' && c != '\r') {
                    if (c == 26) {
                        if (!this.ᛵᲇᛴᲇ) {
                            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ - 1, 3, "EOF");
                        }
                        this.ᲈᛵᲇᛶ--;
                        return r9.ᲈᛵᲇᛶ(obj);
                    }
                    if (c != ' ') {
                        if (c != ',') {
                            break;
                        }
                        if (z2 && !z) {
                            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
                        }
                        ᲇᛸᛵᛶ();
                        z2 = true;
                    }
                }
                ᲇᛸᛵᛶ();
            }
            if (c != ':') {
                if (c == ']') {
                    if (z2 && !z) {
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
                    }
                    this.ᲈᛵᲇᛶ--;
                    ᲇᛸᛵᛶ();
                    return r9.ᲈᛵᲇᛶ(obj);
                }
                if (c != '}') {
                    r9.ᛶᛴᛵᲁ(obj, ᲁᲈᲁᛶ(r9, ᲇᲈᛷᲈ));
                }
            }
            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
        }
    }

    public final void ᛵᛷᛶ() {
        while (true) {
            char c = this.ᛶᛴᛵᲁ;
            if (c > ' ' || c == 26) {
                return;
            } else {
                ᲁᲈᛳᛸ();
            }
        }
    }

    public final void ᛶᛲᲁᲀ() throws ᛴᛷᛱᛷ {
        if (!this.ᛷᲈᛸᲀ && this.ᛶᛴᛵᲁ == '\'') {
            if (!this.ᲀᛵᛵᲁ) {
                throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
            }
            ᛸᛳᛱᛷ(ᛶᛱᛳᛸ);
            return;
        }
        int iIndexOf = this.ᲈᛴᛱᲇ.indexOf(this.ᛶᛴᛵᲁ, this.ᛲᛲᛸᲈ + 1);
        if (iIndexOf == -1) {
            if (!this.ᛵᲇᛴᲇ) {
                throw new ᛴᛷᛱᛷ(this.ᛸᛴᲈᛳ, 3, null);
            }
            ᲁᛱᲇᛳ();
            return;
        }
        String strSubstring = this.ᲈᛴᛱᲇ.substring(this.ᛲᛲᛸᲈ + 1, iIndexOf);
        this.ᛴᛱᛲᛵ = strSubstring;
        if (strSubstring.indexOf(92) != -1) {
            this.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ = -1;
            ᲁᛱᲇᛳ();
            return;
        }
        if (!this.ᛲᛴᲁᛷ) {
            int length = this.ᛴᛱᛲᛵ.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = this.ᛴᛱᛲᛵ.charAt(i);
                if (cCharAt >= 0) {
                    if (cCharAt <= 31) {
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ + i, 0, Character.valueOf(cCharAt));
                    }
                    if (cCharAt == 127 && this.ᛸᛳᛶᲁ) {
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ + i, 0, Character.valueOf(cCharAt));
                    }
                }
            }
        }
        this.ᛲᛲᛸᲈ = iIndexOf;
        ᲇᛸᛵᛶ();
    }

    public final void ᛶᛴᛵᲁ() throws ᛴᛷᛱᛷ {
        int length = this.ᛴᛱᛲᛵ.length();
        if (length != 1) {
            String str = this.ᛴᛱᛲᛵ;
            if (length == 2) {
                if (str.equals("00")) {
                    throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 6, this.ᛴᛱᛲᛵ);
                }
                return;
            }
            char cCharAt = str.charAt(0);
            char cCharAt2 = this.ᛴᛱᛲᛵ.charAt(1);
            if (cCharAt != '-') {
                if (cCharAt == '0' && cCharAt2 >= '0' && cCharAt2 <= '9') {
                    throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 6, this.ᛴᛱᛲᛵ);
                }
                return;
            }
            char cCharAt3 = this.ᛴᛱᛲᛵ.charAt(2);
            if (cCharAt2 == '0' && cCharAt3 >= '0' && cCharAt3 <= '9') {
                throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 6, this.ᛴᛱᛲᛵ);
            }
        }
    }

    public final Object ᛷᲈᛸᲀ(ᛶᛶᛲᛵ r14) throws ᛴᛷᛱᛷ {
        if (this.ᛶᛴᛵᲁ != '{') {
            throw new RuntimeException("Internal Error");
        }
        if (this.ᲈᛶᛱᛳ) {
            int i = this.ᲈᛵᲇᛶ + 1;
            this.ᲈᛵᲇᛶ = i;
            if (i > 400) {
                throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 7, Character.valueOf(this.ᛶᛴᛵᲁ));
            }
        }
        Object obj = r14.ᛸᛲᛵᲁ();
        boolean z = false;
        while (true) {
            ᲇᛸᛵᛶ();
            char c = this.ᛶᛴᛵᲁ;
            if (c != '\t' && c != '\n' && c != '\r' && c != ' ') {
                boolean z2 = this.ᲁᲈᛳᛸ;
                if (c != ',') {
                    if (c == ':' || c == '[' || c == ']' || c == '{') {
                        break;
                    }
                    if (c == '}') {
                        if (z && !z2) {
                            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
                        }
                        this.ᲈᛵᲇᛶ--;
                        ᲇᛸᛵᛶ();
                        return r14.ᲈᛵᲇᛶ(obj);
                    }
                    if (c == '\"' || c == '\'') {
                        ᛶᛲᲁᲀ();
                    } else {
                        ᛸᛳᛱᛷ(ᛳᲈᲁᛲ);
                        if (!this.ᲀᛵᛵᲁ) {
                            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                        }
                    }
                    String str = this.ᛴᛱᛲᛵ;
                    ᛵᛷᛶ();
                    char c2 = this.ᛶᛴᛵᲁ;
                    boolean z3 = this.ᛵᲇᛴᲇ;
                    if (c2 != ':') {
                        if (c2 != 26) {
                            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ - 1, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
                        }
                        if (!z3) {
                            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ - 1, 3, null);
                        }
                        this.ᲈᛵᲇᛶ--;
                        r14.ᲇᛸᛵᛶ(obj, str, null);
                        return r14.ᲈᛵᲇᛶ(obj);
                    }
                    int i2 = this.ᛲᛲᛸᲈ + 1;
                    this.ᛲᛲᛸᲈ = i2;
                    if (i2 >= this.ᛸᛴᲈᛳ) {
                        this.ᛶᛴᛵᲁ = (char) 26;
                        if (!this.ᛵᲇᛴᲇ) {
                            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ - 1, 3, "EOF");
                        }
                    } else {
                        this.ᛶᛴᛵᲁ = this.ᲈᛴᛱᲇ.charAt(i2);
                    }
                    this.ᲇᛲᛲᛳ = str;
                    r14.ᲇᛸᛵᛶ(obj, str, ᲁᲈᲁᛶ(r14, ᛲᲀᛳᛶ));
                    this.ᲇᛲᛲᛳ = null;
                    ᛵᛷᛶ();
                    char c3 = this.ᛶᛴᛵᲁ;
                    if (c3 == '}') {
                        this.ᲈᛵᲇᛶ--;
                        ᲇᛸᛵᛶ();
                        return r14.ᲈᛵᲇᛶ(obj);
                    }
                    if (c3 == 26) {
                        if (!z3) {
                            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ - 1, 3, null);
                        }
                        this.ᲈᛵᲇᛶ--;
                        return r14.ᲈᛵᲇᛶ(obj);
                    }
                    if (c3 != ',') {
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ - 1, 1, Character.valueOf(this.ᛶᛴᛵᲁ));
                    }
                } else if (z && !z2) {
                    throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
                }
                z = true;
            }
        }
        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
    }

    public final Object ᛸᛲᛵᲁ(String str, ᛶᛶᛲᛵ r4) throws ᛴᛷᛱᛷ {
        ᛸᲀᲈᛷ r0 = r4.ᛶᛴᛵᲁ;
        this.ᲈᛴᛱᲇ = str;
        this.ᛸᛴᲈᛳ = str.length();
        this.ᛲᛲᛸᲈ = -1;
        try {
            ᲇᛸᛵᛶ();
            Object obj = ᛲᛲᛸᲈ(r4);
            if (this.ᛶᛲᲁᲀ) {
                if (!this.ᲁᛱᲇᛳ) {
                    ᛵᛷᛶ();
                }
                if (this.ᛶᛴᛵᲁ != 26) {
                    throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ - 1, 1, Character.valueOf(this.ᛶᛴᛵᲁ));
                }
            }
            this.ᛴᛱᛲᛵ = null;
            this.ᲇᛸᛵᛶ = null;
            return obj;
        } catch (IOException e) {
            throw new ᛴᛷᛱᛷ(ᛴᛷᛱᛷ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, 2, e), e);
        }
    }

    public final void ᛸᛳᛱᛷ(boolean[] zArr) {
        int i = this.ᛲᛲᛸᲈ;
        ᲇᲈᛱᛵ(zArr);
        ᲇᛲᛲᛳ(i, this.ᛲᛲᛸᲈ);
    }

    public final Object ᲀᛵᛵᲁ(boolean[] zArr) throws ᛴᛷᛱᛷ {
        char c;
        int i;
        int i2;
        int i3 = this.ᛲᛲᛸᲈ;
        ᲇᛸᛵᛶ();
        while (true) {
            c = this.ᛶᛴᛵᲁ;
            if (c < '0' || c > '9') {
                break;
            }
            ᲁᲈᛳᛸ();
        }
        boolean z = this.ᲁᲈᲁᛶ;
        boolean z2 = this.ᲀᛵᛵᲁ;
        boolean z3 = true;
        if (c != '.' && c != 'E' && c != 'e') {
            ᛵᛷᛶ();
            char c2 = this.ᛶᛴᛵᲁ;
            if (c2 >= 0 && c2 < '~' && !zArr[c2] && c2 != 26) {
                ᲇᲈᛱᛵ(zArr);
                ᲇᛲᛲᛳ(i3, this.ᛲᛲᛸᲈ);
                if (z2) {
                    return this.ᛴᛱᛲᛵ;
                }
                throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
            }
            ᲇᛲᛲᛳ(i3, this.ᛲᛲᛸᲈ);
            String str = this.ᛴᛱᛲᛵ;
            int length = str.length();
            if (str.charAt(0) == '-') {
                if (!z && length >= 3 && str.charAt(1) == '0') {
                    throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 6, str);
                }
                i = 20;
                i2 = 1;
            } else {
                if (!z && length >= 2 && str.charAt(0) == '0') {
                    throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 6, str);
                }
                i = 19;
                i2 = 0;
            }
            int i4 = i2;
            if (length < i) {
                z3 = false;
            } else {
                if (length > i) {
                    return new BigInteger(str, 10);
                }
                length--;
            }
            long jCharAt = 0;
            while (i2 < length) {
                jCharAt = (jCharAt * 10) + ((long) ('0' - str.charAt(i2)));
                i2++;
            }
            if (z3) {
                if (jCharAt <= -922337203685477580L) {
                    if (jCharAt >= -922337203685477580L) {
                        if (i4 != 0) {
                        }
                    }
                    return new BigInteger(str, 10);
                }
                jCharAt = (jCharAt * 10) + ((long) ('0' - str.charAt(i2)));
            }
            boolean z4 = this.ᛵᛷᛶ;
            if (i4 != 0) {
                return (!z4 || jCharAt < -2147483648L) ? Long.valueOf(jCharAt) : Integer.valueOf((int) jCharAt);
            }
            long j = -jCharAt;
            return (!z4 || j > 2147483647L) ? Long.valueOf(j) : Integer.valueOf((int) j);
        }
        if (c == '.') {
            ᲇᛸᛵᛶ();
            while (true) {
                c = this.ᛶᛴᛵᲁ;
                if (c < '0' || c > '9') {
                    break;
                }
                ᲁᲈᛳᛸ();
            }
        }
        if (c != 'E' && c != 'e') {
            ᛵᛷᛶ();
            char c3 = this.ᛶᛴᛵᲁ;
            if (c3 < 0 || c3 >= '~' || zArr[c3] || c3 == 26) {
                ᲇᛲᛲᛳ(i3, this.ᛲᛲᛸᲈ);
                return ᲈᛵᲇᛶ();
            }
            ᲇᲈᛱᛵ(zArr);
            ᲇᛲᛲᛳ(i3, this.ᛲᛲᛸᲈ);
            if (z2) {
                return this.ᛴᛱᛲᛵ;
            }
            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
        }
        ᛳᲇᲈᛲ r1 = this.ᛸᛲᛵᲁ;
        r1.ᲇᛲᛲᛳ('E');
        ᲇᛸᛵᛶ();
        char c4 = this.ᛶᛴᛵᲁ;
        if (c4 != '+' && c4 != '-' && (c4 < '0' || c4 > '9')) {
            ᲇᲈᛱᛵ(zArr);
            ᲇᛲᛲᛳ(i3, this.ᛲᛲᛸᲈ);
            if (!z2) {
                throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
            }
            if (!z) {
                ᛶᛴᛵᲁ();
            }
            return this.ᛴᛱᛲᛵ;
        }
        r1.ᲇᛲᛲᛳ(c4);
        ᲇᛸᛵᛶ();
        while (true) {
            char c5 = this.ᛶᛴᛵᲁ;
            if (c5 < '0' || c5 > '9') {
                break;
            }
            ᲁᲈᛳᛸ();
        }
        ᛵᛷᛶ();
        char c6 = this.ᛶᛴᛵᲁ;
        if (c6 < 0 || c6 >= '~' || zArr[c6] || c6 == 26) {
            ᲇᛲᛲᛳ(i3, this.ᛲᛲᛸᲈ);
            return ᲈᛵᲇᛶ();
        }
        ᲇᲈᛱᛵ(zArr);
        ᲇᛲᛲᛳ(i3, this.ᛲᛲᛸᲈ);
        if (z2) {
            return this.ᛴᛱᛲᛵ;
        }
        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
    }

    public final void ᲁᛱᲇᛳ() throws ᛴᛷᛱᛷ {
        char c = this.ᛶᛴᛵᲁ;
        while (true) {
            ᲇᛸᛵᛶ();
            char c2 = this.ᛶᛴᛵᲁ;
            ᛳᲇᲈᛲ r3 = this.ᛸᛲᛵᲁ;
            if (c2 == '\"' || c2 == '\'') {
                if (c == c2) {
                    ᲇᛸᛵᛶ();
                    this.ᛴᛱᛲᛵ = r3.toString();
                    return;
                }
                r3.ᲇᛲᛲᛳ(c2);
            } else if (c2 != '\\') {
                boolean z = this.ᛲᛴᲁᛷ;
                if (c2 != 127) {
                    switch (c2) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case '\b':
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            if (!z) {
                                throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
                            }
                            continue;
                            break;
                        case 26:
                            if (!this.ᛵᲇᛴᲇ) {
                                throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ - 1, 3, null);
                            }
                            this.ᛴᛱᛲᛵ = r3.toString();
                            return;
                    }
                    r3.ᲇᛲᛲᛳ(c2);
                } else if (z) {
                    continue;
                } else {
                    if (this.ᛸᛳᛶᲁ) {
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
                    }
                    r3.ᲇᛲᛲᛳ(c2);
                }
            } else {
                ᲇᛸᛵᛶ();
                char c3 = this.ᛶᛴᛵᲁ;
                if (c3 == '\"') {
                    r3.ᲇᛲᛲᛳ('\"');
                } else if (c3 == '\'') {
                    r3.ᲇᛲᛲᛳ('\'');
                } else if (c3 == '/') {
                    r3.ᲇᛲᛲᛳ('/');
                } else if (c3 == '\\') {
                    r3.ᲇᛲᛲᛳ('\\');
                } else if (c3 == 'b') {
                    r3.ᲇᛲᛲᛳ('\b');
                } else if (c3 == 'f') {
                    r3.ᲇᛲᛲᛳ('\f');
                } else if (c3 == 'n') {
                    r3.ᲇᛲᛲᛳ('\n');
                } else if (c3 == 'r') {
                    r3.ᲇᛲᛲᛳ('\r');
                } else if (c3 == 'x') {
                    r3.ᲇᛲᛲᛳ(ᛲᛴᲁᛷ(2));
                } else if (c3 == 't') {
                    r3.ᲇᛲᛲᛳ('\t');
                } else if (c3 == 'u') {
                    r3.ᲇᛲᛲᛳ(ᛲᛴᲁᛷ(4));
                }
            }
        }
    }

    public final void ᲁᲈᛳᛸ() {
        int i = this.ᛲᛲᛸᲈ + 1;
        this.ᛲᛲᛸᲈ = i;
        if (i >= this.ᛸᛴᲈᛳ) {
            this.ᛶᛴᛵᲁ = (char) 26;
        } else {
            this.ᛶᛴᛵᲁ = this.ᲈᛴᛱᲇ.charAt(i);
        }
    }

    public final Object ᲁᲈᲁᛶ(ᛶᛶᛲᛵ r4, boolean[] zArr) throws ᛴᛷᛱᛷ {
        while (true) {
            char c = this.ᛶᛴᛵᲁ;
            if (c != '\t' && c != '\n') {
                boolean z = this.ᲀᛵᛵᲁ;
                switch (c) {
                    case '\r':
                    case ' ':
                        break;
                    case 26:
                        if (this.ᛵᲇᛴᲇ) {
                            return null;
                        }
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ - 1, 3, "EOF");
                    case '\"':
                    case '\'':
                        ᛶᛲᲁᲀ();
                        return this.ᛴᛱᛲᛵ;
                    case '-':
                        return ᲀᛵᛵᲁ(zArr);
                    case 'N':
                        ᛸᛳᛱᛷ(zArr);
                        if (!this.ᛸᛳᛱᛷ) {
                            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                        }
                        if ("NaN".equals(this.ᛴᛱᛲᛵ)) {
                            return Float.valueOf(Float.NaN);
                        }
                        if (z) {
                            return this.ᛴᛱᛲᛵ;
                        }
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                    case '[':
                        return ᛴᛱᛲᛵ(r4.ᛴᛱᛲᛵ(this.ᲇᛲᛲᛳ));
                    case ']':
                    case '}':
                        break;
                    case 'f':
                        ᛸᛳᛱᛷ(zArr);
                        if ("false".equals(this.ᛴᛱᛲᛵ)) {
                            return Boolean.FALSE;
                        }
                        if (z) {
                            return this.ᛴᛱᛲᛵ;
                        }
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                    case 'n':
                        ᛸᛳᛱᛷ(zArr);
                        if ("null".equals(this.ᛴᛱᛲᛵ)) {
                            return null;
                        }
                        if (z) {
                            return this.ᛴᛱᛲᛵ;
                        }
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                    case 't':
                        ᛸᛳᛱᛷ(zArr);
                        if ("true".equals(this.ᛴᛱᛲᛵ)) {
                            return Boolean.TRUE;
                        }
                        if (z) {
                            return this.ᛴᛱᛲᛵ;
                        }
                        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                    case '{':
                        return ᛷᲈᛸᲀ(r4.ᛲᛲᛸᲈ(this.ᲇᛲᛲᛳ));
                    default:
                        switch (c) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                return ᲀᛵᛵᲁ(zArr);
                            case ':':
                                break;
                            default:
                                ᛸᛳᛱᛷ(zArr);
                                if (z) {
                                    return this.ᛴᛱᛲᛵ;
                                }
                                throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
                        }
                        break;
                }
            }
            ᲇᛸᛵᛶ();
        }
        throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 0, Character.valueOf(this.ᛶᛴᛵᲁ));
    }

    public final void ᲇᛲᛲᛳ(int i, int i2) {
        while (i < i2 - 1 && Character.isWhitespace(this.ᲈᛴᛱᲇ.charAt(i))) {
            i++;
        }
        while (true) {
            int i3 = i2 - 1;
            if (i3 <= i || !Character.isWhitespace(this.ᲈᛴᛱᲇ.charAt(i3))) {
                break;
            } else {
                i2--;
            }
        }
        this.ᛴᛱᛲᛵ = this.ᲈᛴᛱᲇ.substring(i, i2);
    }

    public final void ᲇᛸᛵᛶ() {
        int i = this.ᛲᛲᛸᲈ + 1;
        this.ᛲᛲᛸᲈ = i;
        if (i >= this.ᛸᛴᲈᛳ) {
            this.ᛶᛴᛵᲁ = (char) 26;
        } else {
            this.ᛶᛴᛵᲁ = this.ᲈᛴᛱᲇ.charAt(i);
        }
    }

    public final void ᲇᲈᛱᛵ(boolean[] zArr) {
        while (true) {
            char c = this.ᛶᛴᛵᲁ;
            if (c == 26) {
                return;
            }
            if (c >= 0 && c < '~' && zArr[c]) {
                return;
            } else {
                ᲁᲈᛳᛸ();
            }
        }
    }

    public final Number ᲈᛵᲇᛶ() throws ᛴᛷᛱᛷ {
        if (!this.ᲁᲈᲁᛶ) {
            ᛶᛴᛵᲁ();
        }
        try {
            boolean z = this.ᲇᲈᛱᛵ;
            String str = this.ᛴᛱᛲᛵ;
            if (!z) {
                return Float.valueOf(Float.parseFloat(str));
            }
            if (str.length() <= 18) {
                return Double.valueOf(Double.parseDouble(this.ᛴᛱᛲᛵ));
            }
            if (!this.ᲁᛵᲀᛵ) {
                double d = Double.parseDouble(this.ᛴᛱᛲᛵ);
                String strValueOf = String.valueOf(d);
                String str2 = this.ᛴᛱᛲᛵ;
                char[] charArray = strValueOf.toCharArray();
                char[] charArray2 = str2.toCharArray();
                if (charArray.length <= charArray2.length) {
                    int i = 0;
                    for (char c : charArray) {
                        if (c < '0' || c > '9') {
                            char c2 = charArray2[i];
                            if (c2 < '0' || c2 > '9') {
                                int i2 = i + 1;
                                i = charArray2[i2] == '+' ? i + 2 : i2;
                            }
                        } else if (c == charArray2[i]) {
                            i++;
                        }
                    }
                    if (i == charArray2.length) {
                        return Double.valueOf(d);
                    }
                }
            }
            return new BigDecimal(this.ᛴᛱᛲᛵ);
        } catch (NumberFormatException unused) {
            throw new ᛴᛷᛱᛷ(this.ᛲᛲᛸᲈ, 1, this.ᛴᛱᛲᛵ);
        }
    }
}
