package yyds;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᛵᛴᛳ {
    public static final ᛵᛳᛲᛵ ᛶᛴᛵᲁ = new ᛵᛳᛲᛵ(16);
    public static final ᛶᲀᲈᛳ ᛸᛲᛵᲁ;
    public static final Object ᲇᛲᛲᛳ;
    public static final ThreadPoolExecutor ᲈᛵᲇᛶ;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ᛴᛳᛶᲇ((byte) 2));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        ᲈᛵᲇᛶ = threadPoolExecutor;
        ᲇᛲᛲᛳ = new Object();
        ᛸᛲᛵᲁ = new ᛶᲀᲈᛳ(0);
    }

    public static String ᛶᛴᛵᲁ(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((ᲈᛵᛱᛷ) list.get(i2)).ᛲᛲᛸᲈ);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[EDGE_INSN: B:21:0x0040->B:26:0x004a BREAK  A[LOOP:0: B:17:0x0036->B:23:0x0044]] */
    public static ᛸᛶᲈᛲ ᲈᛵᲇᛶ(String str, Context context, List list, int i) {
        ᛸᛶᲈᛲ r8;
        int i2;
        Typeface typeface;
        ᛵᛳᛲᛵ r0 = ᛶᛴᛵᲁ;
        ᛱᛵᲀᛸ.ᲀᛵᛵᲁ("getFontSync");
        try {
            Typeface typeface2 = (Typeface) r0.ᲈᛵᲇᛶ(str);
            if (typeface2 != null) {
                r8 = new ᛸᛶᲈᛲ(typeface2);
            } else {
                try {
                    ᛷᛲᲈᛲ r10 = ᛳᲁᛴ.ᛶᛴᛵᲁ(context, list);
                    List list2 = (List) r10.ᲈᛵᲇᛶ;
                    boolean z = r10.ᛶᛴᛵᲁ;
                    if (!z) {
                        ᛳᛳᛶ[] r11 = (ᛳᛳᛶ[]) list2.get(0);
                        if (r11 == null || r11.length == 0) {
                            i2 = 1;
                        } else {
                            int length = r11.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length) {
                                    i2 = 0;
                                    break;
                                }
                                int i4 = r11[i3].ᛴᛱᛲᛵ;
                                if (i4 != 0) {
                                    if (i4 >= 0) {
                                        i2 = i4;
                                        break;
                                    }
                                    i2 = -3;
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else {
                        if (!z) {
                            i2 = -3;
                            break;
                        }
                        i2 = -2;
                    }
                    if (i2 != 0) {
                        r8 = new ᛸᛶᲈᛲ(i2);
                    } else {
                        if (list2.size() > 1) {
                            ᛲᛸᛲᲈ r12 = ᛲᲁᛸ.ᛶᛴᛵᲁ;
                            ᛱᛵᲀᛸ.ᲀᛵᛵᲁ("TypefaceCompat.createFromFontInfoWithFallback");
                            try {
                                typeface = ᛲᲁᛸ.ᛶᛴᛵᲁ.ᛶᛲᲁᲀ(context, list2, i);
                                Trace.endSection();
                            } finally {
                                Trace.endSection();
                            }
                        } else {
                            typeface = ᛲᲁᛸ.ᛶᛴᛵᲁ(context, (ᛳᛳᛶ[]) list2.get(0), i);
                        }
                        if (typeface != null) {
                            r0.ᲇᛲᛲᛳ(str, typeface);
                            r8 = new ᛸᛶᲈᛲ(typeface);
                        } else {
                            r8 = new ᛸᛶᲈᛲ(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    r8 = new ᛸᛶᲈᛲ(-1);
                }
            }
            return r8;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
