package yyds;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᛳᛱ implements Closeable {
    public String ᛲᛴᲁᛷ;
    public final StringReader ᛴᛱᛲᛵ;
    public long ᛶᛲᲁᲀ;
    public String[] ᛸᛳᛶᲁ;
    public int ᲁᛱᲇᛳ;
    public int[] ᲁᛵᲀᛵ;
    public int[] ᲇᲈᛱᛵ;
    public int ᲈᛶᛱᛳ = 2;
    public final char[] ᛲᛲᛸᲈ = new char[1024];
    public int ᲁᲈᲁᛶ = 0;
    public int ᛸᛳᛱᛷ = 0;
    public int ᲀᛵᛵᲁ = 0;
    public int ᛷᲈᛸᲀ = 0;
    public byte ᲁᲈᛳᛸ = 0;
    public int ᛵᛷᛶ = 1;

    static {
        ᲁᛷᛱᲀ.ᛲᛲᛸᲈ = new ᲁᛷᛱᲀ((byte) 6);
    }

    public ᛳᛷᛳᛱ(StringReader stringReader) {
        int[] iArr = new int[32];
        this.ᲇᲈᛱᛵ = iArr;
        iArr[0] = 6;
        this.ᛸᛳᛶᲁ = new String[32];
        this.ᲁᛵᲀᛵ = new int[32];
        this.ᛴᛱᛲᛵ = stringReader;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.ᲁᲈᛳᛸ = (byte) 0;
        this.ᲇᲈᛱᛵ[0] = 8;
        this.ᛵᛷᛶ = 1;
        this.ᛴᛱᛲᛵ.close();
    }

    public final String toString() {
        return ᛳᛷᛳᛱ.class.getSimpleName().concat(ᛸᛳᛶᲁ());
    }

    public final String ᛱᛸᛷᛸ() throws IOException {
        String str;
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        if (i == 14) {
            str = ᲁᛱᲀᲈ();
        } else if (i == 12) {
            str = ᛶᲈᛸ('\'');
        } else {
            if (i != 13) {
                throw ᛶᛱᛸᛲ("a name");
            }
            str = ᛶᲈᛸ('\"');
        }
        this.ᲁᲈᛳᛸ = (byte) 0;
        this.ᛸᛳᛶᲁ[this.ᛵᛷᛶ - 1] = str;
        return str;
    }

    public final String ᛲᛴᲁᛷ(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.ᛵᛷᛶ;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.ᲇᲈᛱᛵ[i];
            switch (i3) {
                case 1:
                case 2:
                    int i4 = this.ᲁᛵᲀᛵ[i];
                    if (z && i4 > 0 && i == i2 - 1) {
                        i4--;
                    }
                    sb.append('[');
                    sb.append(i4);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.ᛸᛳᛶᲁ[i];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i3, "Unknown scope value: "));
            }
            i++;
        }
    }

    public final void ᛳᲁᲇ(String str) throws ᲇᲇᲁᲀ {
        throw new ᲇᲇᲁᲀ(str + ᛸᛳᛶᲁ() + "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json");
    }

    public final int ᛳᲈᲁᛲ() throws IOException {
        String str;
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        if (i == 15) {
            long j = this.ᛶᛲᲁᲀ;
            int i2 = (int) j;
            if (j == i2) {
                this.ᲁᲈᛳᛸ = (byte) 0;
                int[] iArr = this.ᲁᛵᲀᛵ;
                int i3 = this.ᛵᛷᛶ - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + this.ᛶᛲᲁᲀ + ᛸᛳᛶᲁ());
        }
        if (i == 16) {
            this.ᛲᛴᲁᛷ = new String(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᲁᛱᲇᛳ);
            this.ᲁᲈᲁᛶ += this.ᲁᛱᲇᛳ;
        } else {
            if (i != 8 && i != 9 && i != 10) {
                throw ᛶᛱᛸᛲ("an int");
            }
            if (i == 10) {
                str = ᲁᛱᲀᲈ();
                this.ᛲᛴᲁᛷ = str;
            } else {
                str = ᛶᲈᛸ(i == 8 ? '\'' : '\"');
                this.ᛲᛴᲁᛷ = str;
            }
            ᛸᛲᲁᲀ(str);
            try {
                int i4 = Integer.parseInt(this.ᛲᛴᲁᛷ);
                this.ᲁᲈᛳᛸ = (byte) 0;
                int[] iArr2 = this.ᲁᛵᲀᛵ;
                int i5 = this.ᛵᛷᛶ - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return i4;
            } catch (NumberFormatException unused) {
            }
        }
        this.ᲁᲈᛳᛸ = (byte) 11;
        double d = Double.parseDouble(this.ᛲᛴᲁᛷ);
        int i6 = (int) d;
        if (i6 == d) {
            this.ᛲᛴᲁᛷ = null;
            this.ᲁᲈᛳᛸ = (byte) 0;
            int[] iArr3 = this.ᲁᛵᲀᛵ;
            int i7 = this.ᛵᛷᛶ - 1;
            iArr3[i7] = iArr3[i7] + 1;
            return i6;
        }
        throw new NumberFormatException("Expected an int but was " + this.ᛲᛴᲁᛷ + ᛸᛳᛶᲁ());
    }

    public final void ᛴᛱᛲᛵ() throws IOException {
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        if (i != 4) {
            throw ᛶᛱᛸᛲ("END_ARRAY");
        }
        int i2 = this.ᛵᛷᛶ;
        this.ᛵᛷᛶ = i2 - 1;
        int[] iArr = this.ᲁᛵᲀᛵ;
        int i3 = i2 - 2;
        iArr[i3] = iArr[i3] + 1;
        this.ᲁᲈᛳᛸ = (byte) 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void ᛴᛸᲁᛷ() throws IOException {
        int i = 0;
        do {
            int i2 = this.ᲁᲈᛳᛸ;
            if (i2 == 0) {
                i2 = ᲇᛸᛵᛶ();
            }
            switch (i2) {
                case 1:
                    ᛵᛱᛲᛴ(3);
                    i++;
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.ᛸᛳᛶᲁ[this.ᛵᛷᛶ - 1] = null;
                    }
                    this.ᛵᛷᛶ--;
                    i--;
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 3:
                    ᛵᛱᛲᛴ(1);
                    i++;
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 4:
                    this.ᛵᛷᛶ--;
                    i--;
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 8:
                    ᲇᛱᲈᛵ('\'');
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 9:
                    ᲇᛱᲈᛵ('\"');
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 10:
                    ᛶᛵ();
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 12:
                    ᲇᛱᲈᛵ('\'');
                    if (i == 0) {
                        this.ᛸᛳᛶᲁ[this.ᛵᛷᛶ - 1] = "<skipped>";
                    }
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 13:
                    ᲇᛱᲈᛵ('\"');
                    if (i == 0) {
                        this.ᛸᛳᛶᲁ[this.ᛵᛷᛶ - 1] = "<skipped>";
                    }
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 14:
                    ᛶᛵ();
                    if (i == 0) {
                        this.ᛸᛳᛶᲁ[this.ᛵᛷᛶ - 1] = "<skipped>";
                    }
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 16:
                    this.ᲁᲈᲁᛶ += this.ᲁᛱᲇᛳ;
                    this.ᲁᲈᛳᛸ = (byte) 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.ᲁᛵᲀᛵ;
        int i3 = this.ᛵᛷᛶ - 1;
        iArr[i3] = iArr[i3] + 1;
    }

    public final void ᛵᛱᛲᛴ(int i) throws ᲇᲇᲁᲀ {
        int i2 = this.ᛵᛷᛶ;
        if (i2 - 1 >= 255) {
            throw new ᲇᲇᲁᲀ("Nesting limit 255 reached".concat(ᛸᛳᛶᲁ()));
        }
        int[] iArr = this.ᲇᲈᛱᛵ;
        if (i2 == iArr.length) {
            int i3 = i2 << 1;
            this.ᲇᲈᛱᛵ = Arrays.copyOf(iArr, i3);
            this.ᲁᛵᲀᛵ = Arrays.copyOf(this.ᲁᛵᲀᛵ, i3);
            this.ᛸᛳᛶᲁ = (String[]) Arrays.copyOf(this.ᛸᛳᛶᲁ, i3);
        }
        int[] iArr2 = this.ᲇᲈᛱᛵ;
        int i4 = this.ᛵᛷᛶ;
        this.ᛵᛷᛶ = i4 + 1;
        iArr2[i4] = i;
    }

    public final boolean ᛵᛷᛶ(char c) throws ᲇᲇᲁᲀ {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        ᛸᛲᛵᲁ();
        return false;
    }

    public final String ᛵᛸᛵᛴ() {
        String str;
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        if (i == 10) {
            str = ᲁᛱᲀᲈ();
        } else if (i == 8) {
            str = ᛶᲈᛸ('\'');
        } else if (i == 9) {
            str = ᛶᲈᛸ('\"');
        } else if (i == 11) {
            str = this.ᛲᛴᲁᛷ;
            this.ᛲᛴᲁᛷ = null;
        } else if (i == 15) {
            str = Long.toString(this.ᛶᛲᲁᲀ);
        } else {
            if (i != 16) {
                throw ᛶᛱᛸᛲ("a string");
            }
            str = new String(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᲁᛱᲇᛳ);
            this.ᲁᲈᲁᛶ += this.ᲁᛱᲇᛳ;
        }
        this.ᲁᲈᛳᛸ = (byte) 0;
        int[] iArr = this.ᲁᛵᲀᛵ;
        int i2 = this.ᛵᛷᛶ - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    public final double ᛶᛱᛳᛸ() throws IOException {
        char c;
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        if (i == 15) {
            this.ᲁᲈᛳᛸ = (byte) 0;
            int[] iArr = this.ᲁᛵᲀᛵ;
            int i2 = this.ᛵᛷᛶ - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.ᛶᛲᲁᲀ;
        }
        if (i == 16) {
            this.ᛲᛴᲁᛷ = new String(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᲁᛱᲇᛳ);
            this.ᲁᲈᲁᛶ += this.ᲁᛱᲇᛳ;
        } else {
            if (i == 8) {
                c = '\'';
            } else if (i == 9) {
                c = '\"';
            } else if (i == 10) {
                this.ᛲᛴᲁᛷ = ᲁᛱᲀᲈ();
            } else if (i != 11) {
                throw ᛶᛱᛸᛲ("a double");
            }
            this.ᛲᛴᲁᛷ = ᛶᲈᛸ(c);
        }
        this.ᲁᲈᛳᛸ = (byte) 11;
        double d = Double.parseDouble(this.ᛲᛴᲁᛷ);
        if (this.ᲈᛶᛱᛳ != 1 && (Double.isNaN(d) || Double.isInfinite(d))) {
            ᛳᲁᲇ("JSON forbids NaN and infinities: " + d);
            throw null;
        }
        this.ᛲᛴᲁᛷ = null;
        this.ᲁᲈᛳᛸ = (byte) 0;
        int[] iArr2 = this.ᲁᛵᲀᛵ;
        int i3 = this.ᛵᛷᛶ - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return d;
    }

    public final IllegalStateException ᛶᛱᛸᛲ(String str) {
        String str2 = ᛷᲀᛴᛱ() == 9 ? "adapter-not-null-safe" : "unexpected-json-structure";
        StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("Expected ", str, " but was ");
        sb.append(ᲁᛴᛸᛱ.ᛳᲈᲁᛲ(ᛷᲀᛴᛱ()));
        sb.append(ᛸᛳᛶᲁ());
        sb.append("\nSee ");
        sb.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(str2));
        return new IllegalStateException(sb.toString());
    }

    public final char ᛶᛲᲈᲈ() throws ᲇᲇᲁᲀ {
        int i;
        if (this.ᲁᲈᲁᛶ == this.ᛸᛳᛱᛷ && !ᲁᛱᲇᛳ(1)) {
            ᛳᲁᲇ("Unterminated escape sequence");
            throw null;
        }
        int i2 = this.ᲁᲈᲁᛶ;
        int i3 = i2 + 1;
        this.ᲁᲈᲁᛶ = i3;
        char[] cArr = this.ᛲᛲᛸᲈ;
        char c = cArr[i2];
        if (c != '\n') {
            if (c != '\"') {
                if (c != '\'') {
                    if (c != '/' && c != '\\') {
                        if (c == 'b') {
                            return '\b';
                        }
                        if (c == 'f') {
                            return '\f';
                        }
                        if (c == 'n') {
                            return '\n';
                        }
                        if (c == 'r') {
                            return '\r';
                        }
                        if (c == 't') {
                            return '\t';
                        }
                        if (c != 'u') {
                            ᛳᲁᲇ("Invalid escape sequence");
                            throw null;
                        }
                        if (i2 + 5 > this.ᛸᛳᛱᛷ && !ᲁᛱᲇᛳ(4)) {
                            ᛳᲁᲇ("Unterminated escape sequence");
                            throw null;
                        }
                        int i4 = this.ᲁᲈᲁᛶ;
                        int i5 = i4 + 4;
                        int i6 = 0;
                        while (i4 < i5) {
                            char c2 = cArr[i4];
                            int i7 = i6 << 4;
                            if (c2 >= '0' && c2 <= '9') {
                                i = c2 - '0';
                            } else if (c2 >= 'a' && c2 <= 'f') {
                                i = c2 - 'W';
                            } else {
                                if (c2 < 'A' || c2 > 'F') {
                                    ᛳᲁᲇ("Malformed Unicode escape \\u".concat(new String(cArr, this.ᲁᲈᲁᛶ, 4)));
                                    throw null;
                                }
                                i = c2 - '7';
                            }
                            i6 = i + i7;
                            i4++;
                        }
                        this.ᲁᲈᲁᛶ += 4;
                        return (char) i6;
                    }
                }
            }
            return c;
        }
        if (this.ᲈᛶᛱᛳ == 3) {
            ᛳᲁᲇ("Cannot escape a newline character in strict mode");
            throw null;
        }
        this.ᲀᛵᛵᲁ++;
        this.ᛷᲈᛸᲀ = i3;
        if (this.ᲈᛶᛱᛳ == 3) {
            ᛳᲁᲇ("Invalid escaped character \"'\" in strict mode");
            throw null;
        }
        return c;
    }

    public final void ᛶᛵ() throws ᲇᲇᲁᲀ {
        do {
            int i = 0;
            while (true) {
                int i2 = this.ᲁᲈᲁᛶ + i;
                if (i2 < this.ᛸᛳᛱᛷ) {
                    char c = this.ᛲᛲᛸᲈ[i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        ᛸᛲᛵᲁ();
                    }
                    this.ᲁᲈᲁᛶ += i;
                    return;
                }
                this.ᲁᲈᲁᛶ = i2;
            }
        } while (ᲁᛱᲇᛳ(1));
    }

    public final String ᛶᲈᛸ(char c) throws ᲇᲇᲁᲀ {
        int i;
        char[] cArr;
        StringBuilder sb = null;
        do {
            int i2 = this.ᲁᲈᲁᛶ;
            int i3 = this.ᛸᛳᛱᛷ;
            while (true) {
                int i4 = i3;
                i = i2;
                while (true) {
                    cArr = this.ᛲᛲᛸᲈ;
                    if (i2 < i4) {
                        int i5 = i2 + 1;
                        char c2 = cArr[i2];
                        if (this.ᲈᛶᛱᛳ == 3 && c2 < ' ') {
                            ᛳᲁᲇ("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                            throw null;
                        }
                        if (c2 == c) {
                            this.ᲁᲈᲁᛶ = i5;
                            int i6 = (i5 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i6);
                            }
                            sb.append(cArr, i, i6);
                            return sb.toString();
                        }
                        if (c2 == '\\') {
                            this.ᲁᲈᲁᛶ = i5;
                            int i7 = i5 - i;
                            int i8 = i7 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i7 << 1, 16));
                            }
                            sb.append(cArr, i, i8);
                            sb.append(ᛶᛲᲈᲈ());
                            i2 = this.ᲁᲈᲁᛶ;
                            i3 = this.ᛸᛳᛱᛷ;
                        } else {
                            if (c2 == '\n') {
                                this.ᲀᛵᛵᲁ++;
                                this.ᛷᲈᛸᲀ = i5;
                            }
                            i2 = i5;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i2 - i) << 1, 16));
            }
            sb.append(cArr, i, i2 - i);
            this.ᲁᲈᲁᛶ = i2;
        } while (ᲁᛱᲇᛳ(1));
        ᛳᲁᲇ("Unterminated string");
        throw null;
    }

    public final int ᛷᲀᛴᛱ() throws IOException {
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        switch (i) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final void ᛸᛲᛵᲁ() throws ᲇᲇᲁᲀ {
        if (this.ᲈᛶᛱᛳ == 1) {
            return;
        }
        ᛳᲁᲇ("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        throw null;
    }

    public final void ᛸᛲᲁᲀ(String str) throws ᲇᲇᲁᲀ {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) > 127) {
                ᛳᲁᲇ("String contains non-ASCII characters: ".concat(str));
                throw null;
            }
        }
    }

    public final String ᛸᛳᛶᲁ() {
        return " at line " + (this.ᲀᛵᛵᲁ + 1) + " column " + ((this.ᲁᲈᲁᛶ - this.ᛷᲈᛸᲀ) + 1) + " path " + ᛲᛴᲁᛷ(false);
    }

    public final boolean ᛸᛴᲈᛳ() throws IOException {
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        if (i == 5) {
            this.ᲁᲈᛳᛸ = (byte) 0;
            int[] iArr = this.ᲁᛵᲀᛵ;
            int i2 = this.ᛵᛷᛶ - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (i != 6) {
            throw ᛶᛱᛸᛲ("a boolean");
        }
        this.ᲁᲈᛳᛸ = (byte) 0;
        int[] iArr2 = this.ᲁᛵᲀᛵ;
        int i3 = this.ᛵᛷᛶ - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return false;
    }

    public final void ᲀᛵᛵᲁ() throws IOException {
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        if (i != 2) {
            throw ᛶᛱᛸᛲ("END_OBJECT");
        }
        int i2 = this.ᛵᛷᛶ;
        int i3 = i2 - 1;
        this.ᛵᛷᛶ = i3;
        this.ᛸᛳᛶᲁ[i3] = null;
        int[] iArr = this.ᲁᛵᲀᛵ;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.ᲁᲈᛳᛸ = (byte) 0;
    }

    public final void ᲀᲈᛳᲁ() throws IOException {
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        if (i != 7) {
            throw ᛶᛱᛸᛲ("null");
        }
        this.ᲁᲈᛳᛸ = (byte) 0;
        int[] iArr = this.ᲁᛵᲀᛵ;
        int i2 = this.ᛵᛷᛶ - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    public final String ᲁᛱᲀᲈ() throws ᲇᲇᲁᲀ {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.ᲁᲈᲁᛶ + i2;
                int i4 = this.ᛸᛳᛱᛷ;
                char[] cArr = this.ᛲᛲᛸᲈ;
                if (i3 < i4) {
                    char c = cArr[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        ᛸᛲᛵᲁ();
                    }
                    i = i2;
                } else if (i2 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(cArr, this.ᲁᲈᲁᛶ, i2);
                    this.ᲁᲈᲁᛶ += i2;
                    if (!ᲁᛱᲇᛳ(1)) {
                    }
                } else if (!ᲁᛱᲇᛳ(i2 + 1)) {
                    i = i2;
                }
                int i5 = this.ᲁᲈᲁᛶ;
                if (sb == null) {
                    string = new String(cArr, i5, i);
                } else {
                    sb.append(cArr, i5, i);
                    string = sb.toString();
                }
                this.ᲁᲈᲁᛶ += i;
                return string;
            }
        }
    }

    public final boolean ᲁᛱᲇᛳ(int i) throws IOException {
        int i2;
        int i3;
        int i4 = this.ᛷᲈᛸᲀ;
        int i5 = this.ᲁᲈᲁᛶ;
        this.ᛷᲈᛸᲀ = i4 - i5;
        int i6 = this.ᛸᛳᛱᛷ;
        char[] cArr = this.ᛲᛲᛸᲈ;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.ᛸᛳᛱᛷ = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.ᛸᛳᛱᛷ = 0;
        }
        this.ᲁᲈᲁᛶ = 0;
        do {
            int i8 = this.ᛸᛳᛱᛷ;
            int i9 = this.ᛴᛱᛲᛵ.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.ᛸᛳᛱᛷ + i9;
            this.ᛸᛳᛱᛷ = i2;
            if (this.ᲀᛵᛵᲁ == 0 && (i3 = this.ᛷᲈᛸᲀ) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.ᲁᲈᲁᛶ++;
                this.ᛷᲈᛸᲀ = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public final void ᲁᛳᛵᲀ() {
        char c;
        do {
            if (this.ᲁᲈᲁᛶ >= this.ᛸᛳᛱᛷ && !ᲁᛱᲇᛳ(1)) {
                return;
            }
            int i = this.ᲁᲈᲁᛶ;
            int i2 = i + 1;
            this.ᲁᲈᲁᛶ = i2;
            c = this.ᛲᛲᛸᲈ[i];
            if (c == '\n') {
                this.ᲀᛵᛵᲁ++;
                this.ᛷᲈᛸᲀ = i2;
                return;
            }
        } while (c != '\r');
    }

    public final void ᲇᛱᲈᛵ(char c) throws ᲇᲇᲁᲀ {
        do {
            int i = this.ᲁᲈᲁᛶ;
            int i2 = this.ᛸᛳᛱᛷ;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = this.ᛲᛲᛸᲈ[i];
                if (c2 == c) {
                    this.ᲁᲈᲁᛶ = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.ᲁᲈᲁᛶ = i3;
                    ᛶᛲᲈᲈ();
                    i = this.ᲁᲈᲁᛶ;
                    i2 = this.ᛸᛳᛱᛷ;
                } else {
                    if (c2 == '\n') {
                        this.ᲀᛵᛵᲁ++;
                        this.ᛷᲈᛸᲀ = i3;
                    }
                    i = i3;
                }
            }
            this.ᲁᲈᲁᛶ = i;
        } while (ᲁᛱᲇᛳ(1));
        ᛳᲁᲇ("Unterminated string");
        throw null;
    }

    public final void ᲇᛲᛲᛳ() throws IOException {
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        if (i != 1) {
            throw ᛶᛱᛸᛲ("BEGIN_OBJECT");
        }
        ᛵᛱᛲᛴ(3);
        this.ᲁᲈᛳᛸ = (byte) 0;
    }

    public final int ᲇᛵᲀᛷ(boolean z) throws IOException {
        int i = this.ᲁᲈᲁᛶ;
        int i2 = this.ᛸᛳᛱᛷ;
        while (true) {
            if (i == i2) {
                this.ᲁᲈᲁᛶ = i;
                if (!ᲁᛱᲇᛳ(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(ᛸᛳᛶᲁ()));
                    }
                    return -1;
                }
                i = this.ᲁᲈᲁᛶ;
                i2 = this.ᛸᛳᛱᛷ;
            }
            int i3 = i + 1;
            char[] cArr = this.ᛲᛲᛸᲈ;
            char c = cArr[i];
            if (c == '\n') {
                this.ᲀᛵᛵᲁ++;
                this.ᛷᲈᛸᲀ = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.ᲁᲈᲁᛶ = i3;
                    if (i3 == i2) {
                        this.ᲁᲈᲁᛶ = i;
                        boolean z2 = ᲁᛱᲇᛳ(2);
                        this.ᲁᲈᲁᛶ++;
                        if (z2) {
                        }
                        return c;
                    }
                    ᛸᛲᛵᲁ();
                    int i4 = this.ᲁᲈᲁᛶ;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.ᲁᲈᲁᛶ = i4 + 1;
                        while (true) {
                            if (this.ᲁᲈᲁᛶ + 2 > this.ᛸᛳᛱᛷ && !ᲁᛱᲇᛳ(2)) {
                                ᛳᲁᲇ("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.ᲁᲈᲁᛶ;
                            if (cArr[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    int i7 = this.ᲁᲈᲁᛶ;
                                    if (i6 >= 2) {
                                        i = i7 + 2;
                                        i2 = this.ᛸᛳᛱᛷ;
                                        break;
                                    }
                                    if (cArr[i7 + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.ᲀᛵᛵᲁ++;
                                this.ᛷᲈᛸᲀ = i5 + 1;
                            }
                            this.ᲁᲈᲁᛶ++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.ᲁᲈᲁᛶ = i4 + 1;
                        ᲁᛳᛵᲀ();
                        i = this.ᲁᲈᲁᛶ;
                        i2 = this.ᛸᛳᛱᛷ;
                    }
                } else {
                    if (c != '#') {
                        this.ᲁᲈᲁᛶ = i3;
                        return c;
                    }
                    this.ᲁᲈᲁᛶ = i3;
                    ᛸᛲᛵᲁ();
                    ᲁᛳᛵᲀ();
                    i = this.ᲁᲈᲁᛶ;
                    i2 = this.ᛸᛳᛱᛷ;
                }
            }
            i = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0177 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x0178  */
    /* JADX WARN: Code duplicated, block: B:115:0x0189  */
    /* JADX WARN: Code duplicated, block: B:117:0x018c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0199  */
    /* JADX WARN: Code duplicated, block: B:122:0x019d A[PHI: r1 r10
  0x019d: PHI (r1v56 int) = (r1v55 int), (r1v72 int) binds: [B:114:0x0187, B:121:0x0199] A[DONT_GENERATE, DONT_INLINE]
  0x019d: PHI (r10v6 int) = (r10v5 int), (r10v7 int) binds: [B:114:0x0187, B:121:0x0199] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:162:0x0211  */
    /* JADX WARN: Code duplicated, block: B:163:0x0213  */
    /* JADX WARN: Code duplicated, block: B:174:0x0233 A[DONT_INVERT, PHI: r8
  0x0233: PHI (r8v19 char) = (r8v18 char), (r8v20 char) binds: [B:161:0x020f, B:173:0x0232] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:175:0x0235  */
    /* JADX WARN: Code duplicated, block: B:187:0x024f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0252  */
    /* JADX WARN: Code duplicated, block: B:192:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x0262 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:198:0x0263  */
    /* JADX WARN: Code duplicated, block: B:200:0x026d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0275  */
    /* JADX WARN: Code duplicated, block: B:263:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0194 A[SYNTHETIC] */
    public final int ᲇᛸᛵᛶ() throws IOException {
        int i;
        int i2;
        String str;
        String str2;
        byte b;
        byte b2;
        char c;
        int i3;
        int i4;
        boolean z;
        int i5;
        char c2;
        char c3;
        int i6;
        char c4;
        int[] iArr = this.ᲇᲈᛱᛵ;
        boolean z2 = true;
        int i7 = this.ᛵᛷᛶ - 1;
        int i8 = iArr[i7];
        char[] cArr = this.ᛲᛲᛸᲈ;
        if (i8 == 1) {
            iArr[i7] = 2;
        } else if (i8 == 2) {
            int i9 = ᲇᛵᲀᛷ(true);
            if (i9 != 44) {
                if (i9 != 59) {
                    if (i9 == 93) {
                        this.ᲁᲈᛳᛸ = (byte) 4;
                        return 4;
                    }
                    ᛳᲁᲇ("Unterminated array");
                    throw null;
                }
                ᛸᛲᛵᲁ();
            }
        } else {
            if (i8 == 3 || i8 == 5) {
                iArr[i7] = 4;
                if (i8 == 5 && (i = ᲇᛵᲀᛷ(true)) != 44) {
                    if (i != 59) {
                        if (i == 125) {
                            this.ᲁᲈᛳᛸ = (byte) 2;
                            return 2;
                        }
                        ᛳᲁᲇ("Unterminated object");
                        throw null;
                    }
                    ᛸᛲᛵᲁ();
                }
                int i10 = ᲇᛵᲀᛷ(true);
                if (i10 == 34) {
                    this.ᲁᲈᛳᛸ = (byte) 13;
                    return 13;
                }
                if (i10 == 39) {
                    ᛸᛲᛵᲁ();
                    this.ᲁᲈᛳᛸ = (byte) 12;
                    return 12;
                }
                if (i10 == 125) {
                    if (i8 != 5) {
                        this.ᲁᲈᛳᛸ = (byte) 2;
                        return 2;
                    }
                    ᛳᲁᲇ("Expected name");
                    throw null;
                }
                ᛸᛲᛵᲁ();
                this.ᲁᲈᲁᛶ--;
                if (ᛵᛷᛶ((char) i10)) {
                    this.ᲁᲈᛳᛸ = (byte) 14;
                    return 14;
                }
                ᛳᲁᲇ("Expected name");
                throw null;
            }
            if (i8 == 4) {
                iArr[i7] = 5;
                int i11 = ᲇᛵᲀᛷ(true);
                if (i11 != 58) {
                    if (i11 != 61) {
                        ᛳᲁᲇ("Expected ':'");
                        throw null;
                    }
                    ᛸᛲᛵᲁ();
                    if (this.ᲁᲈᲁᛶ < this.ᛸᛳᛱᛷ || ᲁᛱᲇᛳ(1)) {
                        int i12 = this.ᲁᲈᲁᛶ;
                        if (cArr[i12] == '>') {
                            this.ᲁᲈᲁᛶ = i12 + 1;
                        }
                    }
                }
            } else if (i8 == 6) {
                if (this.ᲈᛶᛱᛳ == 1) {
                    ᲇᛵᲀᛷ(true);
                    int i13 = this.ᲁᲈᲁᛶ;
                    this.ᲁᲈᲁᛶ = i13 - 1;
                    if (i13 + 4 <= this.ᛸᛳᛱᛷ || ᲁᛱᲇᛳ(5)) {
                        int i14 = this.ᲁᲈᲁᛶ;
                        if (cArr[i14] == ')' && cArr[i14 + 1] == ']' && cArr[i14 + 2] == '}' && cArr[i14 + 3] == '\'' && cArr[i14 + 4] == '\n') {
                            this.ᲁᲈᲁᛶ = i14 + 5;
                        }
                    }
                }
                this.ᲇᲈᛱᛵ[this.ᛵᛷᛶ - 1] = 7;
            } else if (i8 == 7) {
                if (ᲇᛵᲀᛷ(false) == -1) {
                    this.ᲁᲈᛳᛸ = (byte) 17;
                    return 17;
                }
                ᛸᛲᛵᲁ();
                this.ᲁᲈᲁᛶ--;
            } else if (i8 == 8) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("JsonReader is closed");
                return 0;
            }
        }
        int i15 = ᲇᛵᲀᛷ(true);
        if (i15 == 34) {
            this.ᲁᲈᛳᛸ = (byte) 9;
            return 9;
        }
        if (i15 == 39) {
            ᛸᛲᛵᲁ();
            this.ᲁᲈᛳᛸ = (byte) 8;
            return 8;
        }
        if (i15 == 44 || i15 == 59) {
            i2 = 1;
        } else {
            if (i15 == 91) {
                this.ᲁᲈᛳᛸ = (byte) 3;
                return 3;
            }
            if (i15 != 93) {
                if (i15 == 123) {
                    this.ᲁᲈᛳᛸ = (byte) 1;
                    return 1;
                }
                int i16 = this.ᲁᲈᲁᛶ - 1;
                this.ᲁᲈᲁᛶ = i16;
                char c5 = cArr[i16];
                if (c5 == 't' || c5 == 'T') {
                    str = "true";
                    str2 = "TRUE";
                    b = 5;
                } else {
                    if (c5 != 'f' && c5 != 'F') {
                        if (c5 != 'n' && c5 != 'N') {
                            b2 = 0;
                            break;
                        }
                        str = "null";
                        str2 = "NULL";
                        b = 7;
                        if (b2 != 0) {
                            return b2;
                        }
                        i3 = this.ᲁᲈᲁᛶ;
                        i4 = this.ᛸᛳᛱᛷ;
                        z = true;
                        i5 = 0;
                        long j = 0;
                        boolean z3 = false;
                        c2 = 0;
                        while (true) {
                            if (i3 + i5 != i4) {
                                c3 = cArr[i3 + i5];
                                if (c3 != '+') {
                                    if (c3 != 'E' || c3 == 'e') {
                                        if (c2 != 2 || c2 == 4) {
                                            c2 = 5;
                                            i5++;
                                            z2 = true;
                                        }
                                    } else if (c3 == '-') {
                                        if (c2 == 0) {
                                            z3 = true;
                                            c2 = 1;
                                        } else {
                                            if (c2 != 5) {
                                            }
                                            c2 = 6;
                                        }
                                        i5++;
                                        z2 = true;
                                    } else if (c3 != '.') {
                                        if (c3 >= '0' && c3 <= '9') {
                                            if (c2 == z2 || c2 == 0) {
                                                j = -(c3 - '0');
                                                c2 = 2;
                                            } else if (c2 != 2) {
                                                long j2 = j;
                                                if (c2 == 3) {
                                                    j = j2;
                                                    c2 = 4;
                                                } else if (c2 == 5 || c2 == 6) {
                                                    j = j2;
                                                    c2 = 7;
                                                } else {
                                                    j = j2;
                                                }
                                            } else if (j != 0) {
                                                long j3 = j;
                                                long j4 = (10 * j) - ((long) (c3 - '0'));
                                                z &= j3 > -922337203685477580L || (j3 == -922337203685477580L && j4 < j3);
                                                j = j4;
                                            }
                                            i5++;
                                            z2 = true;
                                        } else if (!ᛵᛷᛶ(c3)) {
                                            c4 = 2;
                                            if (c2 != 2) {
                                                if (c2 != c4 || c2 == 4 || c2 == 7) {
                                                    this.ᲁᛱᲇᛳ = i5;
                                                    i6 = 16;
                                                    this.ᲁᲈᛳᛸ = (byte) 16;
                                                }
                                            } else if (z || ((j == Long.MIN_VALUE && !z3) || (j == 0 && z3))) {
                                                c4 = 2;
                                                if (c2 != c4) {
                                                }
                                                this.ᲁᛱᲇᛳ = i5;
                                                i6 = 16;
                                                this.ᲁᲈᛳᛸ = (byte) 16;
                                            } else {
                                                long j5 = j;
                                                if (!z3) {
                                                    j5 = -j5;
                                                }
                                                this.ᛶᛲᲁᲀ = j5;
                                                this.ᲁᲈᲁᛶ += i5;
                                                i6 = 15;
                                                this.ᲁᲈᛳᛸ = (byte) 15;
                                            }
                                        }
                                    } else if (c2 == 2) {
                                        c2 = 3;
                                        i5++;
                                        z2 = true;
                                    }
                                    if (i6 != 0) {
                                        return i6;
                                    }
                                    if (ᛵᛷᛶ(cArr[this.ᲁᲈᲁᛶ])) {
                                        ᛳᲁᲇ("Expected value");
                                        throw null;
                                    }
                                    ᛸᛲᛵᲁ();
                                    this.ᲁᲈᛳᛸ = (byte) 10;
                                    return 10;
                                }
                                if (c2 != 5) {
                                }
                                c2 = 6;
                                i5++;
                                z2 = true;
                            } else if (i5 == cArr.length) {
                                if (!ᲁᛱᲇᛳ(i5 + 1)) {
                                    i3 = this.ᲁᲈᲁᛶ;
                                    i4 = this.ᛸᛳᛱᛷ;
                                    c3 = cArr[i3 + i5];
                                    if (c3 != '+') {
                                        if (c3 != 'E') {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i5++;
                                            z2 = true;
                                        } else {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i5++;
                                            z2 = true;
                                        }
                                        if (i6 != 0) {
                                            return i6;
                                        }
                                        if (ᛵᛷᛶ(cArr[this.ᲁᲈᲁᛶ])) {
                                            ᛳᲁᲇ("Expected value");
                                            throw null;
                                        }
                                        ᛸᛲᛵᲁ();
                                        this.ᲁᲈᛳᛸ = (byte) 10;
                                        return 10;
                                    }
                                    if (c2 != 5) {
                                    }
                                    c2 = 6;
                                    i5++;
                                    z2 = true;
                                }
                                c4 = 2;
                                if (c2 != 2) {
                                    if (c2 != c4) {
                                    }
                                    this.ᲁᛱᲇᛳ = i5;
                                    i6 = 16;
                                    this.ᲁᲈᛳᛸ = (byte) 16;
                                } else {
                                    if (z) {
                                    }
                                    c4 = 2;
                                    if (c2 != c4) {
                                    }
                                    this.ᲁᛱᲇᛳ = i5;
                                    i6 = 16;
                                    this.ᲁᲈᛳᛸ = (byte) 16;
                                }
                                if (i6 != 0) {
                                    return i6;
                                }
                                if (ᛵᛷᛶ(cArr[this.ᲁᲈᲁᛶ])) {
                                    ᛳᲁᲇ("Expected value");
                                    throw null;
                                }
                                ᛸᛲᛵᲁ();
                                this.ᲁᲈᛳᛸ = (byte) 10;
                                return 10;
                            }
                            i6 = 0;
                            if (i6 != 0) {
                                return i6;
                            }
                            if (ᛵᛷᛶ(cArr[this.ᲁᲈᲁᛶ])) {
                                ᛳᲁᲇ("Expected value");
                                throw null;
                            }
                            ᛸᛲᛵᲁ();
                            this.ᲁᲈᛳᛸ = (byte) 10;
                            return 10;
                        }
                    }
                    str = "false";
                    str2 = "FALSE";
                    b = 6;
                }
                boolean z4 = this.ᲈᛶᛱᛳ != 3;
                int length = str.length();
                int i17 = 0;
                while (true) {
                    int i18 = this.ᲁᲈᲁᛶ;
                    int i19 = this.ᛸᛳᛱᛷ;
                    if (i17 >= length) {
                        if ((i18 + length >= i19 && !ᲁᛱᲇᛳ(length + 1)) || !ᛵᛷᛶ(cArr[this.ᲁᲈᲁᛶ + length])) {
                            this.ᲁᲈᲁᛶ += length;
                            this.ᲁᲈᛳᛸ = b;
                            b2 = b;
                            break;
                        }
                        break;
                    }
                    if ((i18 + i17 < i19 || ᲁᛱᲇᛳ(i17 + 1)) && ((c = cArr[this.ᲁᲈᲁᛶ + i17]) == str.charAt(i17) || (z4 && c == str2.charAt(i17)))) {
                        i17++;
                    }
                    b2 = 0;
                    break;
                }
                if (b2 != 0) {
                    return b2;
                }
                i3 = this.ᲁᲈᲁᛶ;
                i4 = this.ᛸᛳᛱᛷ;
                z = true;
                i5 = 0;
                long j6 = 0;
                boolean z5 = false;
                c2 = 0;
                while (true) {
                    if (i3 + i5 != i4) {
                        c3 = cArr[i3 + i5];
                        if (c3 != '+') {
                            if (c3 != 'E') {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i5++;
                                z2 = true;
                            } else {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i5++;
                                z2 = true;
                            }
                            if (i6 != 0) {
                                return i6;
                            }
                            if (ᛵᛷᛶ(cArr[this.ᲁᲈᲁᛶ])) {
                                ᛳᲁᲇ("Expected value");
                                throw null;
                            }
                            ᛸᛲᛵᲁ();
                            this.ᲁᲈᛳᛸ = (byte) 10;
                            return 10;
                        }
                        if (c2 != 5) {
                        }
                        c2 = 6;
                        i5++;
                        z2 = true;
                    } else if (i5 == cArr.length) {
                        if (!ᲁᛱᲇᛳ(i5 + 1)) {
                            i3 = this.ᲁᲈᲁᛶ;
                            i4 = this.ᛸᛳᛱᛷ;
                            c3 = cArr[i3 + i5];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i5++;
                                    z2 = true;
                                } else {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i5++;
                                    z2 = true;
                                }
                                if (i6 != 0) {
                                    return i6;
                                }
                                if (ᛵᛷᛶ(cArr[this.ᲁᲈᲁᛶ])) {
                                    ᛳᲁᲇ("Expected value");
                                    throw null;
                                }
                                ᛸᛲᛵᲁ();
                                this.ᲁᲈᛳᛸ = (byte) 10;
                                return 10;
                            }
                            if (c2 != 5) {
                            }
                            c2 = 6;
                            i5++;
                            z2 = true;
                        }
                        c4 = 2;
                        if (c2 != 2) {
                            if (c2 != c4) {
                            }
                            this.ᲁᛱᲇᛳ = i5;
                            i6 = 16;
                            this.ᲁᲈᛳᛸ = (byte) 16;
                        } else {
                            if (z) {
                            }
                            c4 = 2;
                            if (c2 != c4) {
                            }
                            this.ᲁᛱᲇᛳ = i5;
                            i6 = 16;
                            this.ᲁᲈᛳᛸ = (byte) 16;
                        }
                        if (i6 != 0) {
                            return i6;
                        }
                        if (ᛵᛷᛶ(cArr[this.ᲁᲈᲁᛶ])) {
                            ᛳᲁᲇ("Expected value");
                            throw null;
                        }
                        ᛸᛲᛵᲁ();
                        this.ᲁᲈᛳᛸ = (byte) 10;
                        return 10;
                    }
                    i6 = 0;
                    if (i6 != 0) {
                        return i6;
                    }
                    if (ᛵᛷᛶ(cArr[this.ᲁᲈᲁᛶ])) {
                        ᛳᲁᲇ("Expected value");
                        throw null;
                    }
                    ᛸᛲᛵᲁ();
                    this.ᲁᲈᛳᛸ = (byte) 10;
                    return 10;
                }
            }
            i2 = 1;
            if (i8 == 1) {
                this.ᲁᲈᛳᛸ = (byte) 4;
                return 4;
            }
        }
        if (i8 != i2 && i8 != 2) {
            ᛳᲁᲇ("Unexpected value");
            throw null;
        }
        ᛸᛲᛵᲁ();
        this.ᲁᲈᲁᛶ -= i2;
        this.ᲁᲈᛳᛸ = (byte) 7;
        return 7;
    }

    public final long ᲇᲀᛴᛸ() throws IOException {
        String str;
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        if (i == 15) {
            this.ᲁᲈᛳᛸ = (byte) 0;
            int[] iArr = this.ᲁᛵᲀᛵ;
            int i2 = this.ᛵᛷᛶ - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.ᛶᛲᲁᲀ;
        }
        if (i == 16) {
            this.ᛲᛴᲁᛷ = new String(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᲁᛱᲇᛳ);
            this.ᲁᲈᲁᛶ += this.ᲁᛱᲇᛳ;
        } else {
            if (i != 8 && i != 9 && i != 10) {
                throw ᛶᛱᛸᛲ("a long");
            }
            if (i == 10) {
                str = ᲁᛱᲀᲈ();
                this.ᛲᛴᲁᛷ = str;
            } else {
                str = ᛶᲈᛸ(i == 8 ? '\'' : '\"');
                this.ᛲᛴᲁᛷ = str;
            }
            ᛸᛲᲁᲀ(str);
            try {
                long j = Long.parseLong(this.ᛲᛴᲁᛷ);
                this.ᲁᲈᛳᛸ = (byte) 0;
                int[] iArr2 = this.ᲁᛵᲀᛵ;
                int i3 = this.ᛵᛷᛶ - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.ᲁᲈᛳᛸ = (byte) 11;
        double d = Double.parseDouble(this.ᛲᛴᲁᛷ);
        long j2 = (long) d;
        if (j2 == d) {
            this.ᛲᛴᲁᛷ = null;
            this.ᲁᲈᛳᛸ = (byte) 0;
            int[] iArr3 = this.ᲁᛵᲀᛵ;
            int i4 = this.ᛵᛷᛶ - 1;
            iArr3[i4] = iArr3[i4] + 1;
            return j2;
        }
        throw new NumberFormatException("Expected a long but was " + this.ᛲᛴᲁᛷ + ᛸᛳᛶᲁ());
    }

    public final boolean ᲇᲈᛱᛵ() throws IOException {
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        return (i == 2 || i == 4 || i == 17) ? false : true;
    }

    public final void ᲈᛵᲇᛶ() throws IOException {
        int i = this.ᲁᲈᛳᛸ;
        if (i == 0) {
            i = ᲇᛸᛵᛶ();
        }
        if (i != 3) {
            throw ᛶᛱᛸᛲ("BEGIN_ARRAY");
        }
        ᛵᛱᛲᛴ(1);
        this.ᲁᛵᲀᛵ[this.ᛵᛷᛶ - 1] = 0;
        this.ᲁᲈᛳᛸ = (byte) 0;
    }
}
