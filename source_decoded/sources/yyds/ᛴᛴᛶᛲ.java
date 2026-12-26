package yyds;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛶᛲ implements Closeable, Flushable {
    public static final Pattern ᛵᛷᛶ = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] ᛸᛳᛶᲁ = new String[128];
    public static final String[] ᲁᛵᲀᛵ;
    public int[] ᛲᛲᛸᲈ;
    public String ᛲᛴᲁᛷ;
    public final Writer ᛴᛱᛲᛵ;
    public int ᛶᛲᲁᲀ;
    public String ᛷᲈᛸᲀ;
    public ᲈᛵᛷᛳ ᛸᛳᛱᛷ;
    public String ᲀᛵᛵᲁ;
    public boolean ᲁᛱᲇᛳ;
    public boolean ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public boolean ᲇᲈᛱᛵ;

    static {
        int i = 0;
        while (true) {
            String[] strArr = ᛸᛳᛶᲁ;
            if (i > 31) {
                strArr[34] = "\\\"";
                strArr[92] = "\\\\";
                strArr[9] = "\\t";
                strArr[8] = "\\b";
                strArr[10] = "\\n";
                strArr[13] = "\\r";
                strArr[12] = "\\f";
                String[] strArr2 = (String[]) strArr.clone();
                ᲁᛵᲀᛵ = strArr2;
                strArr2[60] = "\\u003c";
                strArr2[62] = "\\u003e";
                strArr2[38] = "\\u0026";
                strArr2[61] = "\\u003d";
                strArr2[39] = "\\u0027";
                return;
            }
            strArr[i] = String.format("\\u%04x", Integer.valueOf(i));
            i++;
        }
    }

    public ᛴᛴᛶᛲ(Writer writer) {
        int[] iArrCopyOf = new int[32];
        this.ᛲᛲᛸᲈ = iArrCopyOf;
        this.ᲁᲈᲁᛶ = 0;
        if (iArrCopyOf.length == 0) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, 0);
            this.ᛲᛲᛸᲈ = iArrCopyOf;
        }
        int i = this.ᲁᲈᲁᛶ;
        this.ᲁᲈᲁᛶ = i + 1;
        iArrCopyOf[i] = 6;
        this.ᛶᛲᲁᲀ = 2;
        this.ᲇᲈᛱᛵ = true;
        this.ᛴᛱᛲᛵ = writer;
        ᛸᛳᛶᲁ(ᲈᛵᛷᛳ.ᛸᛲᛵᲁ);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.ᛴᛱᛲᛵ.close();
        int i = this.ᲁᲈᲁᛶ;
        if (i > 1 || (i == 1 && this.ᛲᛲᛸᲈ[i - 1] != 7)) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Incomplete document");
        } else {
            this.ᲁᲈᲁᛶ = 0;
        }
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.ᲁᲈᲁᛶ != 0) {
            this.ᛴᛱᛲᛵ.flush();
        } else {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("JsonWriter is closed.");
        }
    }

    public final void ᛱᛸᛷᛸ(boolean z) throws IOException {
        ᲇᛵᲀᛷ();
        ᲈᛵᲇᛶ();
        this.ᛴᛱᛲᛵ.write(z ? "true" : "false");
    }

    public final void ᛲᛴᲁᛷ() throws IOException {
        if (this.ᲁᲈᛳᛸ) {
            return;
        }
        String str = this.ᛸᛳᛱᛷ.ᛶᛴᛵᲁ;
        Writer writer = this.ᛴᛱᛲᛵ;
        writer.write(str);
        int i = this.ᲁᲈᲁᛶ;
        for (int i2 = 1; i2 < i; i2++) {
            writer.write(this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ);
        }
    }

    public final void ᛳᲈᲁᛲ(Number number) throws IOException {
        if (number == null) {
            ᲇᲈᛱᛵ();
            return;
        }
        ᲇᛵᲀᛷ();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                if (this.ᛶᛲᲁᲀ != 1) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Numeric values must be finite, but was ".concat(string));
                    return;
                }
            } else if (cls != Float.class && cls != Double.class && !ᛵᛷᛶ.matcher(string).matches()) {
                ᛶᲀᲁᛲ.ᛷᲈᛸᲀ("String created by ", cls, " is not a valid JSON number: ", string);
                return;
            }
        }
        ᲈᛵᲇᛶ();
        this.ᛴᛱᛲᛵ.append((CharSequence) string);
    }

    public final void ᛴᛱᛲᛵ() throws IOException {
        ᲇᛸᛵᛶ(1, 2, ']');
    }

    public final int ᛵᛷᛶ() {
        int i = this.ᲁᲈᲁᛶ;
        if (i != 0) {
            return this.ᛲᛲᛸᲈ[i - 1];
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("JsonWriter is closed.");
        return 0;
    }

    public final void ᛶᛱᛳᛸ(long j) throws IOException {
        ᲇᛵᲀᛷ();
        ᲈᛵᲇᛶ();
        this.ᛴᛱᛲᛵ.write(Long.toString(j));
    }

    public final void ᛸᛲᛵᲁ() throws IOException {
        ᲇᛵᲀᛷ();
        ᲈᛵᲇᛶ();
        int i = this.ᲁᲈᲁᛶ;
        int[] iArrCopyOf = this.ᛲᛲᛸᲈ;
        if (i == iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i << 1);
            this.ᛲᛲᛸᲈ = iArrCopyOf;
        }
        int i2 = this.ᲁᲈᲁᛶ;
        this.ᲁᲈᲁᛶ = i2 + 1;
        iArrCopyOf[i2] = 3;
        this.ᛴᛱᛲᛵ.write(123);
    }

    public final void ᛸᛳᛶᲁ(ᲈᛵᛷᛳ r2) {
        this.ᛸᛳᛱᛷ = r2;
        this.ᛷᲈᛸᲀ = ",";
        if (r2.ᲇᛲᛲᛳ) {
            this.ᲀᛵᛵᲁ = ": ";
            if (r2.ᛶᛴᛵᲁ.isEmpty()) {
                this.ᛷᲈᛸᲀ = ", ";
            }
        } else {
            this.ᲀᛵᛵᲁ = ":";
        }
        this.ᲁᲈᛳᛸ = this.ᛸᛳᛱᛷ.ᛶᛴᛵᲁ.isEmpty() && this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void ᛸᛴᲈᛳ(String str) throws IOException {
        String str2;
        String[] strArr = this.ᲁᛱᲇᛳ ? ᲁᛵᲀᛵ : ᛸᛳᛶᲁ;
        Writer writer = this.ᛴᛱᛲᛵ;
        writer.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        writer.write(str, i, i2 - i);
                    }
                    writer.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    writer.write(str, i, i2 - i);
                }
                writer.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
        writer.write(34);
    }

    public final void ᲀᛵᛵᲁ() throws IOException {
        ᲇᛸᛵᛶ(3, 5, '}');
    }

    public final void ᲁᛱᲇᛳ(String str) {
        if (this.ᛲᛴᲁᛷ != null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Already wrote a name, expecting a value.");
            return;
        }
        int i = ᛵᛷᛶ();
        if (i == 3 || i == 5) {
            this.ᛲᛴᲁᛷ = str;
        } else {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Please begin an object before writing a name.");
        }
    }

    public final void ᲇᛲᛲᛳ() throws IOException {
        ᲇᛵᲀᛷ();
        ᲈᛵᲇᛶ();
        int i = this.ᲁᲈᲁᛶ;
        int[] iArrCopyOf = this.ᛲᛲᛸᲈ;
        if (i == iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i << 1);
            this.ᛲᛲᛸᲈ = iArrCopyOf;
        }
        int i2 = this.ᲁᲈᲁᛶ;
        this.ᲁᲈᲁᛶ = i2 + 1;
        iArrCopyOf[i2] = 1;
        this.ᛴᛱᛲᛵ.write(91);
    }

    public final void ᲇᛵᲀᛷ() throws IOException {
        if (this.ᛲᛴᲁᛷ != null) {
            int i = ᛵᛷᛶ();
            if (i == 5) {
                this.ᛴᛱᛲᛵ.write(this.ᛷᲈᛸᲀ);
            } else if (i != 3) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Nesting problem.");
                return;
            }
            ᛲᛴᲁᛷ();
            this.ᛲᛲᛸᲈ[this.ᲁᲈᲁᛶ - 1] = 4;
            ᛸᛴᲈᛳ(this.ᛲᛴᲁᛷ);
            this.ᛲᛴᲁᛷ = null;
        }
    }

    public final void ᲇᛸᛵᛶ(int i, int i2, char c) throws IOException {
        int i3 = ᛵᛷᛶ();
        if (i3 != i2 && i3 != i) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Nesting problem.");
            return;
        }
        if (this.ᛲᛴᲁᛷ != null) {
            ᛶᲀᲁᛲ.ᲈᛴᛱᲇ(this.ᛲᛴᲁᛷ, "Dangling name: ");
            return;
        }
        this.ᲁᲈᲁᛶ--;
        if (i3 == i2) {
            ᛲᛴᲁᛷ();
        }
        this.ᛴᛱᛲᛵ.write(c);
    }

    public final void ᲇᲀᛴᛸ(String str) throws IOException {
        if (str == null) {
            ᲇᲈᛱᛵ();
            return;
        }
        ᲇᛵᲀᛷ();
        ᲈᛵᲇᛶ();
        ᛸᛴᲈᛳ(str);
    }

    public final ᛴᛴᛶᛲ ᲇᲈᛱᛵ() {
        if (this.ᛲᛴᲁᛷ != null) {
            if (!this.ᲇᲈᛱᛵ) {
                this.ᛲᛴᲁᛷ = null;
                return this;
            }
            ᲇᛵᲀᛷ();
        }
        ᲈᛵᲇᛶ();
        this.ᛴᛱᛲᛵ.write("null");
        return this;
    }

    public final void ᲈᛵᲇᛶ() throws IOException {
        int i = ᛵᛷᛶ();
        if (i == 1) {
            this.ᛲᛲᛸᲈ[this.ᲁᲈᲁᛶ - 1] = 2;
            ᛲᛴᲁᛷ();
            return;
        }
        Writer writer = this.ᛴᛱᛲᛵ;
        if (i == 2) {
            writer.append((CharSequence) this.ᛷᲈᛸᲀ);
            ᛲᛴᲁᛷ();
            return;
        }
        if (i == 4) {
            writer.append((CharSequence) this.ᲀᛵᛵᲁ);
            this.ᛲᛲᛸᲈ[this.ᲁᲈᲁᛶ - 1] = 5;
            return;
        }
        if (i != 6) {
            if (i != 7) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Nesting problem.");
                return;
            } else if (this.ᛶᛲᲁᲀ != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("JSON must have only one top-level value.");
                return;
            }
        }
        this.ᛲᛲᛸᲈ[this.ᲁᲈᲁᛶ - 1] = 7;
    }
}
