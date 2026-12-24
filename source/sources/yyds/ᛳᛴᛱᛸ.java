package yyds;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛳᛴᛱᛸ {
    public static final double[][] ᛶᛴᛵᲁ = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    public static final double[] ᲈᛵᲇᛶ = {95.047d, 100.0d, 108.883d};
    public static final ᛳᲈᲁᛴ ᲇᛲᛲᛳ = new ᛳᲈᲁᛴ(new ᛶᲀᲁᛲ());
    public static final ᲀᛷᲇᛵ ᛸᛲᛵᲁ = new ᲀᛷᲇᛵ(11);
    public static final char[] ᲇᛸᛵᛶ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static final void ᛱᛸᛷᛸ(ᛸᛴᛲᛱ r2, int i) {
        Object next;
        Iterator<T> it = r2.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ᲀᛷᲈᲁ) ((Map.Entry) next).getKey()).ᛲᛲᛸᲈ != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || entry.getValue() == null) {
            return;
        }
        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
    }

    public static int ᛲᛲᛸᲈ(double d) {
        double d2 = d / 100.0d;
        return (int) ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(Math.rint((d2 <= 0.0031308d ? d2 * 12.92d : (Math.pow(d2, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d), 0.0d, 255.0d);
    }

    public static byte[] ᛲᲀᛳᛶ(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i3 == i) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static byte[] ᛳᲈᲁᛲ(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Not enough bytes to read: "));
                return null;
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] ᛴᛱᛲᛵ(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static void ᛵᛱᛲᛴ(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        ᛷᲀᛴᛱ(byteArrayOutputStream, i, 2);
    }

    public static int ᛵᛷᛶ(int i, int i2, int i3) throws IOException {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
        return 0;
    }

    public static List ᛵᛸᛵᛴ(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        int length = jSONArrayOptJSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(ᛵᲇᛴᲇ(jSONArrayOptJSONArray.opt(i)));
        }
        return arrayList;
    }

    public static String ᛵᲇᛴᲇ(Object obj) {
        String string;
        ᲀᛳᛱᲈ r0;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString()) == null) {
            return null;
        }
        try {
            ᲁᛳᲇ r1 = new ᲁᛳᲇ();
            r1.ᲇᛸᛵᛶ(null, string);
            r0 = r1.ᲈᛵᲇᛶ();
        } catch (IllegalArgumentException unused) {
            r0 = null;
        }
        if (r0 != null && r0.ᲈᛵᲇᛶ.length() == 0 && r0.ᲇᛲᛲᛳ.length() == 0) {
            return string;
        }
        return null;
    }

    public static void ᛶᛱᛳᛸ(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static final ᲇᲁᛴᲇ ᛶᛲᲁᲀ(ᛵᲁᛲᲇ r2) {
        ᲀᛸᲁᛱ r3;
        ArrayList arrayList = new ArrayList();
        Object obj = r2.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛶᛴᛵᲁ);
        if (obj == null) {
            obj = null;
        }
        ᛵᲈᛲᛴ r4 = (ᛵᲈᛲᛴ) obj;
        if (r4 == null || (r3 = (ᲀᛸᲁᛱ) r4.ᲈᛵᲇᛶ) == null || !((Boolean) r3.ᲁᲈᲁᛶ(arrayList)).booleanValue()) {
            return null;
        }
        return (ᲇᲁᛴᲇ) arrayList.get(0);
    }

    public static double ᛶᛲᲈᲈ(double d) {
        double d2 = (d + 16.0d) / 116.0d;
        double d3 = d2 * d2 * d2;
        if (d3 <= 0.008856451679035631d) {
            d3 = ((116.0d * d2) - 16.0d) / 903.2962962962963d;
        }
        return d3 * 100.0d;
    }

    public static final void ᛶᛴᛵᲁ(final ᛷᛲᲁᛶ r23, final ᛶᲁᛵᛸ r24, final boolean z, final ᛸᛴᲇᲈ r26, final long j, final long j2, final ᲁᛸᲁᛸ r31, final ᲁᛷᛷᛴ r32, ᛶᲁᲀᲁ r33, final int i) {
        ᛷᛲᲁᛶ r1;
        int i2;
        boolean z2;
        ᛸᛴᲇᲈ r4;
        long j3;
        ᲁᛸᲁᛸ r9;
        r33.ᲇᛳᛸᛱ(1108603075);
        if ((i & 6) == 0) {
            r1 = r23;
            i2 = (r33.ᲁᲈᲁᛶ(r1) ? 4 : 2) | i;
        } else {
            r1 = r23;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= r33.ᛴᛱᛲᛵ(r24) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z2 = z;
            i2 |= r33.ᛲᛲᛸᲈ(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i & 3072) == 0) {
            r4 = r26;
            i2 |= r33.ᛴᛱᛲᛵ(r4) ? 2048 : 1024;
        } else {
            r4 = r26;
        }
        if ((i & 24576) == 0) {
            j3 = j;
            i2 |= r33.ᲇᛸᛵᛶ(j3) ? 16384 : 8192;
        } else {
            j3 = j;
        }
        if ((196608 & i) == 0) {
            i2 |= r33.ᲇᛸᛵᛶ(j2) ? 131072 : 65536;
        }
        int i3 = i2 | 14155776;
        if ((100663296 & i) == 0) {
            i3 |= r33.ᛴᛱᛲᛵ(null) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            r9 = r31;
            i3 |= r33.ᛴᛱᛲᛵ(r9) ? 536870912 : 268435456;
        } else {
            r9 = r31;
        }
        if (r33.ᛶᛵ(i3 & 1, (306783379 & i3) != 306783378)) {
            r33.ᛶᛷᛷᛶ();
            if ((i & 1) != 0 && !r33.ᲇᲈᛷᲈ()) {
                r33.ᛶᛱᛸᛲ();
            }
            r33.ᛵᛷᛶ();
            r33.ᛷᲀᛸᛶ(-1903720360);
            Object obj = r33.ᛶᛲᲈᲈ();
            if (obj == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                obj = new ᛶᛵᲁᛵ();
                r33.ᲇᛴᲈᲈ(obj);
            }
            final ᛶᛵᲁᛵ r18 = (ᛶᛵᲁᛵ) obj;
            r33.ᲇᲈᛱᛵ(false);
            final float f = ((ᛵᲇᛳᲀ) r33.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᲈᲁᛶ)).ᲁᛵᲀᛵ(0.0f);
            final ᛷᛲᲁᛶ r21 = r1;
            final boolean z3 = z2;
            final ᛸᛴᲇᲈ r14 = r4;
            final long j4 = j3;
            final ᲁᛸᲁᛸ r19 = r9;
            ᛷᛵᛷᛳ.ᛶᛴᛵᲁ(ᲇᛴᛴᛳ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(new ᲀᛷᛳᲇ(j2)), ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-327727741, new ᛶᲀᲇᲁ() { // from class: yyds.ᲇᛶᛳᛷ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj2, Object obj3) {
                    ᛶᲁᲀᲁ r8 = (ᛶᲁᲀᲁ) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if (r8.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                        ᛶᲁᛵᛸ r10 = ᛱᲈᛳᛲ.ᛴᛱᛲᛵ(ᛳᛴᛱᛸ.ᲀᲈᛳᲁ(r24, r14, j4, f), r18, r19, z3, r21);
                        ᲁᛱᲈᛷ r0 = ᛵᲀᲇᲇ.ᲇᛲᛲᛳ(ᛶᲀᲇᛶ.ᛸᛳᛱᛷ, true);
                        int iHashCode = Long.hashCode(r8.ᛶᛷᛷᛶ);
                        ᲁᲁᛶ r5 = r8.ᲁᲈᛳᛸ();
                        ᛶᲁᛵᛸ r11 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r8, r10);
                        ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
                        ᛸᛴᲁᛱ r6 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
                        r8.ᛷᲇᛲᛷ();
                        if (r8.ᛸᛲᲁᲀ) {
                            r8.ᛷᲈᛸᲀ(r6);
                        } else {
                            r8.ᛳᛵᲀᛶ();
                        }
                        ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r0, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r8);
                        ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r5, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r8);
                        ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r8);
                        ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r8, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
                        ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r11, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r8);
                        r32.ᛴᛱᛲᛵ(r8, 0);
                        r8.ᲇᲈᛱᛵ(true);
                    } else {
                        r8.ᛶᛱᛸᛲ();
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            }, r33), r33, 56);
        } else {
            r33.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r12 = r33.ᛸᛳᛶᲁ();
        if (r12 != null) {
            r12.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᛲᛵᛵᲁ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    ᛳᛴᛱᛸ.ᛶᛴᛵᲁ(r23, r24, z, r26, j, j2, r31, r32, (ᛶᲁᲀᲁ) obj2, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1));
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static final Class ᛶᲈᛸ(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return ᛶᲈᛸ(((ParameterizedType) type).getRawType());
        }
        throw new ᛴᛷᲁᲁ("Cannot cast type " + type + " to java.lang.Class object.");
    }

    public static void ᛷᲀᛴᛱ(OutputStream outputStream, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 << 3)) & 255);
        }
        outputStream.write(bArr);
    }

    public static final int ᛸᛲᛵᲁ(ᛶᛷᛶᲁ r4, ᛳᛵᛳᛷ r5) {
        ᛶᛷᛶᲁ r0 = r4.ᛲᛲᛱᲀ();
        if (r0 == null) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Child of " + r4 + " cannot be null when calculating alignment line");
        }
        if (r4.ᛵᛵᛴ().ᛶᛴᛵᲁ().containsKey(r5)) {
            Integer num = (Integer) r4.ᛵᛵᛴ().ᛶᛴᛵᲁ().get(r5);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int i = r0.ᲇᛴᲈᲈ(r5);
            if (i != Integer.MIN_VALUE) {
                r0.ᲁᛱᲇᛳ = true;
                r4.ᛲᛴᲁᛷ = true;
                r4.ᛲᛸᛱᛷ();
                r0.ᲁᛱᲇᛳ = false;
                r4.ᛲᛴᲁᛷ = false;
                return i + ((int) (r5 instanceof ᛳᛵᛳᛷ ? r0.ᛶᛱᲇᛶ() & 4294967295L : r0.ᛶᛱᲇᛶ() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    public static final ᛷᛵᲇᲁ ᛸᛳᛱᛷ(View view) {
        while (view != null) {
            Object tag = view.getTag(1711867435);
            ᛷᛵᲇᲁ r1 = tag instanceof ᛷᛵᲇᲁ ? (ᛷᛵᲇᲁ) tag : null;
            if (r1 != null) {
                return r1;
            }
            Object obj = ᛴᛵᲈᛷ.ᲁᲈᲁᛶ(view);
            view = obj instanceof View ? (View) obj : null;
        }
        return null;
    }

    public static double ᛸᛳᛶᲁ(int i) {
        double d = ((double) i) / 255.0d;
        return (d <= 0.040449936d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d)) * 100.0d;
    }

    public static boolean ᛸᛴᲈᛳ(BitmapFactory.Options options) {
        if (Build.VERSION.SDK_INT == 34 && options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return ((Boolean) ᲇᛲᛲᛳ.get()).booleanValue();
        }
        return false;
    }

    public static final ᛶᲁᛵᛸ ᲀᲈᛳᲁ(ᛶᲁᛵᛸ r3, ᛸᛴᲇᲈ r4, long j, float f) {
        ᲇᛲᲁᛸ r1 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
        return ᲀᛷᛷᛱ.ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛱᛷ(r3.ᲇᛲᛲᛳ(f > 0.0f ? ᛶᛵᲈ.ᛵᛷᛶ(r1, f, r4, false, 518111) : r1).ᲇᛲᛲᛳ(r1), r4), j);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x019f  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c1 A[Catch: all -> 0x01d5, TRY_LEAVE, TryCatch #33 {all -> 0x01d5, blocks: (B:116:0x01b5, B:118:0x01c1, B:121:0x01cb), top: B:267:0x01b5, outer: #36 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x01cb A[Catch: all -> 0x01d5, TRY_ENTER, TRY_LEAVE, TryCatch #33 {all -> 0x01d5, blocks: (B:116:0x01b5, B:118:0x01c1, B:121:0x01cb), top: B:267:0x01b5, outer: #36 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:150:0x0218 A[Catch: all -> 0x0241, TryCatch #24 {all -> 0x0241, blocks: (B:148:0x0212, B:150:0x0218, B:151:0x021c, B:153:0x0222), top: B:259:0x0212 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0222 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #24 {all -> 0x0241, blocks: (B:148:0x0212, B:150:0x0218, B:151:0x021c, B:153:0x0222), top: B:259:0x0212 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x029f  */
    /* JADX WARN: Code duplicated, block: B:220:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:227:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:251:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0212 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x0227 A[EDGE_INSN: B:281:0x0227->B:155:0x0227 BREAK  A[LOOP:0: B:151:0x021c->B:282:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:52:0x0109 A[Catch: IllegalStateException -> 0x0124, IOException -> 0x0129, all -> 0x0139, TRY_LEAVE, TryCatch #34 {IOException -> 0x0129, IllegalStateException -> 0x0124, blocks: (B:50:0x00ff, B:52:0x0109, B:57:0x011c, B:58:0x0121), top: B:279:0x00ff, outer: #19 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x011c A[Catch: IllegalStateException -> 0x0124, IOException -> 0x0129, all -> 0x0139, TRY_ENTER, TryCatch #34 {IOException -> 0x0129, IllegalStateException -> 0x0124, blocks: (B:50:0x00ff, B:52:0x0109, B:57:0x011c, B:58:0x0121), top: B:279:0x00ff, outer: #19 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0162 A[Catch: all -> 0x0179, TRY_LEAVE, TryCatch #18 {all -> 0x0179, blocks: (B:83:0x0156, B:85:0x0162, B:88:0x0171, B:89:0x0176), top: B:251:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0171 A[Catch: all -> 0x0179, TRY_ENTER, TryCatch #18 {all -> 0x0179, blocks: (B:83:0x0156, B:85:0x0162, B:88:0x0171, B:89:0x0176), top: B:251:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0186 A[Catch: IllegalStateException -> 0x018a, IOException -> 0x0191, FileNotFoundException -> 0x0196, TRY_LEAVE, TryCatch #33 {FileNotFoundException -> 0x0196, IOException -> 0x0191, IllegalStateException -> 0x018a, blocks: (B:81:0x014e, B:86:0x016c, B:99:0x0186, B:97:0x0183, B:96:0x0180), top: B:280:0x014e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v27, types: [int] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v15 */
    public static void ᲁᛱᲀᲈ(Context context, Executor executor, ᛳᛶᛲᛱ r20, boolean z) {
        boolean z2;
        ?? r7;
        ᛲᛵᛳᲈ[] r9;
        ᛲᛵᛳᲈ[] r0;
        ᛳᛶᛲᛱ r3;
        ᛲᛵᛳᲈ[] r1;
        byte[] bArr;
        ?? r8;
        byte[] bArr2;
        ?? r10;
        boolean z3;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr3;
        int i;
        ?? r11;
        boolean z4;
        ?? byteArrayOutputStream;
        ?? r12;
        ᛴᲈᛷᲈ r2;
        ?? r13;
        String str;
        FileInputStream fileInputStream;
        ?? r14;
        ?? r15;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = j == packageInfo.lastUpdateTime;
                            if (z5) {
                                r20.ᛸᛲᛵᲁ(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    ᲇᛵᲈ.ᲇᛲᛲᛳ(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            byte[] bArr4 = ᛶᛵᲈ.ᲇᛲᛲᛳ;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            ᛴᲈᛷᲈ r4 = new ᛴᲈᛷᲈ(assets, executor, r20, name, file2);
            byte[] bArr5 = r4.ᲇᛲᛲᛳ;
            if (bArr5 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            r4.ᛴᛱᛲᛵ = true;
                            r7 = r4.ᛶᛴᛵᲁ(assets, "dexopt/baseline.prof");
                            if (r7 != 0) {
                                if (Arrays.equals(bArr4, ᛳᲈᲁᛲ(r7, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                r9 = ᛶᛵᲈ.ᛲᲀᛳᛶ(r7, ᛳᲈᲁᛲ(r7, 4), r4.ᲇᛸᛵᛶ);
                                r7.close();
                                r4.ᛲᛲᛸᲈ = r9;
                            }
                            r0 = r4.ᛲᛲᛸᲈ;
                            if (r0 != null) {
                                str = "dexopt/baseline.profm";
                                fileInputStream = r4.ᛶᛴᛵᲁ(assets, "dexopt/baseline.profm");
                                r13 = str;
                                if (fileInputStream == null) {
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                        r13 = str;
                                    }
                                    r2 = null;
                                    r7 = r13;
                                } else {
                                    if (Arrays.equals(ᛶᛵᲈ.ᛸᛲᛵᲁ, ᛳᲈᲁᛲ(fileInputStream, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    byte[] bArr6 = ᛳᲈᲁᛲ(fileInputStream, 4);
                                    r4.ᛲᛲᛸᲈ = ᛶᛵᲈ.ᛶᛱᛳᛸ(fileInputStream, bArr6, bArr5, r0);
                                    fileInputStream.close();
                                    r2 = r4;
                                    r7 = bArr6;
                                }
                                if (r2 != null) {
                                    r4 = r2;
                                }
                            }
                            r3 = r4.ᲈᛵᲇᛶ;
                            r1 = r4.ᛲᛲᛸᲈ;
                            bArr = r4.ᲇᛲᛲᛳ;
                            r8 = r7;
                            r8 = r7;
                            if (r1 != null) {
                                byteArrayOutputStream = r4.ᛴᛱᛲᛵ;
                                if (byteArrayOutputStream != 0) {
                                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr4);
                                byteArrayOutputStream.write(bArr);
                                if (ᛶᛵᲈ.ᛶᲈᛸ(byteArrayOutputStream, bArr, r1)) {
                                    r4.ᲁᲈᲁᛶ = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    r12 = byteArrayOutputStream;
                                    r4.ᛲᛲᛸᲈ = null;
                                    r8 = r12;
                                } else {
                                    r3.ᛸᛲᛵᲁ(5, null);
                                    r4.ᛲᛲᛸᲈ = null;
                                    byteArrayOutputStream.close();
                                    r8 = byteArrayOutputStream;
                                }
                            }
                            bArr2 = r4.ᲁᲈᲁᛶ;
                            if (bArr2 != null) {
                                if (r4.ᛴᛱᛲᛵ) {
                                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                fileOutputStream = new FileOutputStream(r4.ᛸᛲᛵᲁ);
                                channel = fileOutputStream.getChannel();
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    if (fileLockTryLock.isValid()) {
                                        bArr3 = new byte[512];
                                        while (true) {
                                            i = byteArrayInputStream.read(bArr3);
                                            if (i > 0) {
                                                break;
                                                break;
                                            }
                                            fileOutputStream.write(bArr3, 0, i);
                                        }
                                        r11 = 1;
                                        r4.ᲈᛵᲇᛶ(1, null);
                                        fileLockTryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        r4.ᲁᲈᲁᛶ = null;
                                        r4.ᛲᛲᛸᲈ = null;
                                        z3 = true;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z3 = false;
                            r11 = 1;
                            if (z3) {
                                ᲈᛴᛱᲇ(packageInfo, filesDir);
                            }
                            z4 = z3;
                            r14 = r11;
                        } else {
                            r4.ᲈᛵᲇᛶ(4, null);
                        }
                    } catch (IOException unused2) {
                        z2 = true;
                        r4.ᲈᛵᲇᛶ(4, null);
                    }
                } else if (file2.canWrite()) {
                    r4.ᛴᛱᛲᛵ = true;
                    try {
                        r7 = r4.ᛶᛴᛵᲁ(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e) {
                        r20.ᛸᛲᛵᲁ(6, e);
                        r7 = 0;
                    } catch (IOException e2) {
                        r20.ᛸᛲᛵᲁ(7, e2);
                        r7 = 0;
                    }
                    try {
                        if (r7 != 0) {
                            try {
                                if (Arrays.equals(bArr4, ᛳᲈᲁᛲ(r7, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                r9 = ᛶᛵᲈ.ᛲᲀᛳᛶ(r7, ᛳᲈᲁᛲ(r7, 4), r4.ᲇᛸᛵᛶ);
                                try {
                                    r7.close();
                                } catch (IOException e3) {
                                    r20.ᛸᛲᛵᲁ(7, e3);
                                }
                                r4.ᛲᛲᛸᲈ = r9;
                            } catch (IOException e4) {
                                r20.ᛸᛲᛵᲁ(7, e4);
                                try {
                                    r7.close();
                                } catch (IOException e5) {
                                    r20.ᛸᛲᛵᲁ(7, e5);
                                }
                                r9 = null;
                            } catch (IllegalStateException e6) {
                                r20.ᛸᛲᛵᲁ(8, e6);
                                r7.close();
                                r9 = null;
                            }
                        }
                        r0 = r4.ᛲᛲᛸᲈ;
                        if (r0 != null && (r7 = Build.VERSION.SDK_INT) >= 31) {
                            try {
                                str = "dexopt/baseline.profm";
                                fileInputStream = r4.ᛶᛴᛵᲁ(assets, "dexopt/baseline.profm");
                                r13 = str;
                                if (fileInputStream == null) {
                                    try {
                                        if (Arrays.equals(ᛶᛵᲈ.ᛸᛲᛵᲁ, ᛳᲈᲁᛲ(fileInputStream, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        byte[] bArr7 = ᛳᲈᲁᛲ(fileInputStream, 4);
                                        r4.ᛲᛲᛸᲈ = ᛶᛵᲈ.ᛶᛱᛳᛸ(fileInputStream, bArr7, bArr5, r0);
                                        fileInputStream.close();
                                        r2 = r4;
                                        r7 = bArr7;
                                    } catch (Throwable th5) {
                                        try {
                                            fileInputStream.close();
                                            throw th5;
                                        } catch (Throwable th6) {
                                            th5.addSuppressed(th6);
                                            throw th5;
                                        }
                                    }
                                } else {
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                        r13 = str;
                                    }
                                    r2 = null;
                                    r7 = r13;
                                }
                            } catch (FileNotFoundException e7) {
                                r20.ᛸᛲᛵᲁ(9, e7);
                                r13 = r7;
                            } catch (IOException e8) {
                                r20.ᛸᛲᛵᲁ(7, e8);
                                r13 = r7;
                            } catch (IllegalStateException e9) {
                                r4.ᛲᛲᛸᲈ = null;
                                r20.ᛸᛲᛵᲁ(8, e9);
                                r13 = r7;
                            }
                            if (r2 != null) {
                                r4 = r2;
                            }
                        }
                        r3 = r4.ᲈᛵᲇᛶ;
                        r1 = r4.ᛲᛲᛸᲈ;
                        bArr = r4.ᲇᛲᛲᛳ;
                        r8 = r7;
                        r8 = r7;
                        if (r1 != null && bArr != null) {
                            byteArrayOutputStream = r4.ᛴᛱᛲᛵ;
                            if (byteArrayOutputStream != 0) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr4);
                                    byteArrayOutputStream.write(bArr);
                                    if (ᛶᛵᲈ.ᛶᲈᛸ(byteArrayOutputStream, bArr, r1)) {
                                        r3.ᛸᛲᛵᲁ(5, null);
                                        r4.ᛲᛲᛸᲈ = null;
                                        byteArrayOutputStream.close();
                                        r8 = byteArrayOutputStream;
                                    } else {
                                        r4.ᲁᲈᲁᛶ = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        r12 = byteArrayOutputStream;
                                        r4.ᛲᛲᛸᲈ = null;
                                        r8 = r12;
                                    }
                                } catch (Throwable th7) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } catch (IOException e10) {
                                r3.ᛸᛲᛵᲁ(7, e10);
                                r12 = byteArrayOutputStream;
                            } catch (IllegalStateException e11) {
                                r3.ᛸᛲᛵᲁ(8, e11);
                                r12 = byteArrayOutputStream;
                            }
                        }
                        bArr2 = r4.ᲁᲈᲁᛶ;
                        if (bArr2 != null) {
                            z3 = false;
                            r11 = 1;
                        } else {
                            try {
                                if (r4.ᛴᛱᛲᛵ) {
                                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                try {
                                    try {
                                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                        try {
                                            try {
                                                fileOutputStream = new FileOutputStream(r4.ᛸᛲᛵᲁ);
                                                try {
                                                    try {
                                                        channel = fileOutputStream.getChannel();
                                                        try {
                                                            fileLockTryLock = channel.tryLock();
                                                            try {
                                                                try {
                                                                    if (fileLockTryLock != null) {
                                                                        try {
                                                                            if (fileLockTryLock.isValid()) {
                                                                                bArr3 = new byte[512];
                                                                                while (true) {
                                                                                    i = byteArrayInputStream.read(bArr3);
                                                                                    if (i > 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr3, 0, i);
                                                                                    }
                                                                                }
                                                                                r11 = 1;
                                                                                r4.ᲈᛵᲇᛶ(1, null);
                                                                                fileLockTryLock.close();
                                                                                channel.close();
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                r4.ᲁᲈᲁᛶ = null;
                                                                                r4.ᛲᛲᛸᲈ = null;
                                                                                z3 = true;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            Throwable th10 = th;
                                                                            if (fileLockTryLock == null) {
                                                                                throw th10;
                                                                            }
                                                                            try {
                                                                                fileLockTryLock.close();
                                                                                throw th10;
                                                                            } catch (Throwable th11) {
                                                                                th10.addSuppressed(th11);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                }
                                                            } catch (Throwable th13) {
                                                                th = th13;
                                                                Throwable th14 = th;
                                                                if (channel == null) {
                                                                    throw th14;
                                                                }
                                                                try {
                                                                    channel.close();
                                                                    throw th14;
                                                                } catch (Throwable th15) {
                                                                    th14.addSuppressed(th15);
                                                                    throw th14;
                                                                }
                                                            }
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                        }
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        th2 = th;
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th2;
                                                        } catch (Throwable th18) {
                                                            th2.addSuppressed(th18);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th19) {
                                                    th = th19;
                                                    th2 = th;
                                                    fileOutputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Throwable th20) {
                                                th = th20;
                                                th = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th;
                                                } catch (Throwable th21) {
                                                    th.addSuppressed(th21);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th22) {
                                            th = th22;
                                            th = th;
                                            byteArrayInputStream.close();
                                            throw th;
                                        }
                                    } catch (FileNotFoundException e12) {
                                        e = e12;
                                        r4.ᲈᛵᲇᛶ(6, e);
                                        r10 = r8;
                                        r4.ᲁᲈᲁᛶ = null;
                                        r4.ᛲᛲᛸᲈ = null;
                                        z3 = false;
                                        r11 = r10;
                                    } catch (IOException e13) {
                                        e = e13;
                                        r4.ᲈᛵᲇᛶ(7, e);
                                        r10 = r8;
                                        r4.ᲁᲈᲁᛶ = null;
                                        r4.ᛲᛲᛸᲈ = null;
                                        z3 = false;
                                        r11 = r10;
                                    }
                                } catch (FileNotFoundException e14) {
                                    e = e14;
                                    r8 = 1;
                                    r4.ᲈᛵᲇᛶ(6, e);
                                    r10 = r8;
                                    r4.ᲁᲈᲁᛶ = null;
                                    r4.ᛲᛲᛸᲈ = null;
                                    z3 = false;
                                    r11 = r10;
                                } catch (IOException e15) {
                                    e = e15;
                                    r8 = 1;
                                    r4.ᲈᛵᲇᛶ(7, e);
                                    r10 = r8;
                                    r4.ᲁᲈᲁᛶ = null;
                                    r4.ᛲᛲᛸᲈ = null;
                                    z3 = false;
                                    r11 = r10;
                                }
                            } catch (Throwable th23) {
                                r4.ᲁᲈᲁᛶ = null;
                                r4.ᛲᛲᛸᲈ = null;
                                throw th23;
                            }
                        }
                        if (z3) {
                            ᲈᛴᛱᲇ(packageInfo, filesDir);
                        }
                        z4 = z3;
                        r14 = r11;
                    } catch (Throwable th24) {
                        try {
                            r7.close();
                            throw th24;
                        } catch (IOException e16) {
                            r20.ᛸᛲᛵᲁ(7, e16);
                            throw th24;
                        }
                    }
                } else {
                    r4.ᲈᛵᲇᛶ(4, null);
                }
                if (z4 || !z) {
                    r15 = 0;
                } else {
                    r15 = r14;
                }
                ᲇᛵᲈ.ᲇᛲᛲᛳ(context, r15);
            }
            r4.ᲈᛵᲇᛶ(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z2 = true;
            z4 = false;
            r14 = z2;
            if (z4) {
                r15 = 0;
            } else {
                r15 = 0;
            }
            ᲇᛵᲈ.ᲇᛲᛲᛳ(context, r15);
        } catch (PackageManager.NameNotFoundException e17) {
            r20.ᛸᛲᛵᲁ(7, e17);
            ᲇᛵᲈ.ᲇᛲᛲᛳ(context, false);
        }
    }

    public static final boolean ᲁᛱᲇᛳ(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && ᛷᲇᛱᛳ.ᛷᲈᛸᲀ(str.charAt(i + 1)) != -1 && ᛷᲇᛱᛳ.ᛷᲈᛸᲀ(str.charAt(i3)) != -1;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x048a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0497  */
    /* JADX WARN: Code duplicated, block: B:167:0x04af A[EDGE_INSN: B:191:0x04af->B:167:0x04af BREAK  A[LOOP:6: B:160:0x048e->B:194:?]] */
    /* JADX WARN: Code duplicated, block: B:191:0x04af A[EDGE_INSN: B:191:0x04af->B:167:0x04af BREAK  A[LOOP:6: B:160:0x048e->B:194:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0296  */
    public static ᛱᛵᛶᛱ ᲁᛵᛵᛶ(ᛶᲁᛵᛱ r10, ᛸᲈᛸᛷ r11, List list) {
        List list2;
        int i;
        String str;
        ListIterator listIterator;
        ᲇᛵᲈᛸ r12;
        ᛱᲈᲇᛳ r13;
        Object next;
        String str2;
        String string;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604886558838784L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604908033675264L);
        ᛵᲀᛵᲈ r0 = r11.ᲁᲈᛳᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604946688380928L);
        if (!r11.ᛵᲇᛴᲇ) {
            return new ᛱᛵᛶᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604985343086592L) + r11.ᛸᛳᛱᛷ);
        }
        if (r0.ᲇᛸᛵᛶ().ᲁᲈᲁᛶ(1048577L)) {
            return new ᛱᛵᛶᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605032587726848L));
        }
        String str3 = r0.ᛴᛱᛲᛵ();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605101307203584L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605122782040064L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605144256876544L);
        try {
            JSONObject jSONObject = new JSONObject(str3);
            Object objOpt = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605247336091648L));
            String string2 = objOpt != null ? objOpt.toString() : null;
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(string2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605268810928128L)) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(string2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605285990797312L))) {
                Object objOpt2 = jSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605294580731904L));
                String str4 = objOpt2 instanceof String ? (String) objOpt2 : null;
                String string3 = str4 != null ? ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str4).toString() : null;
                if (string3 == null) {
                    string3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605311760601088L);
                }
                String str5 = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(100, string3);
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
                    str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605316055568384L);
                }
                return new ᛱᛵᛶᛱ(str5);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605363300208640L));
            if (jSONObjectOptJSONObject == null) {
                return new ᛱᛵᛶᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605384775045120L));
            }
            if (r10 != ᛶᲁᛵᛱ.ᲀᛵᛵᲁ) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605925940924416L));
                if (jSONArrayOptJSONArray == null) {
                    return new ᛱᛵᛶᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605973185564672L));
                }
                ᛸᛴᛵᲈ r14 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 != null && (str2 = ᛵᲇᛴᲇ(jSONObjectOptJSONObject2.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-606020430204928L)))) != null) {
                        if (jSONObjectOptJSONObject2.isNull(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-606037610074112L))) {
                            string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-606063379877888L);
                        } else {
                            String strOptString = jSONObjectOptJSONObject2.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-606067674845184L));
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-606093444648960L);
                            string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(strOptString).toString();
                        }
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
                            string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-606157869158400L) + (r14.ᛶᛴᛵᲁ() + 1);
                        }
                        r14.add(new ᲀᛳᲇᛴ(str2, r14.ᛶᛴᛵᲁ() + 1, string));
                    }
                }
                ᛸᛴᛵᲈ r15 = ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r14);
                if (r15.isEmpty()) {
                    return new ᛱᛵᛶᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-606183638962176L));
                }
                return new ᛱᛵᛶᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-606230883602432L) + r15.ᛲᛲᛸᲈ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-606265243340800L), r15);
            }
            List list3 = ᛵᛸᛵᛴ(jSONObjectOptJSONObject, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605423429750784L));
            List list4 = ᛵᛸᛵᛴ(jSONObjectOptJSONObject, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605453494521856L));
            if (list3.size() == list4.size()) {
                list2 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(list3));
            } else if (list3.size() != list.size()) {
                list2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
            } else {
                if (list.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = list.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                            ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                            throw null;
                        }
                    }
                }
                if (i == list4.size()) {
                    ᲁᛴᛲᲇ r3 = ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(list);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = r3.iterator();
                    while (true) {
                        ᲈᲈᛵᛱ r5 = (ᲈᲈᛵᛱ) it2;
                        if (!r5.ᲁᲈᲁᛶ) {
                            break;
                        }
                        Object next2 = r5.next();
                        if (((Boolean) list.get(((Number) next2).intValue())).booleanValue()) {
                            arrayList.add(next2);
                        }
                    }
                    list2 = arrayList;
                } else {
                    list2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                }
            }
            Iterator it3 = list2.iterator();
            Iterator it4 = list4.iterator();
            ArrayList arrayList2 = new ArrayList(Math.min(ᛶᛸᲁᲈ.ᛶᛵ(list2, 10), ᛶᛸᲁᲈ.ᛶᛵ(list4, 10)));
            while (it3.hasNext() && it4.hasNext()) {
                arrayList2.add(new ᲇᲀᛶᛲ(it3.next(), it4.next()));
            }
            Map map = ᛲᲈᛴᛵ.ᲈᛴᛱᲇ(arrayList2);
            ᛸᛴᛵᲈ r4 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
            int i3 = 0;
            for (Object obj : list3) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                    throw null;
                }
                String str6 = (String) obj;
                String str7 = (String) map.get(Integer.valueOf(i3));
                if (str6 != null || str7 != null) {
                    r4.add(new ᛲᛶᛵᲁ(str6, str7));
                }
                i3 = i4;
            }
            if (list2.isEmpty()) {
                Iterator it5 = ᲈᛴᛱᛵ.ᛷᲇᛲᛷ(list4).iterator();
                while (it5.hasNext()) {
                    r4.add(new ᛲᛶᛵᲁ(null, (String) it5.next()));
                }
            }
            ᛸᛴᛵᲈ r16 = ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r4);
            ᛸᛴᛵᲈ r17 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
            String str8 = ᛵᲇᛴᲇ(jSONObjectOptJSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605474969358336L)));
            if (str8 != null) {
                Iterator it6 = ᲀᛸᲀᛶ.ᲀᛵᛵᲁ.iterator();
                do {
                    if (!it6.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it6.next();
                } while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲀᛸᲀᛶ) next).ᛲᛲᛸᲈ, jSONObjectOptJSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605492149227520L))));
                ᲀᛸᲀᛶ r6 = (ᲀᛸᲀᛶ) next;
                int iOptInt = jSONObjectOptJSONObject.optInt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605526508965888L));
                int iOptInt2 = jSONObjectOptJSONObject.optInt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605552278769664L));
                StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605582343540736L));
                if (r6 != null) {
                    sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605595228442624L) + r6.ᛴᛱᛲᛵ + (char) 26723);
                }
                if (iOptInt > 0 && iOptInt2 > 0) {
                    sb.append("\n" + iOptInt + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605612408311808L) + iOptInt2);
                }
                String string4 = sb.toString();
                if (r6 == null) {
                    r6 = ᲀᛸᲀᛶ.ᲁᲈᲁᛶ;
                }
                r17.add(new ᲀᛳᲇᛴ(str8, r6.ordinal() + 1, string4));
            }
            if (!r16.isEmpty()) {
                r17.add(new ᲇᲁᲁᲈ(r16));
            }
            String str9 = ᛵᲇᛴᲇ(jSONObjectOptJSONObject.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605629588180992L)));
            if (str9 != null) {
                r17.add(new ᛳᲁᛱᛸ(str9));
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605655357984768L));
            String str10 = ᛵᲇᛴᲇ(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.opt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605681127788544L)) : null);
            if (str10 != null) {
                r17.add(new ᲀᛱᛱᛱ(str10));
            }
            ᛸᛴᛵᲈ r18 = ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r17);
            if (r18.isEmpty()) {
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605698307657728L);
            } else if (!r16.isEmpty()) {
                ListIterator listIterator2 = r16.listIterator(0);
                while (true) {
                    ᲇᛵᲈᛸ r19 = (ᲇᛵᲈᛸ) listIterator2;
                    if (!r19.hasNext()) {
                        break;
                    }
                    if (((ᛲᛶᛵᲁ) r19.next()).ᛶᛴᛵᲁ == null) {
                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605754142232576L);
                    }
                }
                if (r18.isEmpty()) {
                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605831451643904L);
                } else {
                    listIterator = r18.listIterator(0);
                    while (true) {
                        r12 = (ᲇᛵᲈᛸ) listIterator;
                        if (!r12.hasNext()) {
                            break;
                        }
                        r13 = (ᛱᲈᲇᛳ) r12.next();
                        if (!(r13 instanceof ᲀᛳᲇᛴ) || (r13 instanceof ᲇᲁᲁᲈ)) {
                            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605904466087936L);
                        }
                    }
                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605831451643904L);
                }
            } else if (r18.isEmpty()) {
                listIterator = r18.listIterator(0);
                while (true) {
                    r12 = (ᲇᛵᲈᛸ) listIterator;
                    if (!r12.hasNext()) {
                        r13 = (ᛱᲈᲇᛳ) r12.next();
                        if (!(r13 instanceof ᲀᛳᲇᛴ)) {
                        }
                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605904466087936L);
                    } else {
                        break;
                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605831451643904L);
                    }
                }
            } else {
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605831451643904L);
            }
            return new ᛱᛵᛶᛱ(str, r18);
        } catch (JSONException unused) {
            return new ᛱᛵᛶᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-605182911582208L));
        }
    }

    public static final ᛶᲁᛵᛸ ᲁᛵᲀᛵ(ᛶᲁᲀᲁ r3, ᛶᲁᛵᛸ r4) {
        if (r4.ᲈᛵᲇᛶ(ᲀᛷᛱᲁ.ᲁᛱᲇᛳ)) {
            return r4;
        }
        r3.ᛸᛲᲁᲀ(1219399079, 0, null, null);
        ᛶᲁᛵᛸ r5 = (ᛶᲁᛵᛸ) r4.ᛶᛴᛵᲁ(ᲇᛲᲁᛸ.ᛶᛴᛵᲁ, new ᛳᛱᲈᛳ(r3, (byte) 3));
        r3.ᲇᲈᛱᛵ(false);
        return r5;
    }

    public static ᛲᛵᛳᛲ ᲁᲈᲁᛶ(ᛲᛵᛳᛲ r2, ᲀᲈᲈᲁ r3, ᛵᛶᲀᛶ r4, ᛵᲇᛳᲀ r5, ᲈᲁᛶ r6) {
        if (r2 != null && r3 == r2.ᛶᛴᛵᲁ && ᛷᛴᛱᲀ.ᛳᲈᲁᛲ(r4, r3).equals(r2.ᲈᛵᲇᛶ) && r5.ᲈᛵᲇᛶ() == r2.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ && r6 == r2.ᛸᛲᛵᲁ) {
            return r2;
        }
        ᛲᛵᛳᛲ r7 = ᛲᛵᛳᛲ.ᲁᲈᲁᛶ;
        if (r7 != null && r3 == r7.ᛶᛴᛵᲁ && ᛷᛴᛱᲀ.ᛳᲈᲁᛲ(r4, r3).equals(r7.ᲈᛵᲇᛶ) && r5.ᲈᛵᲇᛶ() == r7.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ && r6 == r7.ᛸᛲᛵᲁ) {
            return r7;
        }
        ᛲᛵᛳᛲ r8 = new ᛲᛵᛳᛲ(r3, ᛷᛴᛱᲀ.ᛳᲈᲁᛲ(r4, r3), new ᛷᛲᛴᲇ(r5.ᲈᛵᲇᛶ(), r5.ᲀᛵᛵᲁ()), r6);
        ᛲᛵᛳᛲ.ᲁᲈᲁᛶ = r8;
        return r8;
    }

    public static void ᲇᛵᲀᛷ(ᛸᛴᲇ r9, float f) {
        float f2;
        float f3;
        ᛲᛶᲁᛶ r0 = (ᛲᛶᲁᛶ) r9.ᛲᛲᛸᲈ;
        ᛵᛷᛸᛳ r1 = (ᛵᛷᛸᛳ) r9.ᲁᲈᲁᛶ;
        boolean useCompatPadding = r1.getUseCompatPadding();
        boolean preventCornerOverlap = r1.getPreventCornerOverlap();
        if (f != r0.ᲇᛸᛵᛶ || r0.ᛴᛱᛲᛵ != useCompatPadding || r0.ᛲᛲᛸᲈ != preventCornerOverlap) {
            r0.ᲇᛸᛵᛶ = f;
            r0.ᛴᛱᛲᛵ = useCompatPadding;
            r0.ᛲᛲᛸᲈ = preventCornerOverlap;
            r0.ᲈᛵᲇᛶ(null);
            r0.invalidateSelf();
        }
        if (!r1.getUseCompatPadding()) {
            r9.ᛳᲁᲇ(0, 0, 0, 0);
            return;
        }
        ᛲᛶᲁᛶ r10 = (ᛲᛶᲁᛶ) r9.ᛲᛲᛸᲈ;
        float f4 = r10.ᲇᛸᛵᛶ;
        float f5 = r10.ᛶᛴᛵᲁ;
        boolean preventCornerOverlap2 = r1.getPreventCornerOverlap();
        int i = ᛶᛴᛴᛱ.ᛶᛴᛵᲁ;
        if (preventCornerOverlap2) {
            f2 = (float) ((((double) f5) * 0.2928932188134524d) + ((double) f4));
        } else {
            f2 = f4;
        }
        int iCeil = (int) Math.ceil(f2);
        if (r1.getPreventCornerOverlap()) {
            f3 = (float) ((0.2928932188134524d * ((double) f5)) + ((double) (f4 * 1.5f)));
        } else {
            f3 = f4 * 1.5f;
        }
        int iCeil2 = (int) Math.ceil(f3);
        r9.ᛳᲁᲇ(iCeil, iCeil2, iCeil, iCeil2);
    }

    public static String ᲇᛸᛵᛶ(String str, int i, int i2, String str2, int i3) throws EOFException {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || ᛷᛶᲈᛳ.ᛳᲁᲇ(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !ᲁᛱᲇᛳ(str, iCharCount, length)))) || (iCodePointAt == 43 && z3)))) {
                ᲀᛷᛴᛴ r9 = new ᲀᛷᛴᛴ();
                r9.ᛵᛱᛲᛴ(str, i4, iCharCount);
                ᲀᛷᛴᛴ r2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == i5 && str2 == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                            r9.ᛷᲀᛴᛱ("+");
                        } else if (iCodePointAt2 == 43 && z3) {
                            r9.ᛷᲀᛴᛱ(z ? "+" : "%2B");
                        } else if (iCodePointAt2 < i5 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && !z4) || ᛷᛶᲈᛳ.ᛳᲁᲇ(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z || (z2 && !ᲁᛱᲇᛳ(str, iCharCount, length)))))) {
                            if (r2 == null) {
                                r2 = new ᲀᛷᛴᛴ();
                            }
                            r2.ᛶᛲᲈᲈ(iCodePointAt2);
                            while (!r2.ᲈᛵᲇᛶ()) {
                                byte b = r2.ᲇᛸᛵᛶ();
                                r9.ᲀᲈᛳᲁ(37);
                                char[] cArr = ᲇᛸᛵᛶ;
                                r9.ᲀᲈᛳᲁ(cArr[((b & 255) >> 4) & 15]);
                                r9.ᲀᲈᛳᲁ(cArr[b & 15]);
                            }
                        } else {
                            r9.ᛶᛲᲈᲈ(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 32;
                }
                return r9.ᛸᛳᛶᲁ();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    public static long ᲇᲀᛴᛸ(InputStream inputStream, int i) throws IOException {
        byte[] bArr = ᛳᲈᲁᛲ(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArr[i2] & 255)) << (i2 << 3);
        }
        return j;
    }

    public static double ᲇᲈᛱᛵ(double d) {
        return d > 0.008856451679035631d ? Math.pow(d, 0.3333333333333333d) : ((d * 903.2962962962963d) + 16.0d) / 116.0d;
    }

    public static String ᲇᲈᛷᲈ(int i, int i2, int i3, String str) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                ᲀᛷᛴᛴ r0 = new ᲀᛷᛴᛴ();
                r0.ᛵᛱᛲᛴ(str, i, iCharCount);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int i5 = ᛷᲇᛱᛳ.ᛷᲈᛸᲀ(str.charAt(iCharCount + 1));
                        int i6 = ᛷᲇᛱᛳ.ᛷᲈᛸᲀ(str.charAt(i4));
                        if (i5 == -1 || i6 == -1) {
                            r0.ᛶᛲᲈᲈ(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            r0.ᲀᲈᛳᲁ((i5 << 4) + i6);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        r0.ᲀᲈᛳᲁ(32);
                        iCharCount++;
                    } else {
                        r0.ᛶᛲᲈᲈ(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return r0.ᛸᛳᛶᲁ();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static void ᲈᛴᛱᲇ(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static final ᛶᲁᛵᛸ ᲈᛶᛱᛳ(ᛶᲁᲀᲁ r1, ᛶᲁᛵᛸ r2) {
        r1.ᛷᲀᛸᛶ(439770924);
        ᛶᲁᛵᛸ r3 = ᲁᛵᲀᛵ(r1, r2);
        r1.ᲇᲈᛱᛵ(false);
        return r3;
    }

    public boolean ᛲᛴᲁᛷ(Class cls) {
        return false;
    }

    public Constructor ᛷᲈᛸᲀ(Class cls) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    public Method ᲀᛵᛵᲁ(Class cls, Field field) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    public String[] ᲁᲈᛳᛸ(Class cls) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    public abstract boolean ᲇᛲᛲᛳ(Object obj, Object obj2);

    public abstract boolean ᲈᛵᲇᛶ(Object obj, Object obj2);
}
