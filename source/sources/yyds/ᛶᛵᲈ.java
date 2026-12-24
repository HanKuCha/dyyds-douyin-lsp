package yyds;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.provider.Settings;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public abstract class ᛶᛵᲈ {
    public static ᛱᲇᛶᛲ ᲈᛵᲇᛶ;
    public static final Class[] ᛶᛴᛵᲁ = {File.class, List.class, Long.class};
    public static final byte[] ᲇᛲᛲᛳ = {112, 114, 111, 0};
    public static final byte[] ᛸᛲᛵᲁ = {112, 114, 109, 0};

    public static int ᛱᛸᛷᛸ(double d) {
        if (Double.isNaN(d)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Cannot round NaN value.");
            return 0;
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object ᛲᛲᛸᲈ(ᲇᛲᛴᲈ r1, ᛵᛵᛶᲀ r2) {
        if (!((ᲁᛱᛵᲁ) r1).ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        ᲁᲁᛶ r3 = (ᲁᲁᛶ) ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r1).ᲇᛵᲀᛷ;
        r3.getClass();
        return ᲁᛲᲇᛳ.ᛶᛱᛳᛸ(r3, r2);
    }

    public static final float ᛲᛴᲁᛷ(ᲁᲇᛷᛱ r11) {
        ᲀᛳᛳᛶ r3;
        ᛶᛱᲁᛲ r12 = (ᛶᛱᲁᛲ) r11.ᛳᲈᲁᛲ(ᛴᛳᛳᛵ.ᲁᛱᲇᛳ);
        float f = 1.0f;
        if (r12 != null) {
            if (r12.ᛸᛳᛱᛷ == null) {
                Context context = r12.ᛴᛱᛲᛵ;
                ᛴᲀᛶᛷ r2 = ᛱᛷᲇᛱ.ᛶᛴᛵᲁ;
                synchronized (r2) {
                    Object obj = r2.ᛲᛲᛸᲈ(context);
                    if (obj == null) {
                        ContentResolver contentResolver = context.getContentResolver();
                        Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                        ᲁᲁᛴ r7 = ᛱᛶᲀᲁ.ᛶᛴᛵᲁ(-1, 0, 6);
                        obj = ᛶᛱᛱᛸ.ᲈᛶᛱᛳ(new ᲁᲀᛵᲀ(new ᲁᲁᛴᛵ(contentResolver, uriFor, new ᛳᲁᛴᛳ(r7, Handler.createAsync(Looper.getMainLooper())), r7, context, null), false), ᲀᛷᛷᛱ.ᛸᛲᛵᲁ(), new ᛵᛱᲇᛷ(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                        r2.ᲁᲈᛳᛸ(context, obj);
                    }
                    r3 = (ᲀᛳᛳᛶ) obj;
                }
                r12.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ(((Number) r3.getValue()).floatValue());
                ᛲᲁᲇᛱ r1 = r12.ᛲᛲᛸᲈ;
                if (r1 != null) {
                    r12.ᛸᛳᛱᛷ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r1, new ᛵᛱᛲᛴ(r3, r12, null, (byte) 10));
                    f = r12.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ();
                } else {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("MotionDurationScale scale factor requested before recomposer loop start");
                    f = 0.0f;
                }
            } else {
                f = r12.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ();
            }
        }
        if (f >= 0.0f) {
            return f;
        }
        ᛴᲀᛵᛶ.ᲈᛵᲇᛶ("negative scale factor");
        return f;
    }

    public static ᛲᛵᛳᲈ[] ᛲᲀᛳᛶ(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, ᛷᛵᛷᛳ.ᛸᛲᛵᲁ)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unsupported version");
            return null;
        }
        int i = (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(fileInputStream, 1);
        byte[] bArr2 = ᛳᛴᛱᛸ.ᛲᲀᛳᛶ(fileInputStream, (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(fileInputStream, 4), (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2);
        try {
            ᛲᛵᛳᲈ[] r7 = ᲁᛵᛵᛶ(byteArrayInputStream, str, i);
            byteArrayInputStream.close();
            return r7;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static ᛲᛵᛳᲈ[] ᛳᲈᲁᛲ(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, ᛲᛵᛳᲈ[] r13) throws IOException {
        ᛲᛵᛳᲈ r4;
        if (byteArrayInputStream.available() == 0) {
            return new ᛲᛵᛳᲈ[0];
        }
        if (i != r13.length) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2);
            String str = new String(ᛳᛴᛱᛸ.ᛳᲈᲁᛲ(byteArrayInputStream, (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long j = ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 4);
            int i3 = (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2);
            if (r13.length <= 0) {
                r4 = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i4 = 0;
            while (true) {
                if (i4 >= r13.length) {
                    r4 = null;
                    break;
                }
                if (r13[i4].ᲈᛵᲇᛶ.equals(strSubstring)) {
                    r4 = r13[i4];
                    break;
                }
                i4++;
            }
            if (r4 == null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Missing profile key: ".concat(str));
                return null;
            }
            r4.ᛸᛲᛵᲁ = j;
            int[] iArr = ᲈᛴᛱᲇ(byteArrayInputStream, i3);
            if (Arrays.equals(bArr, ᛷᛵᛷᛳ.ᛲᛲᛸᲈ)) {
                r4.ᲇᛸᛵᛶ = i3;
                r4.ᲁᲈᲁᛶ = iArr;
            }
        }
        return r13;
    }

    public static byte[] ᛴᛱᛲᛵ(ᛲᛵᛳᲈ[] r8, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (ᛲᛵᛳᲈ r4 : r8) {
            length += ((((r4.ᛲᛲᛸᲈ << 1) + 7) & (-8)) / 8) + ᛶᛲᲁᲀ(r4.ᛶᛴᛵᲁ, r4.ᲈᛵᲇᛶ, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + (r4.ᲇᛸᛵᛶ << 1) + r4.ᛴᛱᛲᛵ;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, ᛷᛵᛷᛳ.ᲇᛸᛵᛶ)) {
            int length2 = r8.length;
            while (i < length2) {
                ᛲᛵᛳᲈ r5 = r8[i];
                ᛵᛱᛲᛴ(byteArrayOutputStream, r5, ᛶᛲᲁᲀ(r5.ᛶᛴᛵᲁ, r5.ᲈᛵᲇᛶ, bArr));
                ᛷᲀᛴᛱ(byteArrayOutputStream, r5);
                i++;
            }
        } else {
            for (ᛲᛵᛳᲈ r6 : r8) {
                ᛵᛱᛲᛴ(byteArrayOutputStream, r6, ᛶᛲᲁᲀ(r6.ᛶᛴᛵᲁ, r6.ᲈᛵᲇᛶ, bArr));
            }
            int length3 = r8.length;
            while (i < length3) {
                ᛷᲀᛴᛱ(byteArrayOutputStream, r8[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static void ᛵᛱᛲᛴ(ByteArrayOutputStream byteArrayOutputStream, ᛲᛵᛳᲈ r5, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, str.getBytes(charset).length);
        ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, r5.ᲇᛸᛵᛶ);
        ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, r5.ᛴᛱᛲᛵ, 4);
        ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, r5.ᲇᛲᛲᛳ, 4);
        ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, r5.ᛲᛲᛸᲈ, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static ᛶᲁᛵᛸ ᛵᛷᛶ(ᛶᲁᛵᛸ r10, float f, ᛸᛴᲇᲈ r12, boolean z, int i) {
        if ((i & 32) != 0) {
            f = 0.0f;
        }
        long j = ᛵᛱᛳᛵ.ᛶᛴᛵᲁ;
        return r10.ᲇᛲᛲᛳ(new ᛲᲀᛳᛸ(f, ᛲᛵᛳᛸ.ᲈᛵᲇᛶ, r12, z, j, j));
    }

    public static Object ᛵᛸᛵᛴ(Object obj, Class cls) throws IllegalAccessException {
        Iterator it = ᲇᛸᛴᲇ.ᛷᲇᛲᛷ(ᲇᛸᛴᲇ.ᛶᛵ(ᲇᛸᛴᲇ.ᛶᛱᛸᛲ(ᲇᛸᛴᲇ.ᛸᛲᲁᲀ(obj.getClass(), new ᛲᛲᛲᛳ((byte) 9)), new ᛲᛲᛲᛳ((byte) 10)), new ᛲᛲᛲᛳ((byte) 11))).iterator();
        boolean z = false;
        Object obj2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((Field) next).getType(), cls)) {
                if (!z) {
                    obj2 = next;
                    z = true;
                }
            }
            obj2 = null;
            break;
        }
        if (obj2 == null) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-751057180823552L));
            return null;
        }
        Field field = (Field) obj2;
        field.setAccessible(true);
        Object obj3 = field.get(obj);
        if (obj3 != null) {
            return obj3;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-751138785202176L));
        return null;
    }

    public static PorterDuff.Mode ᛵᲇᛴᲇ(int i) {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i != 5) {
            if (i == 9) {
                return PorterDuff.Mode.SRC_ATOP;
            }
            switch (i) {
                case 14:
                    return PorterDuff.Mode.MULTIPLY;
                case 15:
                    return PorterDuff.Mode.SCREEN;
                case 16:
                    return PorterDuff.Mode.ADD;
            }
        }
        return mode;
    }

    public static ᛲᛵᛳᲈ[] ᛶᛱᛳᛸ(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, ᛲᛵᛳᲈ[] r10) throws IOException {
        byte[] bArr3 = ᛷᛵᛷᛳ.ᲁᲈᲁᛶ;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, ᛷᛵᛷᛳ.ᛸᛳᛱᛷ)) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unsupported meta version");
                return null;
            }
            int i = (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(fileInputStream, 2);
            byte[] bArr4 = ᛳᛴᛱᛸ.ᛲᲀᛳᛶ(fileInputStream, (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(fileInputStream, 4), (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr4);
            try {
                ᛲᛵᛳᲈ[] r8 = ᛳᲈᲁᛲ(byteArrayInputStream, bArr2, i, r10);
                byteArrayInputStream.close();
                return r8;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(ᛷᛵᛷᛳ.ᲇᛲᛲᛳ, bArr2)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unsupported meta version");
            return null;
        }
        int i2 = (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(fileInputStream, 1);
        byte[] bArr5 = ᛳᛴᛱᛸ.ᛲᲀᛳᛶ(fileInputStream, (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(fileInputStream, 4), (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr5);
        try {
            ᛲᛵᛳᲈ[] r9 = ᲇᲈᛷᲈ(byteArrayInputStream2, i2, r10);
            byteArrayInputStream2.close();
            return r9;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static String ᛶᛲᲁᲀ(String str, String str2, byte[] bArr) {
        byte[] bArr2 = ᛷᛵᛷᛳ.ᛴᛱᛲᛵ;
        byte[] bArr3 = ᛷᛵᛷᛳ.ᛲᛲᛸᲈ;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static void ᛶᛲᲈᲈ(ByteArrayOutputStream byteArrayOutputStream, int i, ᛲᛵᛳᲈ r12) throws IOException {
        int i2 = r12.ᛲᛲᛸᲈ;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : r12.ᛸᛳᛱᛷ.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) (bArr[i6] | (1 << (i5 % 8)));
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static final void ᛶᛴᛵᲁ(int i, ᲀᛸᲁᛱ r12, ᛷᛲᲁᛶ r13, ᛶᲁᲀᲁ r14, int i2) {
        r14.ᲇᛳᛸᛱ(-793748010);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-161319516377088L);
        int i3 = (r14.ᛸᛲᛵᲁ(i) ? 4 : 2) | i2 | (r14.ᲁᲈᲁᛶ(r12) ? 32 : 16) | (r14.ᲁᲈᲁᛶ(r13) ? 256 : 128);
        if (r14.ᛶᛵ(i3 & 1, (i3 & 147) != 146)) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-162504927350784L);
            Object obj = r14.ᛶᛲᲈᲈ();
            ᛴᛶᛲᲀ r4 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (obj == r4) {
                obj = new ᛲᛷᛴᛵ();
                r14.ᲇᛴᲈᲈ(obj);
            }
            ᛲᛷᛴᛵ r8 = (ᛲᛷᛴᛵ) obj;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-162702495846400L);
            Object obj2 = r14.ᛶᛲᲈᲈ();
            if (obj2 == r4) {
                obj2 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.TRUE);
                r14.ᲇᛴᲈᲈ(obj2);
            }
            ᛶᛴᛶᛵ r3 = (ᛶᛴᛶᛵ) obj2;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-162900064342016L);
            boolean z = (i3 & 14) == 4;
            Object obj3 = r14.ᛶᛲᲈᲈ();
            if (z || obj3 == r4) {
                obj3 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(new ᲀᛷᛳᲇ(ᛴᛸᛳᛶ.ᲈᛵᲇᛶ(i)));
                r14.ᲇᛴᲈᲈ(obj3);
            }
            ᛶᛴᛶᛵ r6 = (ᛶᛴᛶᛵ) obj3;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-163097632837632L);
            Object obj4 = r14.ᛶᛲᲈᲈ();
            if (obj4 == r4) {
                obj4 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(null);
                r14.ᲇᛴᲈᲈ(obj4);
            }
            ᛶᛴᛶᛵ r5 = (ᛶᛴᛶᛵ) obj4;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-163295201333248L);
            Object obj5 = r14.ᛶᛲᲈᲈ();
            if (obj5 == r4) {
                obj5 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
                r14.ᲇᛴᲈᲈ(obj5);
            }
            ᛷᛵᛷᛳ.ᲇᛲᛲᛳ(r8, null, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(295039942, new ᛶᛷᲈ(r3, r13, r12, (ᛶᛴᛶᛵ) obj5, r5, r6), r14), r14, 390);
        } else {
            r14.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r0 = r14.ᛸᛳᛶᲁ();
        if (r0 != null) {
            r0.ᛸᛲᛵᲁ = new ᲁᲀᲁᛶ(i, r12, r13, i2);
        }
    }

    public static boolean ᛶᲈᛸ(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, ᛲᛵᛳᲈ[] r22) throws IOException {
        int i;
        int length;
        byte[] bArr2 = ᛷᛵᛷᛳ.ᛲᛲᛸᲈ;
        byte[] bArr3 = ᛷᛵᛷᛳ.ᛴᛱᛲᛵ;
        byte[] bArr4 = ᛷᛵᛷᛳ.ᲇᛲᛲᛳ;
        int i2 = 0;
        if (Arrays.equals(bArr, bArr4)) {
            ArrayList arrayList = new ArrayList(3);
            ArrayList arrayList2 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream2, r22.length);
                int i3 = 2;
                for (ᛲᛵᛳᲈ r13 : r22) {
                    ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream2, r13.ᲇᛲᛲᛳ, 4);
                    ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream2, r13.ᛸᛲᛵᲁ, 4);
                    ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream2, r13.ᛲᛲᛸᲈ, 4);
                    String str = ᛶᛲᲁᲀ(r13.ᛶᛴᛵᲁ, r13.ᲈᛵᲇᛶ, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = str.getBytes(charset).length;
                    ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream2, length2);
                    i3 = i3 + 14 + length2;
                    byteArrayOutputStream2.write(str.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i3 != byteArray.length) {
                    throw new IllegalStateException("Expected size " + i3 + ", does not match actual size " + byteArray.length);
                }
                ᛴᛴᛲᲀ r11 = new ᛴᛴᛲᲀ(1, byteArray, false);
                byteArrayOutputStream2.close();
                arrayList.add(r11);
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                int i4 = 0;
                int i5 = 0;
                while (i4 < r22.length) {
                    try {
                        ᛲᛵᛳᲈ r12 = r22[i4];
                        ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream3, i4);
                        ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream3, r12.ᲇᛸᛵᛶ);
                        i5 = i5 + 4 + (r12.ᲇᛸᛵᛶ << 1);
                        int[] iArr = r12.ᲁᲈᲁᛶ;
                        int length3 = iArr.length;
                        int i6 = i2;
                        while (i2 < length3) {
                            int i7 = iArr[i2];
                            ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream3, i7 - i6);
                            i2++;
                            i6 = i7;
                        }
                        i4++;
                        i2 = 0;
                    } catch (Throwable th) {
                        try {
                            byteArrayOutputStream3.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                int i8 = 2;
                byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                if (i5 != byteArray2.length) {
                    throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray2.length);
                }
                ᛴᛴᛲᲀ r7 = new ᛴᛴᛲᲀ(3, byteArray2, true);
                byteArrayOutputStream3.close();
                arrayList.add(r7);
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                int i9 = 0;
                int i10 = 0;
                while (i9 < r22.length) {
                    try {
                        ᛲᛵᛳᲈ r9 = r22[i9];
                        Iterator it = r9.ᛸᛳᛱᛷ.entrySet().iterator();
                        int iIntValue = 0;
                        while (it.hasNext()) {
                            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                        }
                        ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                        try {
                            ᛶᛲᲈᲈ(byteArrayOutputStream5, iIntValue, r9);
                            byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                            byteArrayOutputStream5.close();
                            ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                            try {
                                ᲇᛱᲈᛵ(byteArrayOutputStream6, r9);
                                byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                                byteArrayOutputStream6.close();
                                ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream4, i9);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i11 = i10 + 6;
                                int i12 = i9;
                                ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream4, length4, 4);
                                ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream4, iIntValue);
                                byteArrayOutputStream4.write(byteArray3);
                                byteArrayOutputStream4.write(byteArray4);
                                i10 = i11 + length4;
                                i9 = i12 + 1;
                            } catch (Throwable th3) {
                                try {
                                    byteArrayOutputStream6.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                byteArrayOutputStream5.close();
                                throw th5;
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                                throw th5;
                            }
                        }
                    } catch (Throwable th7) {
                        try {
                            byteArrayOutputStream4.close();
                            throw th7;
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                            throw th7;
                        }
                    }
                }
                byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
                if (i10 != byteArray5.length) {
                    throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray5.length);
                }
                ᛴᛴᛲᲀ r3 = new ᛴᛴᛲᲀ(4, byteArray5, true);
                byteArrayOutputStream4.close();
                arrayList.add(r3);
                long size = 12 + ((long) (arrayList.size() << 4));
                ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, arrayList.size(), 4);
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    ᛴᛴᛲᲀ r4 = (ᛴᛴᛲᲀ) arrayList.get(i13);
                    int i14 = r4.ᛶᛴᛵᲁ;
                    byte[] bArr5 = r4.ᲈᛵᲇᛶ;
                    if (i14 == 1) {
                        i = 0;
                    } else if (i14 == i8) {
                        i = 1;
                    } else if (i14 == 3) {
                        i = 2;
                    } else if (i14 == 4) {
                        i = 3;
                    } else {
                        if (i14 != 5) {
                            throw null;
                        }
                        i = 4;
                    }
                    ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, i, 4);
                    ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, size, 4);
                    if (r4.ᲇᛲᛲᛳ) {
                        long length5 = bArr5.length;
                        byte[] bArr6 = ᛳᛴᛱᛸ.ᛴᛱᛲᛵ(bArr5);
                        arrayList2.add(bArr6);
                        ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, bArr6.length, 4);
                        ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, length5, 4);
                        length = bArr6.length;
                    } else {
                        arrayList2.add(bArr5);
                        ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, bArr5.length, 4);
                        ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, 0L, 4);
                        length = bArr5.length;
                    }
                    size += (long) length;
                    i13++;
                    i8 = 2;
                }
                for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                    byteArrayOutputStream.write((byte[]) arrayList2.get(i15));
                }
            } catch (Throwable th9) {
                try {
                    byteArrayOutputStream2.close();
                    throw th9;
                } catch (Throwable th10) {
                    th9.addSuppressed(th10);
                    throw th9;
                }
            }
        } else {
            byte[] bArr7 = ᛷᛵᛷᛳ.ᛸᛲᛵᲁ;
            if (Arrays.equals(bArr, bArr7)) {
                byte[] bArr8 = ᛴᛱᛲᛵ(r22, bArr7);
                ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, r22.length, 1);
                ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, bArr8.length, 4);
                byte[] bArr9 = ᛳᛴᛱᛸ.ᛴᛱᛲᛵ(bArr8);
                ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, bArr9.length, 4);
                byteArrayOutputStream.write(bArr9);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, r22.length, 1);
                for (ᛲᛵᛳᲈ r5 : r22) {
                    int size2 = r5.ᛸᛳᛱᛷ.size() << 2;
                    String str2 = ᛶᛲᲁᲀ(r5.ᛶᛴᛵᲁ, r5.ᲈᛵᲇᛶ, bArr3);
                    Charset charset2 = StandardCharsets.UTF_8;
                    ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, str2.getBytes(charset2).length);
                    ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, r5.ᲁᲈᲁᛶ.length);
                    ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, size2, 4);
                    ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, r5.ᲇᛲᛲᛳ, 4);
                    byteArrayOutputStream.write(str2.getBytes(charset2));
                    Iterator it2 = r5.ᛸᛳᛱᛷ.keySet().iterator();
                    while (it2.hasNext()) {
                        ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                        ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, 0);
                    }
                    for (int i16 : r5.ᲁᲈᲁᛶ) {
                        ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, i16);
                    }
                }
            } else {
                byte[] bArr10 = ᛷᛵᛷᛳ.ᲇᛸᛵᛶ;
                if (Arrays.equals(bArr, bArr10)) {
                    byte[] bArr11 = ᛴᛱᛲᛵ(r22, bArr10);
                    ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, r22.length, 1);
                    ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, bArr11.length, 4);
                    byte[] bArr12 = ᛳᛴᛱᛸ.ᛴᛱᛲᛵ(bArr11);
                    ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, bArr12.length, 4);
                    byteArrayOutputStream.write(bArr12);
                    return true;
                }
                if (!Arrays.equals(bArr, bArr2)) {
                    return false;
                }
                ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, r22.length);
                for (ᛲᛵᛳᲈ r6 : r22) {
                    String str3 = r6.ᛶᛴᛵᲁ;
                    TreeMap treeMap = r6.ᛸᛳᛱᛷ;
                    String str4 = ᛶᛲᲁᲀ(str3, r6.ᲈᛵᲇᛶ, bArr2);
                    Charset charset3 = StandardCharsets.UTF_8;
                    ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, str4.getBytes(charset3).length);
                    ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, treeMap.size());
                    ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, r6.ᲁᲈᲁᛶ.length);
                    ᛳᛴᛱᛸ.ᛷᲀᛴᛱ(byteArrayOutputStream, r6.ᲇᛲᛲᛳ, 4);
                    byteArrayOutputStream.write(str4.getBytes(charset3));
                    Iterator it3 = treeMap.keySet().iterator();
                    while (it3.hasNext()) {
                        ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, ((Integer) it3.next()).intValue());
                    }
                    for (int i17 : r6.ᲁᲈᲁᛶ) {
                        ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, i17);
                    }
                }
            }
        }
        return true;
    }

    public static void ᛷᲀᛴᛱ(ByteArrayOutputStream byteArrayOutputStream, ᛲᛵᛳᲈ r9) throws IOException {
        ᲇᛱᲈᛵ(byteArrayOutputStream, r9);
        int i = r9.ᛲᛲᛸᲈ;
        int[] iArr = r9.ᲁᲈᲁᛶ;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : r9.ᛸᛳᛱᛷ.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) (bArr[i7] | (1 << (i6 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static final ᲀᲈᲈᛴ ᛷᲈᛸᲀ(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new ᲀᲈᲈᛴ(matcher, charSequence);
        }
        return null;
    }

    public static final Object ᛸᛲᛵᲁ(ᲈᛸᛵᲈ r2, ᲀᛸᲁᛱ r3, ᛸᛲᲇᛶ r4) {
        ᲁᲇᛷᛱ r0 = r4.ᛲᛲᛸᲈ;
        if (!r2.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ()) {
            return ᛱᛶᲀᲁ.ᛸᛳᛶᲁ(r0).ᛶᛴᛵᲁ(new ᲇᲁᲁᲀ(r3, (byte) 5), r4);
        }
        if (r0.ᛳᲈᲁᛲ(ᛱᲇᛵ.ᲁᲈᛳᛸ) == null) {
            return ᛱᛶᲀᲁ.ᛸᛳᛶᲁ(r0).ᛶᛴᛵᲁ(r3, r4);
        }
        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        return null;
    }

    public static final void ᛸᛳᛱᛷ(ᲇᛵᛵᛷ r2, long j, float f, ᲈᛸᛵᲈ r6, ᛲᲈᲇᛷ r7, ᲀᛸᲁᛱ r8) {
        long j2 = f == 0.0f ? r6.ᛶᛴᛵᲁ() : (long) ((j - r2.ᲈᛵᲇᛶ) / f);
        r2.ᛴᛱᛲᛵ = j;
        r2.ᛸᛲᛵᲁ.setValue(r6.ᲈᛵᲇᛶ(j2));
        r2.ᲇᛸᛵᛶ = r6.ᲇᛲᛲᛳ(j2);
        if (j2 >= r6.ᛶᛴᛵᲁ()) {
            r2.ᛲᛲᛸᲈ = r2.ᛴᛱᛲᛵ;
            r2.ᲁᲈᲁᛶ.setValue(Boolean.FALSE);
        }
        ᲁᛱᲀᲈ(r2, r7);
        r8.ᲁᲈᲁᛶ(r2);
    }

    public static final void ᛸᛳᛶᲁ(ᛶᲀᛲᛶ r0) {
        ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r0).ᲁᛵᛵᛶ();
    }

    public static final boolean ᛸᛴᲈᛳ(String str) {
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static final ᛴᛱᛳᲁ ᲀᛵᛵᲁ(Enum[] enumArr) {
        return new ᛴᛱᛳᲁ(enumArr);
    }

    public static long ᲀᲈᛳᲁ(double d) {
        if (!Double.isNaN(d)) {
            return Math.round(d);
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Cannot round NaN value.");
        return 0L;
    }

    public static final void ᲁᛱᲀᲈ(ᲇᛵᛵᛷ r5, ᛲᲈᲇᛷ r6) {
        r6.ᛲᛲᛸᲈ.setValue(r5.ᛸᛲᛵᲁ.getValue());
        ᛴᛸᲁᛴ r0 = r6.ᲁᲈᲁᛶ;
        ᛴᛸᲁᛴ r1 = r5.ᲇᛸᛵᛶ;
        int i = r0.ᲈᛵᲇᛶ();
        for (int i2 = 0; i2 < i; i2++) {
            r0.ᲇᛸᛵᛶ(i2, r1.ᛶᛴᛵᲁ(i2));
        }
        r6.ᲀᛵᛵᲁ = r5.ᛲᛲᛸᲈ;
        r6.ᛸᛳᛱᛷ = r5.ᛴᛱᛲᛵ;
        r6.ᛷᲈᛸᲀ = ((Boolean) r5.ᲁᲈᲁᛶ.getValue()).booleanValue();
    }

    public static Drawable ᲁᛱᲇᛳ(Context context, int i) {
        return ᛱᛶᛶᲇ.ᲇᛲᛲᛳ().ᛸᛲᛵᲁ(context, i);
    }

    public static ᛲᛵᛳᲈ[] ᲁᛵᛵᛶ(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new ᛲᛵᛳᲈ[0];
        }
        ᛲᛵᛳᲈ[] r2 = new ᛲᛵᛳᲈ[i];
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2);
            int i5 = (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2);
            r2[i3] = new ᛲᛵᛳᲈ(str, new String(ᛳᛴᛱᛸ.ᛳᲈᲁᛲ(byteArrayInputStream, i4), StandardCharsets.UTF_8), ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 4), i5, (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 4), (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 4), new int[i5], new TreeMap());
        }
        int i6 = 0;
        while (i6 < i) {
            ᛲᛵᛳᲈ r6 = r2[i6];
            int iAvailable = byteArrayInputStream.available();
            int i7 = r6.ᛴᛱᛲᛵ;
            int i8 = r6.ᛲᛲᛸᲈ;
            TreeMap treeMap = r6.ᛸᛳᛱᛷ;
            int i9 = iAvailable - i7;
            int i10 = i2;
            while (byteArrayInputStream.available() > i9) {
                i10 += (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i10), 1);
                int i11 = (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2);
                while (i11 > 0) {
                    ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2);
                    int i12 = (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 1);
                    if (i12 != 6 && i12 != 7) {
                        while (i12 > 0) {
                            ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 1);
                            int i13 = i2;
                            int i14 = i6;
                            for (int i15 = (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 1); i15 > 0; i15--) {
                                ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2);
                            }
                            i12--;
                            i2 = i13;
                            i6 = i14;
                        }
                    }
                    i11--;
                    i2 = i2;
                    i6 = i6;
                }
            }
            int i16 = i2;
            int i17 = i6;
            if (byteArrayInputStream.available() != i9) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Read too much data during profile line parse");
                return null;
            }
            r6.ᲁᲈᲁᛶ = ᲈᛴᛱᲇ(byteArrayInputStream, r6.ᲇᛸᛵᛶ);
            BitSet bitSetValueOf = BitSet.valueOf(ᛳᛴᛱᛸ.ᛳᲈᲁᛲ(byteArrayInputStream, (((i8 << 1) + 7) & (-8)) / 8));
            for (int i18 = i16; i18 < i8; i18++) {
                int i19 = bitSetValueOf.get(i18) ? 2 : i16;
                if (bitSetValueOf.get(i18 + i8)) {
                    i19 |= 4;
                }
                if (i19 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i18));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i16);
                    }
                    treeMap.put(Integer.valueOf(i18), Integer.valueOf(numValueOf.intValue() | i19));
                }
            }
            i6 = i17 + 1;
            i2 = i16;
        }
        return r2;
    }

    public static ᲈᛴᛳᛲ ᲁᛵᲀᛵ(ᛶᲀᲇᲁ r1) {
        ᲈᛴᛳᛲ r0 = new ᲈᛴᛳᛲ();
        r0.ᛸᛳᛱᛷ = ᛷᛴᛱᲀ.ᲀᛵᛵᲁ(r0, r0, r1);
        return r0;
    }

    public static ᛷᛷᲇᛵ ᲁᲈᛳᛸ(ᛷᛷᲇᛵ r10) {
        double dRint = Math.rint(r10.ᲈᛵᲇᛶ);
        return (((90.0d > dRint ? 1 : (90.0d == dRint ? 0 : -1)) <= 0 && (dRint > 111.0d ? 1 : (dRint == 111.0d ? 0 : -1)) <= 0) && ((Math.rint(r10.ᲇᛲᛲᛳ) > 16.0d ? 1 : (Math.rint(r10.ᲇᛲᛲᛳ) == 16.0d ? 0 : -1)) > 0) && (Math.rint(r10.ᛸᛲᛵᲁ) < 65.0d)) ? ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(r10.ᲈᛵᲇᛶ, r10.ᲇᛲᛲᛳ, 70.0d) : r10;
    }

    public static final int ᲁᲈᲁᛶ(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    public static void ᲇᛱᲈᛵ(ByteArrayOutputStream byteArrayOutputStream, ᛲᛵᛳᲈ r5) throws IOException {
        int i = 0;
        for (Map.Entry entry : r5.ᛸᛳᛱᛷ.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, iIntValue - i);
                ᛳᛴᛱᛸ.ᛵᛱᛲᛴ(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }

    public static int ᲇᛵᲀᛷ(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Cannot round NaN value.");
        return 0;
    }

    public static final ᛶᲁᛵᛸ ᲇᲈᛱᛵ(ᛶᲁᛵᛸ r1, ᲀᛸᲁᛱ r2) {
        return r1.ᲇᛲᛲᛳ(new ᲀᛸᛴᛳ(r2));
    }

    public static ᛲᛵᛳᲈ[] ᲇᲈᛷᲈ(ByteArrayInputStream byteArrayInputStream, int i, ᛲᛵᛳᲈ[] r11) {
        if (byteArrayInputStream.available() == 0) {
            return new ᛲᛵᛳᲈ[0];
        }
        if (i != r11.length) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2);
            iArr[i2] = (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2);
            strArr[i2] = new String(ᛳᛴᛱᛸ.ᛳᲈᲁᛲ(byteArrayInputStream, i3), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i; i4++) {
            ᛲᛵᛳᲈ r4 = r11[i4];
            if (!r4.ᲈᛵᲇᛶ.equals(strArr[i4])) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i5 = iArr[i4];
            r4.ᲇᛸᛵᛶ = i5;
            r4.ᲁᲈᲁᛶ = ᲈᛴᛱᲇ(byteArrayInputStream, i5);
        }
        return r11;
    }

    public static int[] ᲈᛴᛱᲇ(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) ᛳᛴᛱᛸ.ᲇᲀᛴᛸ(byteArrayInputStream, 2);
            iArr[i3] = i2;
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00cf A[Catch: CancellationException -> 0x010e, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x010e, blocks: (B:37:0x00bd, B:39:0x00cf), top: B:70:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:51:0x010b  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0129  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fe, code lost:
    
        if (ᛸᛲᛵᲁ(r3, r5, r8) == r12) goto L45;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00fe -> B:46:0x0101). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ᲈᛵᲇᛶ(ᛲᲈᲇᛷ r22, ᲈᛸᛵᲈ r23, long j, final ᲀᛸᲁᛱ r26, ᲀᛶᛲᲀ r27) {
        ᛸᛲᲇᛶ r1;
        final ᛲᲈᲇᛷ r5;
        ᛶᲀᛳᛲ r7;
        ᛲᲈᲇᛷ r4;
        ᲀᛸᲁᛱ r0;
        ᛶᲀᛳᛲ r2;
        ᛶᲀᛳᛲ r3;
        ᲇᛵᛵᛷ r6;
        ᲇᛵᛵᛷ r8;
        final ᛶᲀᛳᛲ r24;
        final ᛲᲈᲇᛷ r28;
        final ᲈᛸᛵᲈ r9 = r23;
        if (r27 instanceof ᛸᛲᲇᛶ) {
            r1 = (ᛸᛲᲇᛶ) r27;
            int i = r1.ᲁᛱᲇᛳ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᲁᛱᲇᛳ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᛸᛲᲇᛶ(r27);
            }
        } else {
            r1 = new ᛸᛲᲇᛶ(r27);
        }
        ᛸᛲᲇᛶ r10 = r1;
        ᲁᲇᛷᛱ r11 = r10.ᛲᛲᛸᲈ;
        Object obj = r10.ᛶᛲᲁᲀ;
        int i2 = r10.ᲁᛱᲇᛳ;
        byte b = 0;
        ᛱᲇᛶ r12 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            if (i2 == 0) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                final Object obj2 = r9.ᲈᛵᲇᛶ(0L);
                final ᛴᛸᲁᛴ r15 = r9.ᲇᛲᛲᛳ(0L);
                final ᛶᲀᛳᛲ r13 = new ᛶᲀᛳᛲ();
                if (j == Long.MIN_VALUE) {
                    try {
                        final float f = ᛲᛴᲁᛷ(r11);
                        r5 = r22;
                        try {
                            ᲀᛸᲁᛱ r14 = new ᲀᛸᲁᛱ() { // from class: yyds.ᛴᛳᛲᛴ
                                @Override // yyds.ᲀᛸᲁᛱ
                                public final Object ᲁᲈᲁᛶ(Object obj3) {
                                    long jLongValue = ((Long) obj3).longValue();
                                    ᲈᛸᛵᲈ r16 = r9;
                                    ᲀᛶᛵᲈ r17 = r16.ᲈᛵᲇᛶ;
                                    Object obj4 = r16.ᲇᛲᛲᛳ;
                                    ᛲᲈᲇᛷ r18 = r5;
                                    ᲇᛵᛵᛷ r19 = new ᲇᛵᛵᛷ(obj2, r15, jLongValue, obj4, jLongValue, new ᛶᲇᛱᲀ(r18, (byte) 1));
                                    ᛶᛵᲈ.ᛸᛳᛱᛷ(r19, jLongValue, f, r16, r18, r26);
                                    r13.ᛴᛱᛲᛵ = r19;
                                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                                }
                            };
                            r7 = r13;
                            try {
                                r10.ᛸᛳᛱᛷ = r5;
                                r10.ᲀᛵᛵᲁ = r9;
                                r10.ᛷᲈᛸᲀ = r26;
                                r10.ᲁᲈᛳᛸ = r7;
                                r10.ᲁᛱᲇᛳ = 1;
                                if (ᛸᛲᛵᲁ(r9, r14, r10) != r12) {
                                    r4 = r5;
                                    r0 = r26;
                                    r2 = r7;
                                }
                                return r12;
                            } catch (CancellationException e) {
                                e = e;
                                r4 = r5;
                                r2 = r7;
                            }
                        } catch (CancellationException e2) {
                            e = e2;
                            r7 = r13;
                            r4 = r5;
                            r2 = r7;
                            r6 = (ᲇᛵᛵᛷ) r2.ᛴᛱᛲᛵ;
                            if (r6 != null) {
                                r6.ᲁᲈᲁᛶ.setValue(Boolean.FALSE);
                            }
                            r8 = (ᲇᛵᛵᛷ) r2.ᛴᛱᛲᛵ;
                            if (r8 != null) {
                                r4.ᛷᲈᛸᲀ = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        r5 = r22;
                    }
                } else {
                    r7 = r13;
                    try {
                        ᲇᛵᛵᛷ r16 = new ᲇᛵᛵᛷ(obj2, r15, j, r9.ᲇᛲᛲᛳ, j, new ᛶᲇᛱᲀ(r22, b));
                        ᛸᛳᛱᛷ(r16, j, ᛲᛴᲁᛷ(r11), r9, r22, r26);
                        r7.ᛴᛱᛲᛵ = r16;
                        r4 = r22;
                        r9 = r23;
                        r0 = r26;
                        r3 = r7;
                        if (((Boolean) ((ᲇᛵᛵᛷ) r3.ᛴᛱᛲᛵ).ᲁᲈᲁᛶ.getValue()).booleanValue()) {
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                        try {
                            final float f2 = ᛲᛴᲁᛷ(r10.ᛲᛲᛸᲈ);
                            final ᲀᛸᲁᛱ r29 = r0;
                            r24 = r3;
                            final ᲈᛸᛵᲈ r25 = r9;
                            r28 = r4;
                            ᲀᛸᲁᛱ r17 = new ᲀᛸᲁᛱ() { // from class: yyds.ᲈᛱᛱᛳ
                                @Override // yyds.ᲀᛸᲁᛱ
                                public final Object ᲁᲈᲁᛶ(Object obj3) {
                                    ᛶᛵᲈ.ᛸᛳᛱᛷ((ᲇᛵᛵᛷ) r24.ᛴᛱᛲᛵ, ((Long) obj3).longValue(), f2, r25, r28, r29);
                                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                                }
                            };
                            r2 = r24;
                            r9 = r25;
                            r4 = r28;
                            r0 = r29;
                            r10.ᛸᛳᛱᛷ = r4;
                            r10.ᲀᛵᛵᲁ = r9;
                            r10.ᛷᲈᛸᲀ = r0;
                            r10.ᲁᲈᛳᛸ = r2;
                            r10.ᲁᛱᲇᛳ = 2;
                        } catch (CancellationException e4) {
                            e = e4;
                            r2 = r24;
                            r4 = r28;
                        }
                    } catch (CancellationException e5) {
                        e = e5;
                        r4 = r22;
                        r2 = r7;
                    }
                }
                r2 = r7;
                r6 = (ᲇᛵᛵᛷ) r2.ᛴᛱᛲᛵ;
                if (r6 != null) {
                    r6.ᲁᲈᲁᛶ.setValue(Boolean.FALSE);
                }
                r8 = (ᲇᛵᛵᛷ) r2.ᛴᛱᛲᛵ;
                if (r8 != null && r8.ᛴᛱᛲᛵ == r4.ᛸᛳᛱᛷ) {
                    r4.ᛷᲈᛸᲀ = false;
                }
                throw e;
            }
            if (i2 != 1 && i2 != 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r2 = r10.ᲁᲈᛳᛸ;
            r0 = r10.ᛷᲈᛸᲀ;
            r9 = r10.ᲀᛵᛵᲁ;
            r4 = r10.ᛸᛳᛱᛷ;
            try {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            } catch (CancellationException e6) {
                e = e6;
            }
            r3 = r2;
            if (((Boolean) ((ᲇᛵᛵᛷ) r3.ᛴᛱᛲᛵ).ᲁᲈᲁᛶ.getValue()).booleanValue()) {
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            final float f3 = ᛲᛴᲁᛷ(r10.ᛲᛲᛸᲈ);
            final ᲀᛸᲁᛱ r210 = r0;
            r24 = r3;
            final ᲈᛸᛵᲈ r211 = r9;
            r28 = r4;
            ᲀᛸᲁᛱ r18 = new ᲀᛸᲁᛱ() { // from class: yyds.ᲈᛱᛱᛳ
                @Override // yyds.ᲀᛸᲁᛱ
                public final Object ᲁᲈᲁᛶ(Object obj3) {
                    ᛶᛵᲈ.ᛸᛳᛱᛷ((ᲇᛵᛵᛷ) r24.ᛴᛱᛲᛵ, ((Long) obj3).longValue(), f3, r211, r28, r210);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
            r2 = r24;
            r9 = r211;
            r4 = r28;
            r0 = r210;
            r10.ᛸᛳᛱᛷ = r4;
            r10.ᲀᛵᛵᲁ = r9;
            r10.ᛷᲈᛸᲀ = r0;
            r10.ᲁᲈᛳᛸ = r2;
            r10.ᲁᛱᲇᛳ = 2;
        } catch (CancellationException e7) {
            e = e7;
            r2 = r3;
        }
        r6 = (ᲇᛵᛵᛷ) r2.ᛴᛱᛲᛵ;
        if (r6 != null) {
            r6.ᲁᲈᲁᛶ.setValue(Boolean.FALSE);
        }
        r8 = (ᲇᛵᛵᛷ) r2.ᛴᛱᛲᛵ;
        if (r8 != null) {
            r4.ᛷᲈᛸᲀ = false;
        }
        throw e;
    }

    public static MappedByteBuffer ᲈᛶᛱᛳ(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public abstract void ᲇᛲᛲᛳ();

    public abstract List ᲇᛸᛵᛶ(String str, List list);

    public abstract void ᲇᲀᛴᛸ(ᛶᲀᲁᛲ r1);
}
