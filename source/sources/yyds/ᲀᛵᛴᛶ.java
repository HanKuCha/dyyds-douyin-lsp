package yyds;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import com.android.NativeUtil;
import java.io.Closeable;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᲀᛵᛴᛶ {
    public static volatile Handler ᲇᛲᛲᛳ;
    public static final char[] ᛶᛴᛵᲁ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final char[] ᲈᛵᲇᛶ = new char[64];
    public static final char[] ᛸᛲᛵᲁ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final ᲁᛶᛳᲈ ᲇᛸᛵᛶ = new ᲁᛶᛳᲈ(20);
    public static final ᛸᛲᲈᛴ ᛴᛱᛲᛵ = new ᛸᛲᲈᛴ("NO_VALUE", 1);

    public static final ᛱᲈᲇᲁ ᛱᛸᛷᛸ(ᲀᛸᛱᲇ r4) {
        return new ᛱᲈᲇᲁ(Math.round(r4.ᛶᛴᛵᲁ), Math.round(r4.ᲈᛵᲇᛶ), Math.round(r4.ᲇᛲᛲᛳ), Math.round(r4.ᛸᛲᛵᲁ));
    }

    public static boolean ᛲᛲᛸᲈ(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int ᛲᛴᲁᛷ(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        }
        StringBuilder sb = new StringBuilder("Cannot obtain size for recycled Bitmap: ");
        sb.append(bitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        sb.append("[");
        sb.append(width);
        sb.append("x");
        sb.append(height);
        sb.append("] ");
        sb.append(config);
        throw new IllegalStateException(sb.toString());
    }

    public static void ᛲᲀᛳᛶ(String str, String str2, Bitmap bitmap, int i, int i2) {
        String str3;
        int i3 = i * i2;
        int i4 = ᛵᛷᛶ(bitmap.getConfig()) * i3;
        int i5 = ᛵᛷᛶ(bitmap.getConfig()) * bitmap.getWidth() * bitmap.getHeight();
        int i6 = i5 - i4;
        int i7 = ᛲᛴᲁᛷ(bitmap) - i5;
        int iIdentityHashCode = System.identityHashCode(bitmap);
        int height = bitmap.getHeight() * bitmap.getWidth();
        if (height > i3) {
            str3 = "upscaled";
        } else {
            str3 = height < i3 ? "downscaled" : "no scaling";
        }
        Log.d("GlideMemoryTracking", str + " [Device: " + Build.DEVICE + "]: Decoded bitmap [ID: " + iIdentityHashCode + "] " + str3 + (str2 == null ? "" : ᲁᛸᛵᛴ.ᛴᛱᛲᛵ(" (Strategy: ", str2, ")")) + " from [" + i + "x" + i2 + "] (" + i4 + " bytes) to [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] (" + i5 + " bytes). True cost: " + i6 + " bytes" + (i7 > 0 ? ᲁᛴᛸᛱ.ᲁᛱᲇᛳ(" [Pooled: +", i7, " bytes buffer overhead]") : ""));
    }

    public static void ᛳᲈᲁᛲ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
        if (str.length() != 0) {
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 2000;
                if (i2 > length) {
                    i2 = length;
                }
                String strSubstring = str.substring(i, i2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i = i2;
            }
        }
    }

    public static void ᛴᛱᛲᛵ() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You must call this method on the main thread");
    }

    public static int ᛵᛷᛶ(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = ᛲᲈᲁᲀ.ᛶᛴᛵᲁ[config.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                return i != 4 ? 4 : 8;
            }
        }
        return i2;
    }

    public static int ᛵᲇᛴᲇ(int i, int i2) {
        return (i2 * 31) + i;
    }

    public static boolean ᛶᛱᛳᛸ(int i, int i2) {
        if (i > 0 || i == Integer.MIN_VALUE) {
            return i2 > 0 || i2 == Integer.MIN_VALUE;
        }
        return false;
    }

    public static int ᛶᛲᲁᲀ(int i, float f) {
        return (int) ((i * f) + 0.5f);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0191  */
    public static final void ᛶᛴᛵᲁ(final String str, final ᛶᲁᛵᛸ r19, final ᛵᛶᲀᛶ r20, final int i, final boolean z, final int i2, final int i3, ᛶᲁᲀᲁ r25, final int i4) {
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        boolean z4;
        int length;
        r25.ᲇᛳᛸᛱ(-1040751001);
        if ((i4 & 6) == 0) {
            i5 = (r25.ᛴᛱᛲᛵ(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= r25.ᛴᛱᛲᛵ(r19) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= r25.ᛴᛱᛲᛵ(r20) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= r25.ᲁᲈᲁᛶ(null) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 = i;
            i5 |= r25.ᛸᛲᛵᲁ(i6) ? 16384 : 8192;
        } else {
            i6 = i;
        }
        if ((196608 & i4) == 0) {
            z2 = z;
            i5 |= r25.ᛲᛲᛸᲈ(z2) ? 131072 : 65536;
        } else {
            z2 = z;
        }
        if ((1572864 & i4) == 0) {
            i5 |= r25.ᛸᛲᛵᲁ(i2) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i5 |= r25.ᛸᛲᛵᲁ(i3) ? 8388608 : 4194304;
        }
        int i7 = i5 | 100663296;
        if ((805306368 & i4) == 0) {
            i7 |= (1073741824 & i4) == 0 ? r25.ᛴᛱᛲᛵ(null) : r25.ᲁᲈᲁᛶ(null) ? 536870912 : 268435456;
        }
        if (r25.ᛶᛵ(i7 & 1, (306783379 & i7) != 306783378)) {
            if (i3 <= 0 || i2 <= 0) {
                ᲁᲀᲀᲈ.ᛶᛴᛵᲁ("both minLines " + i3 + " and maxLines " + i2 + " must be greater than zero");
            }
            if (i3 > i2) {
                ᲁᲀᲀᲈ.ᛶᛴᛵᲁ("minLines " + i3 + " must be less than or equal to maxLines " + i2);
            }
            if (r25.ᲀᛵᛵᲁ(ᲁᛲᲀᛶ.ᛶᛴᛵᲁ) != null) {
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                return;
            }
            r25.ᛷᲀᛸᛶ(356914239);
            r25.ᲇᲈᛱᛵ(false);
            ᲈᲁᛶ r15 = (ᲈᲁᛶ) r25.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᛷᲈᛸᲀ);
            Executor executor = (Executor) r25.ᲀᛵᛵᲁ(ᛳᛶᛱᛱ.ᛶᛴᛵᲁ);
            if (executor == null || (length = str.length()) < 8 || length >= 1000) {
                z3 = false;
                z4 = true;
                r25.ᛷᲀᛸᛶ(1255914055);
                r25.ᲇᲈᛱᛵ(false);
            } else {
                Boolean boolValueOf = ᛳᛶᛱᛱ.ᲈᛵᲇᛶ;
                if (boolValueOf == null) {
                    boolValueOf = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
                    ᛳᛶᛱᛱ.ᲈᛵᲇᛶ = boolValueOf;
                }
                if (boolValueOf.booleanValue()) {
                    r25.ᛷᲀᛸᛶ(1254298614);
                    try {
                        z3 = false;
                        z4 = true;
                        try {
                            executor.execute(new ᛴᛲᲁᲈ(r20, (ᲀᲈᲈᲁ) r25.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᛱᲇᛳ), str, (ᛵᲇᛳᲀ) r25.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᲈᲁᛶ), r15, (byte) 0));
                        } catch (RejectedExecutionException unused) {
                        }
                    } catch (RejectedExecutionException unused2) {
                        z3 = false;
                        z4 = true;
                    }
                    r25.ᲇᲈᛱᛵ(z3);
                } else {
                    z3 = false;
                    z4 = true;
                    r25.ᛷᲀᛸᛶ(1255914055);
                    r25.ᲇᲈᛱᛵ(false);
                }
            }
            r25.ᛷᲀᛸᛶ(357875859);
            r25.ᲇᲈᛱᛵ(z3);
            boolean z5 = z4;
            ᛶᲁᛵᛸ r3 = r19.ᲇᛲᛲᛳ(new ᛲᛶᛱᛴ(str, r20, r15, i6, z2, i2, i3));
            ᛴᲀᲀᛱ r4 = ᛴᲀᲀᛱ.ᛸᛲᛵᲁ;
            int iHashCode = Long.hashCode(r25.ᛶᛷᛷᛶ);
            ᛶᲁᛵᛸ r5 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r25, r3);
            ᲁᲁᛶ r6 = r25.ᲁᲈᛳᛸ();
            ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
            ᛸᛴᲁᛱ r7 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
            r25.ᛷᲇᛲᛷ();
            if (r25.ᛸᛲᲁᲀ) {
                r25.ᛷᲈᛸᲀ(r7);
            } else {
                r25.ᛳᛵᲀᛶ();
            }
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r4, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r25);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r6, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r25);
            ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r25, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r5, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r25);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r25);
            r25.ᲇᲈᛱᛵ(z5);
        } else {
            r25.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r9 = r25.ᛸᛳᛶᲁ();
        if (r9 != null) {
            r9.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᛲᛷᛳᛸ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i8 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i4 | 1);
                    String str2 = str;
                    ᛶᲁᛵᛸ r1 = r19;
                    ᛵᛶᲀᛶ r2 = r20;
                    boolean z6 = i;
                    boolean z7 = z;
                    int i9 = i2;
                    ᲀᛵᛴᛶ.ᛶᛴᛵᲁ(str2, r1, r2, z6 ? 1 : 0, z7, i9, i3 ? 1 : 0, (ᛶᲁᲀᲁ) obj, i8);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static final void ᛶᲈᛸ(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static final void ᛷᲈᛸᲀ(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(th, th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0168  */
    /* JADX WARN: Code duplicated, block: B:104:0x017f  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0108  */
    /* JADX WARN: Code duplicated, block: B:76:0x010b  */
    /* JADX WARN: Code duplicated, block: B:78:0x010e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0111  */
    /* JADX WARN: Code duplicated, block: B:81:0x0114  */
    /* JADX WARN: Code duplicated, block: B:84:0x011a  */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0127  */
    /* JADX WARN: Code duplicated, block: B:92:0x013e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0150  */
    /* JADX WARN: Code duplicated, block: B:96:0x0156  */
    /* JADX WARN: Code duplicated, block: B:98:0x0164  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r34v1 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    public static final void ᛸᛲᛵᲁ(final String str, ᛶᲁᛵᛸ r26, long j, long j2, ᛷᛲᲀᛸ r31, long j3, ᛳᛱᛸᛷ r34, long j4, int i, boolean z, int i2, int i3, ᛵᛶᲀᛶ r41, ᛶᲁᲀᲁ r42, final int i4, final int i5) {
        int i6;
        ᛶᲁᛵᛸ r7;
        int i7;
        long j5;
        int i8;
        int i9;
        int i10;
        int i11;
        long j6;
        int i12;
        int i13;
        int i14;
        int i15;
        ᛷᛲᲀᛸ r5;
        int i16;
        int i17;
        int i18;
        ᛳᛱᛸᛷ r4;
        char c;
        int i19;
        int i20;
        boolean z2;
        final ᛳᛱᛸᛷ r10;
        final long j7;
        final long j8;
        final long j9;
        final int i21;
        final int i22;
        final ᛵᛶᲀᛶ r17;
        final ᛶᲁᛵᛸ r2;
        final ᛷᛲᲀᛸ r8;
        final long j10;
        final int i23;
        final boolean z3;
        ᛸᛳᲇᲇ r0;
        ᛶᲁᛵᛸ r1;
        long j11;
        ᛳᛱᛸᛷ r3;
        int i24;
        ᛵᛶᲀᛶ r18;
        long j12;
        boolean z4;
        int i25;
        long j13;
        boolean z5;
        ?? r6;
        r42.ᲇᛳᛸᛱ(1564786705);
        if ((i4 & 6) == 0) {
            i6 = i4 | (r42.ᛴᛱᛲᛵ(str) ? 4 : 2);
        } else {
            i6 = i4;
        }
        int i26 = i5 & 2;
        if (i26 == 0) {
            if ((i4 & 48) == 0) {
                r7 = r26;
                i6 |= r42.ᛴᛱᛲᛵ(r7) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                i9 = i6 | 384;
                j5 = j;
            } else {
                j5 = j;
                if (r42.ᲇᛸᛵᛶ(j5)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i9 = i6 | i8;
            }
            i10 = i9 | 3072;
            i11 = i5 & 16;
            if (i11 != 0) {
                i13 = i9 | 27648;
                j6 = j2;
            } else {
                j6 = j2;
                if (r42.ᲇᛸᛵᛶ(j6)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i13 = i12 | i10;
            }
            i14 = 196608 | i13;
            i15 = i5 & 64;
            if (i15 != 0) {
                if ((i4 & 1572864) == 0) {
                    r5 = r31;
                    if (r42.ᛴᛱᛲᛵ(r5)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i14 |= i16;
                }
                i17 = i14 | 918552576;
                i18 = i5 & 1024;
                if (i18 != 0) {
                    c = 6;
                    r4 = r34;
                } else {
                    r4 = r34;
                    if (r42.ᛴᛱᛲᛵ(r4)) {
                        c = 4;
                    } else {
                        c = 2;
                    }
                }
                int i27 = c | 28080;
                if ((i5 & 131072) == 0 || !r42.ᛴᛱᛲᛵ(r41)) {
                    i19 = 4194304;
                } else {
                    i19 = 8388608;
                }
                int i28 = i27 | i19;
                i20 = 1;
                if ((i17 & 306783379) == 306783378 || (i28 & 4793491) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (r42.ᛶᛵ(i17 & 1, z2)) {
                    r42.ᛶᛷᛷᛶ();
                    if ((i4 & 1) != 0 || r42.ᲇᲈᛷᲈ()) {
                        if (i26 != 0) {
                            r1 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
                        } else {
                            r1 = r7;
                        }
                        if (i7 != 0) {
                            j11 = ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
                        } else {
                            j11 = j5;
                        }
                        if (i11 != 0) {
                            j6 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                        }
                        if (i15 != 0) {
                            r5 = null;
                        }
                        j8 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                        r3 = i18 == 0 ? r4 : null;
                        i24 = Integer.MAX_VALUE;
                        if ((i5 & 131072) != 0) {
                            r18 = (ᛵᛶᲀᛶ) ((ᲈᛴᛸᛱ) r42.ᲀᛵᛵᲁ(ᲀᛲᛱᛶ.ᛶᛴᛵᲁ)).ᛶᛴᛵᲁ.getValue();
                        } else {
                            r18 = r41;
                        }
                        j12 = j8;
                        z4 = true;
                        i25 = 1;
                    } else {
                        r42.ᛶᛱᛸᛲ();
                        j12 = j4;
                        i20 = i;
                        i25 = i3;
                        r18 = r41;
                        r3 = r4;
                        r1 = r7;
                        j11 = j5;
                        j8 = j3;
                        z4 = z;
                        i24 = i2;
                    }
                    r42.ᛵᛷᛶ();
                    r42.ᛷᲀᛸᛶ(521493780);
                    if (j11 != 16) {
                        z4 = z4;
                        j13 = j11;
                        z5 = false;
                    } else {
                        r42.ᛷᲀᛸᛶ(521494553);
                        j13 = r18.ᛶᛴᛵᲁ();
                        if (j13 != 16) {
                            j13 = ((ᲀᛷᛳᲇ) r42.ᲀᛵᛵᲁ(ᲇᛴᛴᛳ.ᛶᛴᛵᲁ)).ᛶᛴᛵᲁ;
                        }
                        z5 = false;
                        r42.ᲇᲈᛱᛵ(false);
                    }
                    r42.ᲇᲈᛱᛵ(z5);
                    r6 = z5;
                    if (r3 != null) {
                        r6 = r3.ᛶᛴᛵᲁ;
                    }
                    ᛵᛶᲀᛶ r27 = r18;
                    boolean z6 = z4;
                    int i29 = i25;
                    int i30 = i20;
                    ᛶᛴᛵᲁ(str, r1, ᛵᛶᲀᛶ.ᲈᛵᲇᛶ(r27, j13, j6, r5, j8, r6 == true ? 1 : 0, j12, 16609104), i30, z6, i24, i29, r42, (i17 & 126) | 819686400);
                    r17 = r27;
                    j9 = j12;
                    i22 = i29;
                    j7 = j11;
                    i21 = i24;
                    r10 = r3;
                    r8 = r5;
                    j10 = j6;
                    i23 = i20;
                    z3 = z6;
                    r2 = r1;
                } else {
                    r42.ᛶᛱᛸᛲ();
                    r10 = r4;
                    j7 = j5;
                    j8 = j3;
                    j9 = j4;
                    i21 = i2;
                    i22 = i3;
                    r17 = r41;
                    r2 = r7;
                    r8 = r5;
                    j10 = j6;
                    i23 = i;
                    z3 = z;
                }
                r0 = r42.ᛸᛳᛶᲁ();
                if (r0 != null) {
                    r0.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᛸᲈᲇ
                        @Override // yyds.ᛶᲀᲇᲁ
                        public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int i31 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i4 | 1);
                            String str2 = str;
                            ᛶᲁᛵᛸ r9 = r2;
                            long j14 = j7;
                            long j15 = j10;
                            ᛷᛲᲀᛸ r11 = r8;
                            long j16 = j8;
                            ᛳᛱᛸᛷ r12 = r10;
                            long j17 = j9;
                            boolean z7 = i23;
                            boolean z8 = z3;
                            int i32 = i21;
                            boolean z9 = i22;
                            ᛵᛶᲀᛶ r13 = r17;
                            int i33 = i5;
                            ᲀᛵᛴᛶ.ᛸᛲᛵᲁ(str2, r9, j14, j15, r11, j16, r12, j17, z7 ? 1 : 0, z8, i32, z9 ? 1 : 0, r13, (ᛶᲁᲀᲁ) obj, i31, i33);
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                    };
                }
            }
            i14 = 1769472 | i13;
            r5 = r31;
            i17 = i14 | 918552576;
            i18 = i5 & 1024;
            if (i18 != 0) {
                c = 6;
                r4 = r34;
            } else {
                r4 = r34;
                if (r42.ᛴᛱᛲᛵ(r4)) {
                    c = 4;
                } else {
                    c = 2;
                }
            }
            int i210 = c | 28080;
            if ((i5 & 131072) == 0) {
                i19 = 4194304;
            } else {
                i19 = 4194304;
            }
            int i211 = i210 | i19;
            i20 = 1;
            if ((i17 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (r42.ᛶᛵ(i17 & 1, z2)) {
                r42.ᛶᛷᛷᛶ();
                if ((i4 & 1) != 0) {
                    if (i26 != 0) {
                        r1 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
                    } else {
                        r1 = r7;
                    }
                    if (i7 != 0) {
                        j11 = ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
                    } else {
                        j11 = j5;
                    }
                    if (i11 != 0) {
                        j6 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                    }
                    if (i15 != 0) {
                        r5 = null;
                    }
                    j8 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                    if (i18 == 0) {
                    }
                    i24 = Integer.MAX_VALUE;
                    if ((i5 & 131072) != 0) {
                        r18 = (ᛵᛶᲀᛶ) ((ᲈᛴᛸᛱ) r42.ᲀᛵᛵᲁ(ᲀᛲᛱᛶ.ᛶᛴᛵᲁ)).ᛶᛴᛵᲁ.getValue();
                    } else {
                        r18 = r41;
                    }
                    j12 = j8;
                    z4 = true;
                    i25 = 1;
                } else {
                    if (i26 != 0) {
                        r1 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
                    } else {
                        r1 = r7;
                    }
                    if (i7 != 0) {
                        j11 = ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
                    } else {
                        j11 = j5;
                    }
                    if (i11 != 0) {
                        j6 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                    }
                    if (i15 != 0) {
                        r5 = null;
                    }
                    j8 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                    if (i18 == 0) {
                    }
                    i24 = Integer.MAX_VALUE;
                    if ((i5 & 131072) != 0) {
                        r18 = (ᛵᛶᲀᛶ) ((ᲈᛴᛸᛱ) r42.ᲀᛵᛵᲁ(ᲀᛲᛱᛶ.ᛶᛴᛵᲁ)).ᛶᛴᛵᲁ.getValue();
                    } else {
                        r18 = r41;
                    }
                    j12 = j8;
                    z4 = true;
                    i25 = 1;
                }
                r42.ᛵᛷᛶ();
                r42.ᛷᲀᛸᛶ(521493780);
                if (j11 != 16) {
                    z4 = z4;
                    j13 = j11;
                    z5 = false;
                } else {
                    r42.ᛷᲀᛸᛶ(521494553);
                    j13 = r18.ᛶᛴᛵᲁ();
                    if (j13 != 16) {
                        j13 = ((ᲀᛷᛳᲇ) r42.ᲀᛵᛵᲁ(ᲇᛴᛴᛳ.ᛶᛴᛵᲁ)).ᛶᛴᛵᲁ;
                    }
                    z5 = false;
                    r42.ᲇᲈᛱᛵ(false);
                }
                r42.ᲇᲈᛱᛵ(z5);
                r6 = z5;
                if (r3 != null) {
                    r6 = r3.ᛶᛴᛵᲁ;
                }
                ᛵᛶᲀᛶ r28 = r18;
                boolean z7 = z4;
                int i212 = i25;
                int i31 = i20;
                ᛶᛴᛵᲁ(str, r1, ᛵᛶᲀᛶ.ᲈᛵᲇᛶ(r28, j13, j6, r5, j8, r6 == true ? 1 : 0, j12, 16609104), i31, z7, i24, i212, r42, (i17 & 126) | 819686400);
                r17 = r28;
                j9 = j12;
                i22 = i212;
                j7 = j11;
                i21 = i24;
                r10 = r3;
                r8 = r5;
                j10 = j6;
                i23 = i20;
                z3 = z7;
                r2 = r1;
            } else {
                r42.ᛶᛱᛸᛲ();
                r10 = r4;
                j7 = j5;
                j8 = j3;
                j9 = j4;
                i21 = i2;
                i22 = i3;
                r17 = r41;
                r2 = r7;
                r8 = r5;
                j10 = j6;
                i23 = i;
                z3 = z;
            }
            r0 = r42.ᛸᛳᛶᲁ();
            if (r0 != null) {
                r0.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᛸᲈᲇ
                    @Override // yyds.ᛶᲀᲇᲁ
                    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int i32 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i4 | 1);
                        String str2 = str;
                        ᛶᲁᛵᛸ r9 = r2;
                        long j14 = j7;
                        long j15 = j10;
                        ᛷᛲᲀᛸ r11 = r8;
                        long j16 = j8;
                        ᛳᛱᛸᛷ r12 = r10;
                        long j17 = j9;
                        boolean z8 = i23;
                        boolean z9 = z3;
                        int i33 = i21;
                        boolean z10 = i22;
                        ᛵᛶᲀᛶ r13 = r17;
                        int i34 = i5;
                        ᲀᛵᛴᛶ.ᛸᛲᛵᲁ(str2, r9, j14, j15, r11, j16, r12, j17, z8 ? 1 : 0, z9, i33, z10 ? 1 : 0, r13, (ᛶᲁᲀᲁ) obj, i32, i34);
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
            }
        }
        i6 |= 48;
        r7 = r26;
        i7 = i5 & 4;
        if (i7 != 0) {
            i9 = i6 | 384;
            j5 = j;
        } else {
            j5 = j;
            if (r42.ᲇᛸᛵᛶ(j5)) {
                i8 = 256;
            } else {
                i8 = 128;
            }
            i9 = i6 | i8;
        }
        i10 = i9 | 3072;
        i11 = i5 & 16;
        if (i11 != 0) {
            i13 = i9 | 27648;
            j6 = j2;
        } else {
            j6 = j2;
            if (r42.ᲇᛸᛵᛶ(j6)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i13 = i12 | i10;
        }
        i14 = 196608 | i13;
        i15 = i5 & 64;
        if (i15 != 0) {
            if ((i4 & 1572864) == 0) {
                r5 = r31;
                if (r42.ᛴᛱᛲᛵ(r5)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i14 |= i16;
            }
            i17 = i14 | 918552576;
            i18 = i5 & 1024;
            if (i18 != 0) {
                c = 6;
                r4 = r34;
            } else {
                r4 = r34;
                if (r42.ᛴᛱᛲᛵ(r4)) {
                    c = 4;
                } else {
                    c = 2;
                }
            }
            int i213 = c | 28080;
            if ((i5 & 131072) == 0) {
                i19 = 4194304;
            } else {
                i19 = 4194304;
            }
            int i214 = i213 | i19;
            i20 = 1;
            if ((i17 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (r42.ᛶᛵ(i17 & 1, z2)) {
                r42.ᛶᛷᛷᛶ();
                if ((i4 & 1) != 0) {
                    if (i26 != 0) {
                        r1 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
                    } else {
                        r1 = r7;
                    }
                    if (i7 != 0) {
                        j11 = ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
                    } else {
                        j11 = j5;
                    }
                    if (i11 != 0) {
                        j6 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                    }
                    if (i15 != 0) {
                        r5 = null;
                    }
                    j8 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                    if (i18 == 0) {
                    }
                    i24 = Integer.MAX_VALUE;
                    if ((i5 & 131072) != 0) {
                        r18 = (ᛵᛶᲀᛶ) ((ᲈᛴᛸᛱ) r42.ᲀᛵᛵᲁ(ᲀᛲᛱᛶ.ᛶᛴᛵᲁ)).ᛶᛴᛵᲁ.getValue();
                    } else {
                        r18 = r41;
                    }
                    j12 = j8;
                    z4 = true;
                    i25 = 1;
                } else {
                    if (i26 != 0) {
                        r1 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
                    } else {
                        r1 = r7;
                    }
                    if (i7 != 0) {
                        j11 = ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
                    } else {
                        j11 = j5;
                    }
                    if (i11 != 0) {
                        j6 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                    }
                    if (i15 != 0) {
                        r5 = null;
                    }
                    j8 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                    if (i18 == 0) {
                    }
                    i24 = Integer.MAX_VALUE;
                    if ((i5 & 131072) != 0) {
                        r18 = (ᛵᛶᲀᛶ) ((ᲈᛴᛸᛱ) r42.ᲀᛵᛵᲁ(ᲀᛲᛱᛶ.ᛶᛴᛵᲁ)).ᛶᛴᛵᲁ.getValue();
                    } else {
                        r18 = r41;
                    }
                    j12 = j8;
                    z4 = true;
                    i25 = 1;
                }
                r42.ᛵᛷᛶ();
                r42.ᛷᲀᛸᛶ(521493780);
                if (j11 != 16) {
                    z4 = z4;
                    j13 = j11;
                    z5 = false;
                } else {
                    r42.ᛷᲀᛸᛶ(521494553);
                    j13 = r18.ᛶᛴᛵᲁ();
                    if (j13 != 16) {
                        j13 = ((ᲀᛷᛳᲇ) r42.ᲀᛵᛵᲁ(ᲇᛴᛴᛳ.ᛶᛴᛵᲁ)).ᛶᛴᛵᲁ;
                    }
                    z5 = false;
                    r42.ᲇᲈᛱᛵ(false);
                }
                r42.ᲇᲈᛱᛵ(z5);
                r6 = z5;
                if (r3 != null) {
                    r6 = r3.ᛶᛴᛵᲁ;
                }
                ᛵᛶᲀᛶ r29 = r18;
                boolean z8 = z4;
                int i215 = i25;
                int i32 = i20;
                ᛶᛴᛵᲁ(str, r1, ᛵᛶᲀᛶ.ᲈᛵᲇᛶ(r29, j13, j6, r5, j8, r6 == true ? 1 : 0, j12, 16609104), i32, z8, i24, i215, r42, (i17 & 126) | 819686400);
                r17 = r29;
                j9 = j12;
                i22 = i215;
                j7 = j11;
                i21 = i24;
                r10 = r3;
                r8 = r5;
                j10 = j6;
                i23 = i20;
                z3 = z8;
                r2 = r1;
            } else {
                r42.ᛶᛱᛸᛲ();
                r10 = r4;
                j7 = j5;
                j8 = j3;
                j9 = j4;
                i21 = i2;
                i22 = i3;
                r17 = r41;
                r2 = r7;
                r8 = r5;
                j10 = j6;
                i23 = i;
                z3 = z;
            }
            r0 = r42.ᛸᛳᛶᲁ();
            if (r0 != null) {
                r0.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᛸᲈᲇ
                    @Override // yyds.ᛶᲀᲇᲁ
                    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int i33 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i4 | 1);
                        String str2 = str;
                        ᛶᲁᛵᛸ r9 = r2;
                        long j14 = j7;
                        long j15 = j10;
                        ᛷᛲᲀᛸ r11 = r8;
                        long j16 = j8;
                        ᛳᛱᛸᛷ r12 = r10;
                        long j17 = j9;
                        boolean z9 = i23;
                        boolean z10 = z3;
                        int i34 = i21;
                        boolean z11 = i22;
                        ᛵᛶᲀᛶ r13 = r17;
                        int i35 = i5;
                        ᲀᛵᛴᛶ.ᛸᛲᛵᲁ(str2, r9, j14, j15, r11, j16, r12, j17, z9 ? 1 : 0, z10, i34, z11 ? 1 : 0, r13, (ᛶᲁᲀᲁ) obj, i33, i35);
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
            }
        }
        i14 = 1769472 | i13;
        r5 = r31;
        i17 = i14 | 918552576;
        i18 = i5 & 1024;
        if (i18 != 0) {
            c = 6;
            r4 = r34;
        } else {
            r4 = r34;
            if (r42.ᛴᛱᛲᛵ(r4)) {
                c = 4;
            } else {
                c = 2;
            }
        }
        int i216 = c | 28080;
        if ((i5 & 131072) == 0) {
            i19 = 4194304;
        } else {
            i19 = 4194304;
        }
        int i217 = i216 | i19;
        i20 = 1;
        if ((i17 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (r42.ᛶᛵ(i17 & 1, z2)) {
            r42.ᛶᛷᛷᛶ();
            if ((i4 & 1) != 0) {
                if (i26 != 0) {
                    r1 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
                } else {
                    r1 = r7;
                }
                if (i7 != 0) {
                    j11 = ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
                } else {
                    j11 = j5;
                }
                if (i11 != 0) {
                    j6 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                }
                if (i15 != 0) {
                    r5 = null;
                }
                j8 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                if (i18 == 0) {
                }
                i24 = Integer.MAX_VALUE;
                if ((i5 & 131072) != 0) {
                    r18 = (ᛵᛶᲀᛶ) ((ᲈᛴᛸᛱ) r42.ᲀᛵᛵᲁ(ᲀᛲᛱᛶ.ᛶᛴᛵᲁ)).ᛶᛴᛵᲁ.getValue();
                } else {
                    r18 = r41;
                }
                j12 = j8;
                z4 = true;
                i25 = 1;
            } else {
                if (i26 != 0) {
                    r1 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
                } else {
                    r1 = r7;
                }
                if (i7 != 0) {
                    j11 = ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
                } else {
                    j11 = j5;
                }
                if (i11 != 0) {
                    j6 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                }
                if (i15 != 0) {
                    r5 = null;
                }
                j8 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
                if (i18 == 0) {
                }
                i24 = Integer.MAX_VALUE;
                if ((i5 & 131072) != 0) {
                    r18 = (ᛵᛶᲀᛶ) ((ᲈᛴᛸᛱ) r42.ᲀᛵᛵᲁ(ᲀᛲᛱᛶ.ᛶᛴᛵᲁ)).ᛶᛴᛵᲁ.getValue();
                } else {
                    r18 = r41;
                }
                j12 = j8;
                z4 = true;
                i25 = 1;
            }
            r42.ᛵᛷᛶ();
            r42.ᛷᲀᛸᛶ(521493780);
            if (j11 != 16) {
                z4 = z4;
                j13 = j11;
                z5 = false;
            } else {
                r42.ᛷᲀᛸᛶ(521494553);
                j13 = r18.ᛶᛴᛵᲁ();
                if (j13 != 16) {
                    j13 = ((ᲀᛷᛳᲇ) r42.ᲀᛵᛵᲁ(ᲇᛴᛴᛳ.ᛶᛴᛵᲁ)).ᛶᛴᛵᲁ;
                }
                z5 = false;
                r42.ᲇᲈᛱᛵ(false);
            }
            r42.ᲇᲈᛱᛵ(z5);
            r6 = z5;
            if (r3 != null) {
                r6 = r3.ᛶᛴᛵᲁ;
            }
            ᛵᛶᲀᛶ r210 = r18;
            boolean z9 = z4;
            int i218 = i25;
            int i33 = i20;
            ᛶᛴᛵᲁ(str, r1, ᛵᛶᲀᛶ.ᲈᛵᲇᛶ(r210, j13, j6, r5, j8, r6 == true ? 1 : 0, j12, 16609104), i33, z9, i24, i218, r42, (i17 & 126) | 819686400);
            r17 = r210;
            j9 = j12;
            i22 = i218;
            j7 = j11;
            i21 = i24;
            r10 = r3;
            r8 = r5;
            j10 = j6;
            i23 = i20;
            z3 = z9;
            r2 = r1;
        } else {
            r42.ᛶᛱᛸᛲ();
            r10 = r4;
            j7 = j5;
            j8 = j3;
            j9 = j4;
            i21 = i2;
            i22 = i3;
            r17 = r41;
            r2 = r7;
            r8 = r5;
            j10 = j6;
            i23 = i;
            z3 = z;
        }
        r0 = r42.ᛸᛳᛶᲁ();
        if (r0 != null) {
            r0.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᛸᲈᲇ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i34 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i4 | 1);
                    String str2 = str;
                    ᛶᲁᛵᛸ r9 = r2;
                    long j14 = j7;
                    long j15 = j10;
                    ᛷᛲᲀᛸ r11 = r8;
                    long j16 = j8;
                    ᛳᛱᛸᛷ r12 = r10;
                    long j17 = j9;
                    boolean z10 = i23;
                    boolean z11 = z3;
                    int i35 = i21;
                    boolean z12 = i22;
                    ᛵᛶᲀᛶ r13 = r17;
                    int i36 = i5;
                    ᲀᛵᛴᛶ.ᛸᛲᛵᲁ(str2, r9, j14, j15, r11, j16, r12, j17, z10 ? 1 : 0, z11, i35, z12 ? 1 : 0, r13, (ᛶᲁᲀᲁ) obj, i34, i36);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static void ᛸᛳᛱᛷ(Object obj) {
        ᲀᛵᛵᲁ(obj, "Argument must not be null");
    }

    public static final long ᛸᛳᛶᲁ(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public static int ᛸᛴᲈᛳ(int i, Object obj) {
        return ᛵᲇᛴᲇ(obj == null ? 0 : obj.hashCode(), i);
    }

    public static void ᲀᛵᛵᲁ(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(str);
    }

    public static final void ᲀᲈᛳᲁ(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [yyds.ᛶᲀᲇᲁ] */
    /* JADX WARN: Type inference failed for: r5v0, types: [yyds.ᛴᛲᛲᛱ] */
    /* JADX WARN: Type inference failed for: r6v0, types: [yyds.ᛶᲀᲇᲁ] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.StringBuilder] */
    public static final Object ᲁᛱᲇᛳ(ᛴᛲᛲᛱ r5, ᛶᲀᲇᲁ r6, ᲀᛶᛲᲀ r7) {
        ᛲᛵᛲᛴ r1;
        ?? r2;
        ᛶᲀᛳᛲ r8;
        ᲇᛵᲀᛷ e;
        ᛳᛶᛷᛳ r9;
        ?? r3;
        ᛸᛲᲈᛴ r0 = ᛳᛲᛵᲁ.ᲇᛸᛵᛶ;
        if (r7 instanceof ᛲᛵᛲᛴ) {
            r1 = (ᛲᛵᛲᛴ) r7;
            int i = r1.ᛶᛲᲁᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᛶᛲᲁᲀ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᛲᛵᛲᛴ(r7);
            }
        } else {
            r1 = new ᛲᛵᛲᛴ(r7);
        }
        Object obj = r1.ᲁᲈᛳᛸ;
        int i2 = r1.ᛶᛲᲁᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛶᲀᛳᛲ r10 = new ᛶᲀᛳᛲ();
            r10.ᛴᛱᛲᛵ = r0;
            ᛳᛶᛷᛳ r4 = new ᛳᛶᛷᛳ(r6, r10);
            try {
                r1.ᛸᛳᛱᛷ = (ᛸᛶᛶᛳ) r6;
                r1.ᲀᛵᛵᲁ = r10;
                r1.ᛷᲈᛸᲀ = r4;
                r1.ᛶᛲᲁᲀ = 1;
                Object obj2 = r5.ᲁᛱᲇᛳ(r4, r1);
                ᛱᲇᛶ r11 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                if (obj2 == r11) {
                    return r11;
                }
                r3 = r6;
                r8 = r10;
            } catch (ᲇᛵᲀᛷ e2) {
                r2 = r6;
                r8 = r10;
                e = e2;
                r9 = r4;
                r3 = r2;
                if (e.ᛴᛱᛲᛵ != r9) {
                    throw e;
                }
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r9 = r1.ᛷᲈᛸᲀ;
            r8 = r1.ᲀᛵᛵᲁ;
            r2 = (ᛶᲀᲇᲁ) r1.ᛸᛳᛱᛷ;
            try {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r3 = r2;
            } catch (ᲇᛵᲀᛷ e3) {
                e = e3;
                r3 = r2;
                if (e.ᛴᛱᛲᛵ != r9) {
                    throw e;
                }
            }
        }
        Object obj3 = r8.ᛴᛱᛲᛵ;
        if (obj3 != r0) {
            return obj3;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + r3);
    }

    public static void ᲁᛵᛵᛶ(Runnable runnable) {
        ᲈᛶᛱᛳ().post(runnable);
    }

    public static ArrayList ᲁᛵᲀᛵ(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void ᲁᲈᛳᛸ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
        ᛳᲈᲁᛲ(str);
    }

    public static void ᲁᲈᲁᛶ(String str, boolean z) {
        if (z) {
            return;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(str);
    }

    public static final void ᲇᛲᛲᛳ(ᛶᲁᲀᲁ r4, int i) {
        r4.ᲇᛳᛸᛱ(890249590);
        final byte b = 1;
        if (r4.ᛶᛵ(i & 1, i != 0)) {
            final ViewParent parent = ((View) r4.ᲀᛵᛵᲁ(ᲁᛳᛶᲀ.ᲇᛸᛵᛶ)).getParent();
            boolean z = r4.ᲁᲈᲁᛶ(parent);
            Object obj = r4.ᛶᛲᲈᲈ();
            if (z || obj == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                obj = new ᲀᛸᲁᛱ() { // from class: yyds.ᲁᛵᲈᛱ
                    static {
                        NativeUtil.classesInit0(76);
                    }

                    @Override // yyds.ᲀᛸᲁᛱ
                    public final native Object ᲁᲈᲁᛶ(Object obj2);
                };
                r4.ᲇᛴᲈᲈ(obj);
            }
            ᛱᛵᲀᛸ.ᲈᛵᲇᛶ(parent, (ᲀᛸᲁᛱ) obj, r4);
        } else {
            r4.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r5 = r4.ᛸᛳᛶᲁ();
        if (r5 != null) {
            r5.ᛸᛲᛵᲁ = new ᛵᛳᲇᛴ(i);
        }
    }

    public static final void ᲇᛵᲀᛷ(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static TextView ᲇᛸᛵᛶ(Context context, String str, int i, float f, ᛷᛲᲁᛶ r5) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(14.0f);
        textView.setGravity(17);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextColor(i);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(419310677);
        gradientDrawable.setStroke(ᛶᛲᲁᲀ(1, f), 1727933525);
        gradientDrawable.setCornerRadius(ᛶᛲᲁᲀ(12, f));
        textView.setBackground(gradientDrawable);
        textView.setOnClickListener(new ᛴᛳᛱᛳ(r5, (byte) 0));
        return textView;
    }

    public static byte[] ᲇᲀᛴᛸ() {
        return new byte[]{123, 69, -102, -75, -87, 49, -58, -100, 6, -27, -118, 9, -3, -64, -126, -5};
    }

    public static final Object ᲇᲈᛱᛵ(Object[] objArr, long j) {
        return objArr[((int) j) & (objArr.length - 1)];
    }

    public static final ᛶᲁᛵᛸ ᲇᲈᛷᲈ(ᛶᲁᛵᛸ r1, ᛱᲀᛶᲁ r2) {
        return r1.ᲇᛲᛲᛳ(new ᲁᲇᲈᛳ(r2));
    }

    public static byte[] ᲈᛴᛱᲇ(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622152327368704L));
        mac.init(new SecretKeySpec(bArr, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622199572008960L)));
        byte[] bArrDoFinal = mac.doFinal(bArr2);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622246816649216L);
        return bArrDoFinal;
    }

    public static final ᛷᲈᛶᲀ ᲈᛵᲇᛶ(int i, int i2) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i <= 0 && i2 != 1) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ".concat(ᲁᛸᛵᛴ.ᲈᛴᛱᲇ(i2)));
            return null;
        }
        if (i < 0) {
            i = Integer.MAX_VALUE;
        }
        return new ᛷᲈᛶᲀ(0, i, i2);
    }

    public static Handler ᲈᛶᛱᛳ() {
        if (ᲇᛲᛲᛳ == null) {
            synchronized (ᲀᛵᛴᛶ.class) {
                if (ᲇᛲᛲᛳ == null) {
                    ᲇᛲᛲᛳ = new Handler(Looper.getMainLooper());
                }
            }
        }
        return ᲇᛲᛲᛳ;
    }
}
