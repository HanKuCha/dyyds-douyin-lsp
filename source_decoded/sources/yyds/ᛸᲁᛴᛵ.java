package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᲁᛴᛵ {
    public static final ᛲᛲᛱᛲ ᛶᛴᛵᲁ = new ᛲᛲᛱᛲ(Float.POSITIVE_INFINITY);
    public static final ᲇᛷᲈᛳ ᲈᛵᲇᛶ = new ᲇᛷᲈᛳ(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final ᛵᛴᛶᲇ ᲇᛲᛲᛳ = new ᛵᛴᛶᲇ(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final ᲈᛸᛱᛵ ᛸᛲᛵᲁ = new ᲈᛸᛱᛵ(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final ᛲᛲᛱᛲ ᲇᛸᛵᛶ = new ᛲᛲᛱᛲ(Float.NEGATIVE_INFINITY);
    public static final ᲇᛷᲈᛳ ᛴᛱᛲᛵ = new ᲇᛷᲈᛳ(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final ᛵᛴᛶᲇ ᛲᛲᛸᲈ = new ᛵᛴᛶᲇ(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final ᲈᛸᛱᛵ ᲁᲈᲁᛶ = new ᲈᛸᛱᛵ(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final ᲁᛶᛳᲈ ᛸᛳᛱᛷ = new ᲁᛶᛳᲈ(21);
    public static final Object ᲀᛵᛵᲁ = new Object();
    public static final ᛶᲀᲁᛲ ᛷᲈᛸᲀ = new ᛶᲀᲁᛲ();

    public static final int ᛱᛸᛷᛸ(ᛴᛵᛳᛷ r11) {
        ᲁᛱᛵᲁ r5;
        ᛶᛸᲁᛳ r0;
        int iOrdinal = r11.ᛷᛵᲈᛱ().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ᛴᛵᛳᛷ r12 = ᛷᛴᛱᲀ.ᛲᛴᲁᛷ(r11);
                if (r12 != null) {
                    return ᲁᛵᛵᛶ(r12);
                }
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("ActiveParent with no focused child");
                return 0;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return 0;
                }
                if (!r11.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                }
                ᲁᛱᛵᲁ r1 = r11.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
                ᲀᛷᲈᲁ r13 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r11);
                loop0: while (true) {
                    r5 = null;
                    if (r13 == null) {
                        break;
                    }
                    if ((((ᲁᛱᛵᲁ) r13.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 1024) != 0) {
                        while (r1 != null) {
                            if ((r1.ᲁᲈᲁᛶ & 1024) != 0) {
                                ᲁᛱᛵᲁ r6 = r1;
                                ᛵᲈᛴᛳ r7 = null;
                                while (r6 != null) {
                                    if (r6 instanceof ᛴᛵᛳᛷ) {
                                        r5 = r6;
                                        break loop0;
                                    }
                                    if ((r6.ᲁᲈᲁᛶ & 1024) != 0 && (r6 instanceof ᛵᛶᛴ)) {
                                        int i = 0;
                                        for (ᲁᛱᛵᲁ r8 = ((ᛵᛶᛴ) r6).ᛵᲇᛴᲇ; r8 != null; r8 = r8.ᛷᲈᛸᲀ) {
                                            if ((r8.ᲁᲈᲁᛶ & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    r6 = r8;
                                                } else {
                                                    if (r7 == null) {
                                                        r7 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                    }
                                                    if (r6 != null) {
                                                        r7.ᲈᛵᲇᛶ(r6);
                                                        r6 = null;
                                                    }
                                                    r7.ᲈᛵᲇᛶ(r8);
                                                }
                                            }
                                        }
                                        if (i != 1) {
                                        }
                                    }
                                    r6 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r7);
                                }
                            }
                            r1 = r1.ᲀᛵᛵᲁ;
                        }
                    }
                    r13 = r13.ᛸᛳᛶᲁ();
                    r1 = (r13 == null || (r0 = r13.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r0.ᲀᛵᛵᲁ;
                }
                ᛴᛵᛳᛷ r9 = (ᛴᛵᛳᛷ) r5;
                if (r9 != null) {
                    int iOrdinal2 = r9.ᛷᛵᲈᛱ().ordinal();
                    if (iOrdinal2 == 0) {
                        return ᲇᲀᛴᛸ(r9);
                    }
                    if (iOrdinal2 == 1) {
                        return ᛱᛸᛷᛸ(r9);
                    }
                    if (iOrdinal2 == 2) {
                        return 2;
                    }
                    if (iOrdinal2 != 3) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return 0;
                    }
                    int i2 = ᛱᛸᛷᛸ(r9);
                    int i3 = i2 != 1 ? i2 : 0;
                    return i3 == 0 ? ᲇᲀᛴᛸ(r9) : i3;
                }
            }
        }
        return 1;
    }

    public static final String ᛲᛲᛸᲈ(ᛱᛳᛸᲈ r2, int i) {
        String str = (String) ᲁᲇᲁᲈ.ᲇᛳᛸᛱ(i << 1, r2.ᛴᛱᛲᛵ);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i + ']');
    }

    public static double ᛲᛴᲁᛷ(long j) {
        return (SystemClock.elapsedRealtimeNanos() - j) * 1.0E-6d;
    }

    public static final List ᛲᲀᛳᛶ(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : Collections.singletonList(list.get(0));
        }
        return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    }

    public static Object ᛳᲈᲁᛲ(ᲇᛱᛷᲈ r6, ᛷᛲᲁᛶ r7) {
        ᛷᛳᲇᛲ r8;
        ᛷᛳᲇᛲ r0 = (ᛷᛳᲇᛲ) ᛲᲁᲈᲇ.ᲈᛵᲇᛶ.ᛲᛴᲁᛷ();
        if (r0 instanceof ᲁᛵᲇᛸ) {
            ᲁᛵᲇᛸ r1 = (ᲁᛵᲇᛸ) r0;
            if (r1.ᲈᛶᛱᛳ == ᛳᛲᛵᲁ.ᛸᛲᛵᲁ()) {
                ᲀᛸᲁᛱ r2 = r1.ᛸᛳᛶᲁ;
                ᲀᛸᲁᛱ r3 = r1.ᲁᛵᲀᛵ;
                try {
                    ((ᲁᛵᲇᛸ) r0).ᛸᛳᛶᲁ = ᛲᲁᲈᲇ.ᛸᛳᛱᛷ(r6, r2, true);
                    ((ᲁᛵᲇᛸ) r0).ᲁᛵᲀᛵ = r3;
                    return r7.ᲈᛵᲇᛶ();
                } finally {
                    r1.ᛸᛳᛶᲁ = r2;
                    r1.ᲁᛵᲀᛵ = r3;
                }
            }
        }
        if (r0 == null || (r0 instanceof ᛷᲁᛷᛳ)) {
            r8 = new ᲁᛵᲇᛸ(r0 instanceof ᛷᲁᛷᛳ ? (ᛷᲁᛷᛳ) r0 : null, r6, null, true, false);
        } else {
            r8 = r0.ᛵᲇᛴᲇ(r6);
        }
        try {
            ᛷᛳᲇᛲ r4 = r8.ᲀᛵᛵᲁ();
            try {
                Object obj = r7.ᲈᛵᲇᛶ();
                ᛷᛳᲇᛲ.ᛵᛷᛶ(r4);
                r8.ᲇᛲᛲᛳ();
                return obj;
            } catch (Throwable th) {
                ᛷᛳᲇᛲ.ᛵᛷᛶ(r4);
                throw th;
            }
        } catch (Throwable th2) {
            r8.ᲇᛲᛲᛳ();
            throw th2;
        }
    }

    public static final ᛱᛳᛸᲈ ᛴᛱᛲᛵ(ᲇᛳᛵᛶ r2) {
        return new ᛱᛳᛸᲈ((String[]) r2.ᛶᛴᛵᲁ.toArray(new String[0]));
    }

    public static void ᛵᛱᛲᛴ() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static int ᛵᛷᛶ(List list) {
        return list.size() - 1;
    }

    public static void ᛵᛸᛵᛴ(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static final void ᛵᲇᛴᲇ(String str) {
        if (str.length() <= 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(16);
                String string = Integer.toString(cCharAt, 16);
                if (string.length() < 2) {
                    string = "0".concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in header name: ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static ᛷᛳᲇᛲ ᛶᛱᛳᛸ(ᛷᛳᲇᛲ r6) {
        if (r6 instanceof ᲁᛵᲇᛸ) {
            ᲁᛵᲇᛸ r0 = (ᲁᛵᲇᛸ) r6;
            if (r0.ᲈᛶᛱᛳ == ᛳᛲᛵᲁ.ᛸᛲᛵᲁ()) {
                r0.ᛸᛳᛶᲁ = null;
                return r6;
            }
        }
        if (r6 instanceof ᛴᛳᛱᲈ) {
            ᛴᛳᛱᲈ r1 = (ᛴᛳᛱᲈ) r6;
            if (r1.ᛸᛳᛱᛷ == ᛳᛲᛵᲁ.ᛸᛲᛵᲁ()) {
                r1.ᲁᲈᲁᛶ = null;
                return r6;
            }
        }
        ᛷᛳᲇᛲ r7 = ᛲᲁᲈᲇ.ᲇᛸᛵᛶ(r6, null, false);
        r7.ᲀᛵᛵᲁ();
        return r7;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042 A[Catch: all -> 0x00b1, TryCatch #0 {, blocks: (B:4:0x0010, B:6:0x001b, B:8:0x0021, B:10:0x0029, B:12:0x0035, B:18:0x0042, B:19:0x0044, B:16:0x003c, B:21:0x0046, B:22:0x0049), top: B:57:0x0010 }] */
    public static ColorStateList ᛶᛲᲁᲀ(Context context, int i) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ᛶᛳᛱᲀ r5;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ᛸᛷᲀᛲ r1 = new ᛸᛷᲀᛲ(resources, theme);
        synchronized (ᛸᲈᲁᛷ.ᲇᛲᛲᛳ) {
            SparseArray sparseArray = (SparseArray) ᛸᲈᲁᛷ.ᲈᛵᲇᛶ.get(r1);
            colorStateList = null;
            if (sparseArray == null || sparseArray.size() <= 0 || (r5 = (ᛶᛳᛱᲀ) sparseArray.get(i)) == null) {
                colorStateList2 = null;
            } else {
                if (r5.ᲈᛵᲇᛶ.equals(resources.getConfiguration())) {
                    int i2 = r5.ᲇᛲᛲᛳ;
                    if (theme == null) {
                        if (i2 == 0) {
                            colorStateList2 = r5.ᛶᛴᛵᲁ;
                        }
                    } else if (i2 == theme.hashCode()) {
                        colorStateList2 = r5.ᛶᛴᛵᲁ;
                    }
                }
                sparseArray.remove(i);
                colorStateList2 = null;
            }
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        ThreadLocal threadLocal = ᛸᲈᲁᛷ.ᛶᛴᛵᲁ;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateList = ᲇᲁᛷᲇ.ᛶᛴᛵᲁ(resources, resources.getXml(i), theme);
            } catch (Exception e) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            }
        }
        if (colorStateList == null) {
            return resources.getColorStateList(i, theme);
        }
        synchronized (ᛸᲈᲁᛷ.ᲇᛲᛲᛳ) {
            WeakHashMap weakHashMap = ᛸᲈᲁᛷ.ᲈᛵᲇᛶ;
            SparseArray sparseArray2 = (SparseArray) weakHashMap.get(r1);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                weakHashMap.put(r1, sparseArray2);
            }
            sparseArray2.append(i, new ᛶᛳᛱᲀ(colorStateList, r1.ᛶᛴᛵᲁ.getConfiguration(), theme));
        }
        return colorStateList;
    }

    public static final long ᛶᛲᲈᲈ(long j, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) * f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) * f;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public static boolean ᛶᛴᛵᲁ(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static void ᛶᲈᛸ(ᛷᛳᲇᛲ r0, ᛷᛳᲇᛲ r1, ᲀᛸᲁᛱ r2) {
        if (r0 != r1) {
            r1.getClass();
            ᛷᛳᲇᛲ.ᛵᛷᛶ(r0);
            r1.ᲇᛲᛲᛳ();
        } else if (r0 instanceof ᲁᛵᲇᛸ) {
            ((ᲁᛵᲇᛸ) r0).ᛸᛳᛶᲁ = r2;
        } else if (r0 instanceof ᛴᛳᛱᲈ) {
            ((ᛴᛳᛱᲈ) r0).ᲁᲈᲁᛶ = r2;
        } else {
            ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r0, "Non-transparent snapshot was reused: ");
        }
    }

    public static void ᛷᲀᛴᛱ() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static int ᛷᲈᛸᲀ(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static ᛸᛴᛵᲈ ᛸᛲᛵᲁ(ᛸᛴᛵᲈ r1) {
        r1.ᛴᛱᛲᛵ();
        r1.ᲁᲈᲁᛶ = true;
        return r1.ᛲᛲᛸᲈ > 0 ? r1 : ᛸᛴᛵᲈ.ᛸᛳᛱᛷ;
    }

    public static final String ᛸᛳᛱᛷ(ᛱᛳᛸᲈ r2, int i) {
        String str = (String) ᲁᲇᲁᲈ.ᲇᛳᛸᛱ((i << 1) + 1, r2.ᛴᛱᛲᛵ);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i + ']');
    }

    public static final int ᛸᛳᛶᲁ(ᛶᲇᛳᲈ r2) {
        ᛷᛱᲁᛵ r3 = r2.ᲈᛵᲇᛶ("SELECT changes()");
        try {
            r3.ᛴᛱᛲᛵ();
            int i = (int) r3.getLong(0);
            ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r3, null);
            return i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r3, th);
                throw th2;
            }
        }
    }

    public static final void ᛸᛴᲈᛳ(String str, String str2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(16);
                String string = Integer.toString(cCharAt, 16);
                if (string.length() < 2) {
                    string = "0".concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in ");
                sb.append(str2);
                sb.append(" value");
                sb.append(ᛷᲇᛱᛳ.ᲀᛵᛵᲁ(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static int ᲀᛵᛵᲁ(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static final String ᲀᲈᛳᲁ(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i = reader.read(cArr);
        while (i >= 0) {
            stringWriter.write(cArr, 0, i);
            i = reader.read(cArr);
        }
        return stringWriter.toString();
    }

    public static final void ᲁᛱᲀᲈ(ᛴᛵᛳᛷ r9) {
        ᲁᛱᛵᲁ r2;
        ᛶᛸᲁᛳ r0;
        if (!r9.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
        }
        ᲁᛱᛵᲁ r1 = r9.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
        ᲀᛷᲈᲁ r3 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r9);
        loop0: while (true) {
            r2 = null;
            if (r3 == null) {
                break;
            }
            if ((((ᲁᛱᛵᲁ) r3.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 1024) != 0) {
                while (r1 != null) {
                    if ((r1.ᲁᲈᲁᛶ & 1024) != 0) {
                        ᲁᛱᛵᲁ r4 = r1;
                        ᛵᲈᛴᛳ r5 = null;
                        while (r4 != null) {
                            if (r4 instanceof ᛴᛵᛳᛷ) {
                                r2 = r4;
                                break loop0;
                            }
                            if ((r4.ᲁᲈᲁᛶ & 1024) != 0 && (r4 instanceof ᛵᛶᛴ)) {
                                int i = 0;
                                for (ᲁᛱᛵᲁ r6 = ((ᛵᛶᛴ) r4).ᛵᲇᛴᲇ; r6 != null; r6 = r6.ᛷᲈᛸᲀ) {
                                    if ((r6.ᲁᲈᲁᛶ & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            r4 = r6;
                                        } else {
                                            if (r5 == null) {
                                                r5 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                            }
                                            if (r4 != null) {
                                                r5.ᲈᛵᲇᛶ(r4);
                                                r4 = null;
                                            }
                                            r5.ᲈᛵᲇᛶ(r6);
                                        }
                                    }
                                }
                                if (i != 1) {
                                }
                            }
                            r4 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r5);
                        }
                    }
                    r1 = r1.ᲀᛵᛵᲁ;
                }
            }
            r3 = r3.ᛸᛳᛶᲁ();
            r1 = (r3 == null || (r0 = r3.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r0.ᲀᛵᛵᲁ;
        }
        ᛴᛵᛳᛷ r7 = (ᛴᛵᛳᛷ) r2;
        if (r7 == null) {
            r9.ᲇᲀᛵᛴ();
        } else {
            r7.ᲇᲀᛵᛴ();
            r9.ᲇᲀᛵᛴ();
        }
    }

    public static ᛷᛳᲇᛲ ᲁᛱᲇᛳ() {
        return (ᛷᛳᲇᛲ) ᛲᲁᲈᲇ.ᲈᛵᲇᛶ.ᛲᛴᲁᛷ();
    }

    public static Class ᲁᛳᛵᲀ(Class cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        return cls == Void.TYPE ? Void.class : cls;
    }

    public static final int ᲁᛵᛵᛶ(ᛴᛵᛳᛷ r7) {
        int iOrdinal = r7.ᛷᛵᲈᛱ().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ᛴᛵᛳᛷ r0 = ᛷᛴᛱᲀ.ᛲᛴᲁᛷ(r7);
                if (r0 == null) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("ActiveParent with no focused child");
                    return 0;
                }
                int i = ᲁᛵᛵᛶ(r0);
                if (i == 1) {
                    i = 0;
                }
                if (i != 0) {
                    return i;
                }
                if (!r7.ᛵᲇᛴᲇ) {
                    r7.ᛵᲇᛴᲇ = true;
                    try {
                        ᲁᛵᛲᲀ r1 = r7.ᛲᛶᲀᲀ();
                        ᲇᛴᲀᲈ r5 = (ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(r7).getFocusOwner();
                        ᛴᛵᛳᛷ r6 = r5.ᛴᛱᛲᛵ();
                        r1.ᛷᲈᛸᲀ.getClass();
                        ᛴᛵᛳᛷ r2 = r5.ᛴᛱᛲᛵ();
                        if (r6 == r2 || r2 == null) {
                            r7.ᛵᲇᛴᲇ = false;
                            return 1;
                        }
                        ᛳᛳᲁᛵ r3 = ᛳᛳᲁᛵ.ᛸᛲᛵᲁ;
                        ᛳᛳᲁᛵ r4 = ᛳᛳᲁᛵ.ᲇᛲᛲᛳ;
                        r7.ᛵᲇᛴᲇ = false;
                        return r3 == r4 ? 2 : 3;
                    } catch (Throwable th) {
                        r7.ᛵᲇᛴᲇ = false;
                        throw th;
                    }
                }
            } else {
                if (iOrdinal == 2) {
                    return 2;
                }
                if (iOrdinal != 3) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return 0;
                }
            }
        }
        return 1;
    }

    public static final float ᲁᛵᲀᛵ(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static ᛸᛴᛵᲈ ᲁᲈᛳᛸ() {
        return new ᛸᛴᛵᲈ(10);
    }

    public static final ᲇᛳᛵᛶ ᲁᲈᲁᛶ(ᛱᛳᛸᲈ r2) {
        ᲇᛳᛵᛶ r0 = new ᲇᛳᛵᛶ((byte) 3);
        ᲁᛱᛶᛶ.ᛶᛱᛸᛲ(r0.ᛶᛴᛵᲁ, r2.ᛴᛱᛲᛵ);
        return r0;
    }

    public static final ᲁᲁᛷᛱ ᲇᛱᲈᛵ(ᲁᲁᛷᛱ r7) {
        int i = r7.ᛲᛲᛸᲈ;
        if (i == 0) {
            return ᲁᲀᛶᛱ.ᛶᛴᛵᲁ;
        }
        ᲁᲁᛷᛱ r1 = new ᲁᲁᛷᛱ(i);
        Object[] objArr = r7.ᲈᛵᲇᛶ;
        long[] jArr = r7.ᲇᛲᛲᛳ;
        int i2 = r7.ᲇᛸᛵᛶ;
        while (i2 != Integer.MAX_VALUE) {
            int i3 = (int) ((jArr[i2] >> 31) & 2147483647L);
            r1.ᛲᛲᛸᲈ(objArr[i2]);
            i2 = i3;
        }
        return r1;
    }

    public static int ᲇᛲᛲᛳ(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        int size2 = arrayList.size();
        int i = 0;
        if (size < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("fromIndex (0) is greater than toIndex (", size, ")."));
            return 0;
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
        }
        int i2 = size - 1;
        while (i <= i2) {
            int i3 = (i + i2) >>> 1;
            int i4 = ᛱᛵᲀᛸ.ᲁᲈᛳᛸ((Comparable) arrayList.get(i3), comparable);
            if (i4 < 0) {
                i = i3 + 1;
            } else {
                if (i4 <= 0) {
                    return i3;
                }
                i2 = i3 - 1;
            }
        }
        return -(i + 1);
    }

    public static ᲁᲇᛷᛱ ᲇᛵᲀᛷ(ᲁᲇᛷᛱ r2, ᲁᲇᛷᛱ r3) {
        return r3 == ᛲᛲᲈᛶ.ᛴᛱᛲᛵ ? r2 : (ᲁᲇᛷᛱ) r3.ᲇᛸᛵᛶ(r2, new ᛴᛶᲈᛱ((byte) 21));
    }

    public static final boolean ᲇᛸᛵᛶ(ᛴᛵᛳᛷ r3, boolean z) {
        int iOrdinal = r3.ᛷᛵᲈᛱ().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ᛴᛵᛳᛷ r0 = ᛷᛴᛱᲀ.ᛲᛴᲁᛷ(r3);
                if (!(r0 != null ? ᲇᛸᛵᛶ(r0, z) : true)) {
                    return false;
                }
                r3.ᛲᛸᛱᛷ(ᲇᛸᲇᲁ.ᛲᛲᛸᲈ, ᲇᛸᲇᲁ.ᲁᲈᲁᛶ);
                return true;
            }
            if (iOrdinal == 2) {
                return z;
            }
            if (iOrdinal != 3) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return false;
            }
        }
        return true;
    }

    public static final int ᲇᲀᛴᛸ(ᛴᛵᛳᛷ r5) {
        if (!r5.ᛸᛴᲈᛳ) {
            r5.ᛸᛴᲈᛳ = true;
            try {
                ᲁᛵᛲᲀ r2 = r5.ᛲᛶᲀᲀ();
                ᲇᛴᲀᲈ r3 = (ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(r5).getFocusOwner();
                ᛴᛵᛳᛷ r4 = r3.ᛴᛱᛲᛵ();
                r2.ᲀᛵᛵᲁ.getClass();
                ᛴᛵᛳᛷ r6 = r3.ᛴᛱᛲᛵ();
                if (r4 != r6 && r6 != null) {
                    ᛳᛳᲁᛵ r1 = ᛳᛳᲁᛵ.ᛸᛲᛵᲁ;
                    ᛳᛳᲁᛵ r7 = ᛳᛳᲁᛵ.ᲇᛲᛲᛳ;
                    r5.ᛸᛴᲈᛳ = false;
                    return r1 == r7 ? 2 : 3;
                }
                r5.ᛸᛴᲈᛳ = false;
            } catch (Throwable th) {
                r5.ᛸᛴᲈᛳ = false;
                throw th;
            }
        }
        return 1;
    }

    public static ᲁᛴᛲᲇ ᲇᲈᛱᛵ(Collection collection) {
        return new ᲁᛴᛲᲇ(0, collection.size() - 1, 1);
    }

    public static ArrayList ᲇᲈᛷᲈ(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new ᛳᛵᛲᛱ(objArr, true));
    }

    public static List ᲈᛴᛱᲇ(Object... objArr) {
        return objArr.length > 0 ? Arrays.asList(objArr) : ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    }

    public static ArrayList ᲈᛵᲇᛶ(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new ᛳᛵᛲᛱ(objArr, true));
    }

    public static final float ᲈᛶᛱᛳ(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }
}
