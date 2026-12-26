package yyds;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛴᛱᲀ {
    public static volatile boolean ᛴᛱᛲᛵ = true;
    public static ᲁᛴᛱᛵ ᲇᛲᛲᛳ;
    public static final ᲁᛴᛱᛵ ᲈᛵᲇᛶ;
    public static final ᛵᲇᛵᛷ ᛶᛴᛵᲁ = new ᛵᲇᛵᛷ();
    public static final ᛵᛲᲁᲈ ᛸᛲᛵᲁ = new ᛵᛲᲁᲈ(2);
    public static final ᛵᛲᲁᲈ ᲇᛸᛵᛶ = new ᛵᛲᲁᲈ(3);

    static {
        Object obj = null;
        ᲈᛵᲇᛶ = new ᲁᛴᛱᛵ(obj, obj, obj);
    }

    public static void ᛱᛸᛷᛸ(int i, ᛳᛶᛳᛶ r7, ᛷᛶᲈᛲ r8) {
        float f = r8.ᛸᛲᛱᲀ;
        ᲀᲁᛷᲁ r1 = r8.ᲁᛱᲀᲈ;
        int i2 = r1.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ();
        ᲀᲁᛷᲁ r3 = r8.ᛵᛱᛲᛴ;
        int i3 = r3.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ();
        int i4 = r1.ᛸᛲᛵᲁ() + i2;
        int i5 = i3 - r3.ᛸᛲᛵᲁ();
        if (i2 == i3) {
            f = 0.5f;
        } else {
            i2 = i4;
            i3 = i5;
        }
        int i6 = r8.ᛸᛳᛱᛷ();
        int i7 = (i3 - i2) - i6;
        if (i2 > i3) {
            i7 = (i2 - i3) - i6;
        }
        int i8 = (int) (i7 > 0 ? (f * i7) + 0.5f : f * i7);
        int i9 = i2 + i8;
        int i10 = i9 + i6;
        if (i2 > i3) {
            i9 = i2 - i8;
            i10 = i9 - i6;
        }
        r8.ᛶᲈᛸ(i9, i10);
        ᲁᛱᲀᲈ(i + 1, r7, r8);
    }

    public static final void ᛲᛲᛸᲈ(ᛱᛲᛲᛱ r3, int i) {
        if (r3.ᲈᛵᲇᛶ == 0 || !(r3.ᲈᛵᲇᛶ(0) == i || r3.ᲈᛵᲇᛶ(r3.ᲈᛵᲇᛶ - 1) == i)) {
            int i2 = r3.ᲈᛵᲇᛶ;
            r3.ᛶᛴᛵᲁ(i);
            while (i2 > 0) {
                int i3 = ((i2 + 1) >>> 1) - 1;
                int i4 = r3.ᲈᛵᲇᛶ(i3);
                if (i <= i4) {
                    break;
                }
                r3.ᛸᛲᛵᲁ(i2, i4);
                i2 = i3;
            }
            r3.ᛸᛲᛵᲁ(i2, i);
        }
    }

    public static final ᛴᛵᛳᛷ ᛲᛴᲁᛷ(ᛴᛵᛳᛷ r8) {
        boolean z = r8.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ;
        if (z) {
            if (!z) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitChildren called on an unattached node");
            }
            ᛵᲈᛴᛳ r0 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
            ᲁᛱᛵᲁ r9 = r8.ᛴᛱᛲᛵ;
            ᲁᛱᛵᲁ r3 = r9.ᛷᲈᛸᲀ;
            if (r3 == null) {
                ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r0, r9);
            } else {
                r0.ᲈᛵᲇᛶ(r3);
            }
            while (true) {
                int i = r0.ᲁᲈᲁᛶ;
                if (i == 0) {
                    break;
                }
                ᲁᛱᛵᲁ r10 = (ᲁᛱᛵᲁ) r0.ᛷᲈᛸᲀ(i - 1);
                if ((r10.ᛸᛳᛱᛷ & 1024) == 0) {
                    ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r0, r10);
                } else {
                    while (r10 != null) {
                        if ((r10.ᲁᲈᲁᛶ & 1024) != 0) {
                            ᛵᲈᛴᛳ r4 = null;
                            while (r10 != null) {
                                if (r10 instanceof ᛴᛵᛳᛷ) {
                                    ᛴᛵᛳᛷ r11 = (ᛴᛵᛳᛷ) r10;
                                    if (r11.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                                        int iOrdinal = r11.ᛷᛵᲈᛱ().ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return r11;
                                        }
                                        if (iOrdinal != 3) {
                                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                                            return null;
                                        }
                                    }
                                } else if ((r10.ᲁᲈᲁᛶ & 1024) != 0 && (r10 instanceof ᛵᛶᛴ)) {
                                    int i2 = 0;
                                    for (ᲁᛱᛵᲁ r5 = ((ᛵᛶᛴ) r10).ᛵᲇᛴᲇ; r5 != null; r5 = r5.ᛷᲈᛸᲀ) {
                                        if ((r5.ᲁᲈᲁᛶ & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                r10 = r5;
                                            } else {
                                                if (r4 == null) {
                                                    r4 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                }
                                                if (r10 != null) {
                                                    r4.ᲈᛵᲇᛶ(r10);
                                                    r10 = null;
                                                }
                                                r4.ᲈᛵᲇᛶ(r5);
                                            }
                                        }
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                r10 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r4);
                            }
                            break;
                        }
                        r10 = r10.ᛷᲈᛸᲀ;
                    }
                }
            }
        }
        return null;
    }

    public static final ᛶᲁᛵᛸ ᛲᲀᛳᛶ(ᛶᲁᛵᛸ r1, float f) {
        return r1.ᲇᛲᛲᛳ(new ᲁᛲᲇᲈ(f, f, f, f));
    }

    /* JADX WARN: Code duplicated, block: B:77:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x0107  */
    /* JADX WARN: Code duplicated, block: B:86:0x010d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0112  */
    public static final ᛵᛶᲀᛶ ᛳᲈᲁᛲ(ᛵᛶᲀᛶ r27, ᲀᲈᲈᲁ r28) {
        long j;
        ᲀᛴᛱᲈ r6;
        int i;
        int i2;
        ᲁᛴᲀᛲ r2;
        ᛳᛸᛶᛶ r3 = r27.ᛶᛴᛵᲁ;
        ᛳᛳᛶᛸ r4 = ᲀᲇᛳᲀ.ᛸᛲᛵᲁ;
        ᛳᛳᛶᛸ r5 = r3.ᛶᛴᛵᲁ;
        if (r5.equals(ᛴᛳᛳᛵ.ᛵᛷᛶ)) {
            r5 = ᲀᲇᛳᲀ.ᛸᛲᛵᲁ;
        }
        ᛳᛳᛶᛸ r7 = r5;
        long j2 = r3.ᲈᛵᲇᛶ;
        ᛲᛴᲈᛶ[] r8 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
        if ((j2 & 1095216660480L) == 0) {
            j2 = ᲀᲇᛳᲀ.ᛶᛴᛵᲁ;
        }
        long j3 = j2;
        ᛷᛲᲀᛸ r9 = r3.ᲇᛲᛲᛳ;
        if (r9 == null) {
            r9 = ᛷᛲᲀᛸ.ᲁᲈᲁᛶ;
        }
        ᛷᛲᲀᛸ r10 = r9;
        ᲇᛶᛶᛳ r11 = r3.ᛸᛲᛵᲁ;
        ᲇᛶᛶᛳ r12 = new ᲇᛶᛶᛳ(r11 != null ? r11.ᛶᛴᛵᲁ : 0);
        ᛸᛷᛱᛲ r13 = r3.ᲇᛸᛵᛶ;
        ᛸᛷᛱᛲ r14 = new ᛸᛷᛱᛲ(r13 != null ? r13.ᛶᛴᛵᲁ : 65535);
        ᛸᛵᛶᛳ r15 = r3.ᛴᛱᛲᛵ;
        if (r15 == null) {
            r15 = ᛸᛵᛶᛳ.ᛶᛴᛵᲁ;
        }
        ᛸᛵᛶᛳ r16 = r15;
        String str = r3.ᛲᛲᛸᲈ;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j4 = r3.ᲁᲈᲁᛶ;
        if ((j4 & 1095216660480L) == 0) {
            j4 = ᲀᲇᛳᲀ.ᲈᛵᲇᛶ;
        }
        long j5 = j4;
        ᛱᲇᲇᲁ r17 = r3.ᛸᛳᛱᛷ;
        float f = r17 != null ? r17.ᛶᛴᛵᲁ : 0.0f;
        ᛱᲇᲇᲁ r18 = new ᛱᲇᲇᲁ(Float.isNaN(f) ? 0.0f : f);
        ᲁᛳᛱ r19 = r3.ᲀᛵᛵᲁ;
        if (r19 == null) {
            r19 = ᲁᛳᛱ.ᲇᛲᛲᛳ;
        }
        ᲁᛳᛱ r110 = r19;
        ᲁᛵᛵᲇ r20 = r3.ᛷᲈᛸᲀ;
        if (r20 == null) {
            ᲁᛵᛵᲇ r21 = ᲁᛵᛵᲇ.ᲁᲈᲁᛶ;
            r20 = ᛶᛱᛱᛸ.ᲁᲈᛳᛸ();
        }
        ᲁᛵᛵᲇ r111 = r20;
        long j6 = r3.ᲁᲈᛳᛸ;
        if (j6 == 16) {
            j6 = ᲀᲇᛳᲀ.ᲇᛲᛲᛳ;
        }
        long j7 = j6;
        ᛳᛲᛶᲈ r22 = r3.ᛶᛲᲁᲀ;
        if (r22 == null) {
            r22 = ᛳᛲᛶᲈ.ᲈᛵᲇᛶ;
        }
        ᛳᛲᛶᲈ r23 = r22;
        ᲈᲁᛴᛱ r24 = r3.ᲁᛱᲇᛳ;
        if (r24 == null) {
            r24 = ᲈᲁᛴᛱ.ᛸᛲᛵᲁ;
        }
        ᲈᲁᛴᛱ r25 = r24;
        ᛸᲁᛴᛵ r26 = r3.ᛲᛴᲁᛷ;
        if (r26 == null) {
            r26 = ᛷᲈᛵᛶ.ᲁᲈᛳᛸ;
        }
        ᛳᛸᛶᛶ r29 = new ᛳᛸᛶᛶ(r7, j3, r10, r12, r14, r16, str2, j5, r18, r110, r111, j7, r23, r25, r26);
        ᛸᛱᛲᛴ r30 = r27.ᲈᛵᲇᛶ;
        int i3 = ᛷᛱᲁᛱ.ᲈᛵᲇᛶ;
        int i4 = r30.ᛶᛴᛵᲁ;
        int i5 = 5;
        if (i4 == 0) {
            i4 = 5;
        }
        int i6 = r30.ᲈᛵᲇᛶ;
        if (i6 != 3) {
            if (i6 == 0) {
                int iOrdinal = r28.ordinal();
                if (iOrdinal == 0) {
                    i6 = 1;
                } else {
                    if (iOrdinal != 1) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return null;
                    }
                    i5 = 2;
                }
            }
            j = r30.ᲇᛲᛲᛳ;
            if ((j & 1095216660480L) == 0) {
                j = ᛷᛱᲁᛱ.ᛶᛴᛵᲁ;
            }
            r6 = r30.ᛸᛲᛵᲁ;
            if (r6 == null) {
                r6 = ᲀᛴᛱᲈ.ᲇᛲᛲᛳ;
            }
            ᛱᛴᛲᛷ r112 = r30.ᲇᛸᛵᛶ;
            ᛷᛵᛱᲀ r113 = r30.ᛴᛱᛲᛵ;
            i = r30.ᛲᛲᛸᲈ;
            if (i == 0) {
                i = ᲀᲀᛸᛶ.ᲈᛵᲇᛶ;
            }
            i2 = r30.ᲁᲈᲁᛶ;
            if (i2 == 0) {
                i2 = 1;
            }
            r2 = r30.ᛸᛳᛱᛷ;
            if (r2 == null) {
                r2 = ᲁᛴᲀᛲ.ᲇᛲᛲᛳ;
            }
            return new ᛵᛶᲀᛶ(r29, new ᛸᛱᛲᛴ(i4, i6, j, r6, r112, r113, i, i2, r2), r27.ᲇᛲᛲᛳ);
        }
        int iOrdinal2 = r28.ordinal();
        if (iOrdinal2 == 0) {
            i5 = 4;
        } else if (iOrdinal2 != 1) {
            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
            return null;
        }
        i6 = i5;
        j = r30.ᲇᛲᛲᛳ;
        if ((j & 1095216660480L) == 0) {
            j = ᛷᛱᲁᛱ.ᛶᛴᛵᲁ;
        }
        r6 = r30.ᛸᛲᛵᲁ;
        if (r6 == null) {
            r6 = ᲀᛴᛱᲈ.ᲇᛲᛲᛳ;
        }
        ᛱᛴᛲᛷ r114 = r30.ᲇᛸᛵᛶ;
        ᛷᛵᛱᲀ r115 = r30.ᛴᛱᛲᛵ;
        i = r30.ᛲᛲᛸᲈ;
        if (i == 0) {
            i = ᲀᲀᛸᛶ.ᲈᛵᲇᛶ;
        }
        i2 = r30.ᲁᲈᲁᛶ;
        if (i2 == 0) {
            i2 = 1;
        }
        r2 = r30.ᛸᛳᛱᛷ;
        if (r2 == null) {
            r2 = ᲁᛴᲀᛲ.ᲇᛲᛲᛳ;
        }
        return new ᛵᛶᲀᛶ(r29, new ᛸᛱᛲᛴ(i4, i6, j, r6, r114, r115, i, i2, r2), r27.ᲇᛲᛲᛳ);
    }

    public static final long ᛴᛱᛲᛵ(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static Object ᛵᛱᛲᛴ(ᛶᲀᲇᲁ r2, Object obj, ᛲᛲᛷ r4) {
        ᲁᲇᛷᛱ r0 = r4.ᛶᛴᛵᲁ();
        Object obj2 = r0 == ᛲᛲᲈᛶ.ᛴᛱᛲᛵ ? new ᲈᲁᛸᛴ(r4) : new ᛴᛳᛳᛶ(r4, r0);
        ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, r2);
        return r2.ᛴᛱᛲᛵ(obj, obj2);
    }

    public static Drawable ᛵᛷᛶ(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (ᛴᛱᛲᛵ) {
                return ᛶᛱᛳᛸ(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return context2.getDrawable(i);
        } catch (NoClassDefFoundError unused2) {
            ᛴᛱᛲᛵ = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = ᛸᲈᲁᛷ.ᛶᛴᛵᲁ;
        return resources.getDrawable(i, theme);
    }

    public static final BlendMode ᛵᛸᛵᛴ(int i) {
        if (i == 0) {
            return BlendMode.CLEAR;
        }
        if (i == 1) {
            return BlendMode.SRC;
        }
        if (i == 2) {
            return BlendMode.DST;
        }
        if (i == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i == 4) {
            return BlendMode.DST_OVER;
        }
        if (i == 5) {
            return BlendMode.SRC_IN;
        }
        if (i == 6) {
            return BlendMode.DST_IN;
        }
        if (i == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i == 8) {
            return BlendMode.DST_OUT;
        }
        if (i == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i == 11) {
            return BlendMode.XOR;
        }
        if (i == 12) {
            return BlendMode.PLUS;
        }
        if (i == 13) {
            return BlendMode.MODULATE;
        }
        if (i == 14) {
            return BlendMode.SCREEN;
        }
        if (i == 15) {
            return BlendMode.OVERLAY;
        }
        if (i == 16) {
            return BlendMode.DARKEN;
        }
        if (i == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i == 25) {
            return BlendMode.HUE;
        }
        if (i == 26) {
            return BlendMode.SATURATION;
        }
        if (i == 27) {
            return BlendMode.COLOR;
        }
        return i == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static float ᛵᲇᛴᲇ(float f, float f2, float f3, int i) {
        float f4 = ((f / 60.0f) + i) % 6.0f;
        return f3 - (Math.max(0.0f, Math.min(f4, Math.min(4.0f - f4, 1.0f))) * (f2 * f3));
    }

    public static Drawable ᛶᛱᛳᛸ(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            ᲁᲈᲈᲈ r0 = new ᲁᲈᲈᲈ(context);
            r0.ᲈᛵᲇᛶ = theme;
            Configuration configuration = theme.getResources().getConfiguration();
            if (r0.ᲇᛸᛵᛶ != null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("getResources() or getAssets() has already been called");
            } else if (r0.ᛸᛲᛵᲁ == null) {
                r0.ᛸᛲᛵᲁ = new Configuration(configuration);
            } else {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Override configuration has already been set");
            }
            context = r0;
        }
        return ᛶᛵᲈ.ᲁᛱᲇᛳ(context, i);
    }

    public static final ᲀᛸᛱᲇ ᛶᛲᲁᲀ(ᛴᛵᛳᛷ r4) {
        ᛴᛶᛴᲀ r0;
        if (r4.ᲁᛵᲀᛵ && (r0 = r4.ᛶᛲᲁᲀ) != null) {
            ᲇᲁᛴᛷ r1 = ᛳᛱᛶᛸ.ᛶᛲᲁᲀ(r0);
            if (!r1.ᛱᛸᛷᛸ()) {
                r1 = null;
            }
            if (r1 != null) {
                ᲀᛸᛱᲇ r2 = r4.ᛲᛶᲀᲀ().ᲁᲈᛳᛸ;
                return r2 != ᛴᛶᛲᲀ.ᲁᛱᲇᛳ ? r2.ᛸᛲᛵᲁ(r1.ᲈᛴᛱᲇ(ᛴᛵᲈᛷ.ᲁᛱᲇᛳ(r4), 0L)) : r1.ᲇᲈᛷᲈ(ᛴᛵᲈᛷ.ᲁᛱᲇᛳ(r4), false);
            }
        }
        return ᲀᛸᛱᲇ.ᲇᛸᛵᛶ;
    }

    public static final int ᛶᛲᲈᲈ(float f, float[] fArr, int i) {
        float f2 = f >= 0.0f ? f : 0.0f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (Math.abs(f2 - f) > 1.05E-6f) {
            f2 = Float.NaN;
        }
        fArr[i] = f2;
        return !Float.isNaN(f2) ? 1 : 0;
    }

    public static final void ᛶᛴᛵᲁ(ᲀᛳᛶᲁ r29, ᲀᛸᲁᛱ r30, ᛶᲁᛵᛸ r31, ᲁᛲᲁᲁ r32, ᛶᛱᛳᛵ r33, ᛶᲀᲇᲁ r34, ᲁᛷᛷᛴ r35, ᛶᲁᲀᲁ r36, int i) {
        int i2;
        ᛱᛲᛵᛶ r15;
        ᛱᛲᛵᛶ r4;
        ᛱᛲᛵᛶ r1;
        ᛱᛲᛵᛶ r5;
        boolean z;
        ᛱᛲᛵᛶ r2;
        ᛱᛲᛵᛶ r6;
        ᲁᛲᲁᲁ r24;
        ᛶᛱᛳᛵ r25;
        ᲀᛳᛶᲁ r21;
        boolean z2;
        ᛳᛷᲀᛴ r9 = r29.ᛸᛲᛵᲁ;
        r36.ᲇᛳᛸᛱ(1912839215);
        if ((i & 6) == 0) {
            i2 = (r36.ᛴᛱᛲᛵ(r29) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= r36.ᲁᲈᲁᛶ(r30) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= r36.ᛴᛱᛲᛵ(r31) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= r36.ᛴᛱᛲᛵ(r32) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= r36.ᛴᛱᛲᛵ(r33) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= r36.ᲁᲈᲁᛶ(r34) ? 131072 : 65536;
        }
        int i3 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i3 |= r36.ᲁᲈᲁᛶ(r35) ? 8388608 : 4194304;
        }
        if (!r36.ᛶᛵ(i3 & 1, (4793491 & i3) != 4793490)) {
            r36.ᛶᛱᛸᛲ();
        } else if (((Boolean) r30.ᲁᲈᲁᛶ(r9.getValue())).booleanValue() || ((Boolean) r30.ᲁᲈᲁᛶ(r29.ᲇᛲᛲᛳ())).booleanValue() || r29.ᛲᛲᛸᲈ() || r29.ᛸᛲᛵᲁ()) {
            r36.ᛷᲀᛸᛶ(-232386135);
            int i4 = i3 & 14;
            int i5 = i4 | 48;
            int i6 = i5 & 14;
            boolean z3 = ((i6 ^ 6) > 4 && r36.ᛴᛱᛲᛵ(r29)) || (i5 & 6) == 4;
            Object obj = r36.ᛶᛲᲈᲈ();
            Object obj2 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (z3 || obj == obj2) {
                obj = r29.ᲇᛲᛲᛳ();
                r36.ᲇᛴᲈᲈ(obj);
            }
            if (r29.ᛲᛲᛸᲈ()) {
                obj = r29.ᲇᛲᛲᛳ();
            }
            r36.ᛷᲀᛸᛶ(1844425648);
            ᲀᛱᲇᲇ r14 = ᛶᲈᛸ(r29, r30, obj, r36);
            r36.ᲇᲈᛱᛵ(false);
            Object value = r9.getValue();
            r36.ᛷᲀᛸᛶ(1844425648);
            ᲀᛱᲇᲇ r10 = ᛶᲈᛸ(r29, r30, value, r36);
            r36.ᲇᲈᛱᛵ(false);
            int i7 = i6 | 3072;
            int i8 = (i7 & 14) ^ 6;
            boolean z4 = (i8 > 4 && r36.ᛴᛱᛲᛵ(r29)) || (i7 & 6) == 4;
            Object obj3 = r36.ᛶᛲᲈᲈ();
            if (z4 || obj3 == obj2) {
                obj3 = new ᲀᛳᛶᲁ(new ᛱᲀᛳᛱ(r14), r29, r29.ᲇᛲᛲᛳ.concat(" > EnterExitTransition"));
                r36.ᲇᛴᲈᲈ(obj3);
            }
            ᲀᛳᛶᲁ r8 = (ᲀᛳᛶᲁ) obj3;
            boolean z5 = ((i8 > 4 && r36.ᛴᛱᛲᛵ(r29)) || (i7 & 6) == 4) | r36.ᛴᛱᛲᛵ(r8);
            Object obj4 = r36.ᛶᛲᲈᲈ();
            if (z5 || obj4 == obj2) {
                obj4 = new ᛲᛳᛱ((Object) r29, (Object) r8, (byte) 9);
                r36.ᲇᛴᲈᲈ(obj4);
            }
            ᛱᛵᲀᛸ.ᲈᛵᲇᛶ(r8, (ᲀᛸᲁᛱ) obj4, r36);
            if (r29.ᛲᛲᛸᲈ()) {
                r8.ᲀᛵᛵᲁ(r14, r10);
            } else {
                r8.ᛷᲈᛸᲀ(r10);
                r8.ᛷᲈᛸᲀ.setValue(Boolean.FALSE);
            }
            ᲀᛶᛵᲈ r3 = ᛳᛷᛲᲇ.ᛶᛴᛵᲁ;
            boolean z6 = r36.ᛴᛱᛲᛵ(r8);
            Object obj5 = r36.ᛶᛲᲈᲈ();
            if (z6 || obj5 == obj2) {
                obj5 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(r32);
                r36.ᲇᛴᲈᲈ(obj5);
            }
            ᛶᛴᛶᛵ r11 = (ᛶᛴᛶᛵ) obj5;
            Object obj6 = r8.ᲇᛲᛲᛳ();
            ᛳᛷᲀᛴ r12 = r8.ᛸᛲᛵᲁ;
            Object value2 = r12.getValue();
            ᲀᛱᲇᲇ r16 = ᲀᛱᲇᲇ.ᛲᛲᛸᲈ;
            if (obj6 == value2 && r8.ᲇᛲᛲᛳ() == r16) {
                if (r8.ᛲᛲᛸᲈ()) {
                    r11.setValue(r32);
                } else {
                    r11.setValue(ᲁᛲᲁᲁ.ᲈᛵᲇᛶ);
                }
            } else if (r12.getValue() == r16) {
                r11.setValue(((ᲁᛲᲁᲁ) r11.getValue()).ᛶᛴᛵᲁ(r32));
            }
            ᲁᛲᲁᲁ r7 = (ᲁᛲᲁᲁ) r11.getValue();
            boolean z7 = r36.ᛴᛱᛲᛵ(r8);
            Object obj7 = r36.ᛶᛲᲈᲈ();
            if (z7 || obj7 == obj2) {
                obj7 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(r33);
                r36.ᲇᛴᲈᲈ(obj7);
            }
            ᛶᛴᛶᛵ r13 = (ᛶᛴᛶᛵ) obj7;
            if (r8.ᲇᛲᛲᛳ() == r12.getValue() && r8.ᲇᛲᛲᛳ() == r16) {
                if (r8.ᛲᛲᛸᲈ()) {
                    r13.setValue(r33);
                } else {
                    r13.setValue(ᛶᛱᛳᛵ.ᲈᛵᲇᛶ);
                }
            } else if (r12.getValue() != r16) {
                r13.setValue(((ᛶᛱᛳᛵ) r13.getValue()).ᛶᛴᛵᲁ(r33));
            }
            ᛶᛱᛳᛵ r17 = (ᛶᛱᛳᛵ) r13.getValue();
            Object obj8 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(r34, r36);
            Object obj9 = r34.ᛴᛱᛲᛵ(r8.ᲇᛲᛲᛳ(), r12.getValue());
            boolean z8 = r36.ᛴᛱᛲᛵ(r8) | r36.ᛴᛱᛲᛵ(obj8);
            Object obj10 = r36.ᛶᛲᲈᲈ();
            ᛲᛲᛷ r18 = null;
            if (z8 || obj10 == obj2) {
                obj10 = new ᲇᛱᲈᛵ(r8, obj8, r18, (byte) 1);
                r36.ᲇᛴᲈᲈ(obj10);
            }
            Object obj11 = (ᛶᲀᲇᲁ) obj10;
            Object obj12 = r36.ᛶᛲᲈᲈ();
            if (obj12 == obj2) {
                obj12 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(obj9);
                r36.ᲇᛴᲈᲈ(obj12);
            }
            ᛶᛴᛶᛵ r19 = (ᛶᛴᛶᛵ) obj12;
            boolean z9 = r36.ᲁᲈᲁᛶ(obj11);
            Object obj13 = r36.ᛶᛲᲈᲈ();
            if (z9 || obj13 == obj2) {
                obj13 = new ᲇᛱᲈᛵ(obj11, r19, r18, (byte) 16);
                r36.ᲇᛴᲈᲈ(obj13);
            }
            ᛱᛵᲀᛸ.ᛸᛲᛵᲁ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, (ᛶᲀᲇᲁ) obj13, r36);
            Object obj14 = r8.ᲇᛲᛲᛳ();
            ᲀᛱᲇᲇ r110 = ᲀᛱᲇᲇ.ᲁᲈᲁᛶ;
            if (obj14 == r110 && r12.getValue() == r110 && ((Boolean) r19.getValue()).booleanValue()) {
                r36.ᛷᲀᛸᛶ(-229368781);
                z2 = false;
                r36.ᲇᲈᛱᛵ(false);
            } else {
                r36.ᛷᲀᛸᛶ(-230699766);
                boolean z10 = i4 == 4;
                Object obj15 = r36.ᛶᛲᲈᲈ();
                if (z10 || obj15 == obj2) {
                    obj15 = new ᛲᛱᛴᛶ();
                    r36.ᲇᛴᲈᲈ(obj15);
                }
                ᛲᛱᛴᛶ r111 = (ᛲᛱᛴᛶ) obj15;
                ᲀᛶᛵᲈ r20 = ᛱᲈᛳᛲ.ᲀᛵᛵᲁ;
                Object obj16 = r36.ᛶᛲᲈᲈ();
                if (obj16 == obj2) {
                    obj16 = ᛸᛴᲁᛱ.ᲀᛵᛵᲁ;
                    r36.ᲇᛴᲈᲈ(obj16);
                }
                ᛷᛲᲁᛶ r112 = (ᛷᛲᲁᛶ) obj16;
                r36.ᛷᲀᛸᛶ(-167964673);
                r36.ᲇᲈᛱᛵ(false);
                r36.ᛷᲀᛸᛶ(-167961890);
                r36.ᲇᲈᛱᛵ(false);
                ᲇᛱᛶᛸ r113 = r7.ᛶᛴᛵᲁ;
                ᲇᛱᛶᛸ r114 = r17.ᛶᛴᛵᲁ;
                ᛴᛳᛲᲈ r115 = r113.ᲈᛵᲇᛶ;
                ᛱᛲᛱᛷ r22 = r113.ᲇᛲᛲᛳ;
                boolean z11 = (r115 == null && r114.ᲈᛵᲇᛶ == null) ? false : true;
                boolean z12 = (r22 == null && r114.ᲇᛲᛲᛳ == null) ? false : true;
                if (z11) {
                    r36.ᛷᲀᛸᛶ(-911488127);
                    Object obj17 = r36.ᛶᛲᲈᲈ();
                    if (obj17 == obj2) {
                        obj17 = "Built-in slide";
                        r36.ᲇᛴᲈᲈ("Built-in slide");
                    }
                    r15 = ᛱᲈᛳᛲ.ᛲᛲᛸᲈ(r8, r20, (String) obj17, r36);
                    r36.ᲇᲈᛱᛵ(false);
                } else {
                    r36.ᛷᲀᛸᛶ(-911382324);
                    r36.ᲇᲈᛱᛵ(false);
                    r15 = null;
                }
                if (z12 != 0) {
                    r36.ᛷᲀᛸᛶ(-911290533);
                    ᲀᛶᛵᲈ r23 = ᛱᲈᛳᛲ.ᛷᲈᛸᲀ;
                    Object obj18 = r36.ᛶᛲᲈᲈ();
                    if (obj18 == obj2) {
                        obj18 = "Built-in shrink/expand";
                        r36.ᲇᛴᲈᲈ("Built-in shrink/expand");
                    }
                    r4 = ᛱᲈᛳᛲ.ᛲᛲᛸᲈ(r8, r23, (String) obj18, r36);
                    r36.ᲇᲈᛱᛵ(false);
                } else {
                    r36.ᛷᲀᛸᛶ(-911179709);
                    r36.ᲇᲈᛱᛵ(false);
                    r4 = null;
                }
                if (z12 != 0) {
                    r36.ᛷᲀᛸᛶ(-911106083);
                    Object obj19 = r36.ᛶᛲᲈᲈ();
                    if (obj19 == obj2) {
                        obj19 = "Built-in InterruptionHandlingOffset";
                        r36.ᲇᛴᲈᲈ("Built-in InterruptionHandlingOffset");
                    }
                    r1 = ᛱᲈᛳᛲ.ᛲᛲᛸᲈ(r8, r20, (String) obj19, r36);
                    r36.ᲇᲈᛱᛵ(false);
                } else {
                    r36.ᛷᲀᛸᛶ(-910935677);
                    r36.ᲇᲈᛱᛵ(false);
                    r1 = null;
                }
                boolean z13 = !z12;
                float[] fArr = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                ᛱᛲᛵᛶ r116 = r1;
                r36.ᛷᲀᛸᛶ(-910130296);
                r36.ᲇᲈᛱᛵ(false);
                ᲀᛶᛵᲈ r26 = ᛱᲈᛳᛲ.ᛸᛲᛵᲁ;
                ᛱᛲᛵᛶ r117 = r4;
                boolean z14 = (r113.ᛶᛴᛵᲁ == null && r114.ᛶᛴᛵᲁ == null) ? false : true;
                boolean z15 = (r113.ᛸᛲᛵᲁ == null && r114.ᛸᛲᛵᲁ == null) ? false : true;
                if (z14) {
                    r36.ᛷᲀᛸᛶ(-703879421);
                    Object obj20 = r36.ᛶᛲᲈᲈ();
                    if (obj20 == obj2) {
                        obj20 = "Built-in alpha";
                        r36.ᲇᛴᲈᲈ("Built-in alpha");
                    }
                    r5 = ᛱᲈᛳᛲ.ᛲᛲᛸᲈ(r8, r26, (String) obj20, r36);
                    r36.ᲇᲈᛱᛵ(false);
                } else {
                    r36.ᛷᲀᛸᛶ(-703709976);
                    r36.ᲇᲈᛱᛵ(false);
                    r5 = null;
                }
                if (z15) {
                    r36.ᛷᲀᛸᛶ(-703642333);
                    Object obj21 = r36.ᛶᛲᲈᲈ();
                    if (obj21 == obj2) {
                        obj21 = "Built-in scale";
                        r36.ᲇᛴᲈᲈ("Built-in scale");
                    }
                    r2 = ᛱᲈᛳᛲ.ᛲᛲᛸᲈ(r8, r26, (String) obj21, r36);
                    z = false;
                    r36.ᲇᲈᛱᛵ(false);
                } else {
                    z = false;
                    r36.ᛷᲀᛸᛶ(-703472888);
                    r36.ᲇᲈᛱᛵ(false);
                    r2 = null;
                }
                if (z15) {
                    r36.ᛷᲀᛸᛶ(-703395232);
                    r6 = ᛱᲈᛳᛲ.ᛲᛲᛸᲈ(r8, ᛳᛷᛲᲇ.ᛶᛴᛵᲁ, "TransformOriginInterruptionHandling", r36);
                    r36.ᲇᲈᛱᛵ(z);
                } else {
                    r36.ᛷᲀᛸᛶ(-703222904);
                    r36.ᲇᲈᛱᛵ(z);
                    r6 = null;
                }
                boolean z16 = r36.ᲁᲈᲁᛶ(r5) | r36.ᛴᛱᛲᛵ(r7) | r36.ᛴᛱᛲᛵ(r17) | r36.ᲁᲈᲁᛶ(r2) | r36.ᛴᛱᛲᛵ(r8) | r36.ᲁᲈᲁᛶ(r6);
                Object obj22 = r36.ᛶᛲᲈᲈ();
                if (z16 || obj22 == obj2) {
                    r24 = r7;
                    r25 = r17;
                    obj22 = new ᛵᛳᛴᲈ(r5, r2, r8, r24, r25, r6);
                    r21 = r8;
                    r36.ᲇᛴᲈᲈ(obj22);
                } else {
                    r24 = r7;
                    r21 = r8;
                    r25 = r17;
                }
                ᛵᛳᛴᲈ r28 = (ᛵᛳᛴᲈ) obj22;
                boolean z17 = r36.ᛲᛲᛸᲈ(z13) | r36.ᛴᛱᛲᛵ(r112);
                Object obj23 = r36.ᛶᛲᲈᲈ();
                if (z17 || obj23 == obj2) {
                    obj23 = new ᲇᛴᛷᲇ(z13, r112);
                    r36.ᲇᛴᲈᲈ(obj23);
                }
                ᲇᛲᲁᛸ r27 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
                ᛶᲁᛵᛸ r37 = ᛶᛵᲈ.ᲇᲈᛱᛵ(r27, (ᲀᛸᲁᛱ) obj23).ᲇᛲᛲᛳ(new ᛵᛸᛷᛴ(r21, r117, r116, r15, r24, r25, r112, r28)).ᲇᛲᛲᛳ(r27);
                r36.ᛷᲀᛸᛶ(-7404393);
                r36.ᲇᲈᛱᛵ(false);
                ᛶᲁᛵᛸ r38 = r31.ᲇᛲᛲᛳ(r37.ᲇᛲᛲᛳ(r27));
                Object obj24 = r36.ᛶᛲᲈᲈ();
                if (obj24 == obj2) {
                    obj24 = new ᲀᲈᛳᛴ(r111);
                    r36.ᲇᛴᲈᲈ(obj24);
                }
                ᲀᲈᛳᛴ r39 = (ᲀᲈᛳᛴ) obj24;
                int iHashCode = Long.hashCode(r36.ᛶᛷᛷᛶ);
                ᲁᲁᛶ r40 = r36.ᲁᲈᛳᛸ();
                ᛶᲁᛵᛸ r41 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r36, r38);
                ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
                ᛷᛲᲁᛶ r42 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
                r36.ᛷᲇᛲᛷ();
                if (r36.ᛸᛲᲁᲀ) {
                    r36.ᛷᲈᛸᲀ(r42);
                } else {
                    r36.ᛳᛵᲀᛶ();
                }
                ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r39, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r36);
                ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r40, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r36);
                Object objValueOf = Integer.valueOf(iHashCode);
                ᛶᲀᲇᲁ r43 = ᛲᛵᛶᲇ.ᛴᛱᛲᛵ;
                if (r36.ᛸᛲᲁᲀ) {
                    r36.ᲈᛵᲇᛶ(objValueOf, r43);
                }
                ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r36, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
                ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r41, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r36);
                r35.ᲇᛸᛵᛶ(r111, r36, Integer.valueOf((i3 >> 18) & 112));
                r36.ᲇᲈᛱᛵ(true);
                z2 = false;
                r36.ᲇᲈᛱᛵ(false);
            }
            r36.ᲇᲈᛱᛵ(z2);
        } else {
            r36.ᛷᲀᛸᛶ(-229362829);
            r36.ᲇᲈᛱᛵ(false);
        }
        ᛸᛳᲇᲇ r44 = r36.ᛸᛳᛶᲁ();
        if (r44 != null) {
            r44.ᛸᛲᛵᲁ = new ᛳᲈᲀ(r29, r30, r31, r32, r33, r34, r35, i);
        }
    }

    public static final ᲀᛱᲇᲇ ᛶᲈᛸ(ᲀᛳᛶᲁ r6, ᲀᛸᲁᛱ r7, Object obj, ᛶᲁᲀᲁ r9) {
        r9.ᛸᛲᲁᲀ(-422486745, 0, r6, null);
        boolean z = r6.ᛲᛲᛸᲈ();
        ᲀᛱᲇᲇ r1 = ᲀᛱᲇᲇ.ᛴᛱᛲᛵ;
        ᲀᛱᲇᲇ r3 = ᲀᛱᲇᲇ.ᲁᲈᲁᛶ;
        ᲀᛱᲇᲇ r4 = ᲀᛱᲇᲇ.ᛲᛲᛸᲈ;
        if (z) {
            r9.ᛷᲀᛸᛶ(-212166497);
            r9.ᲇᲈᛱᛵ(false);
            if (((Boolean) r7.ᲁᲈᲁᛶ(obj)).booleanValue()) {
                r1 = r4;
            } else if (((Boolean) r7.ᲁᲈᲁᛶ(r6.ᲇᛲᛲᛳ())).booleanValue()) {
                r1 = r3;
            }
        } else {
            r9.ᛷᲀᛸᛶ(-211892364);
            Object obj2 = r9.ᛶᛲᲈᲈ();
            if (obj2 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                obj2 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
                r9.ᲇᛴᲈᲈ(obj2);
            }
            ᛶᛴᛶᛵ r0 = (ᛶᛴᛶᛵ) obj2;
            if (((Boolean) r7.ᲁᲈᲁᛶ(r6.ᲇᛲᛲᛳ())).booleanValue()) {
                r0.setValue(Boolean.TRUE);
            }
            if (((Boolean) r7.ᲁᲈᲁᛶ(obj)).booleanValue()) {
                r1 = r4;
            } else if (((Boolean) r0.getValue()).booleanValue()) {
                r1 = r3;
            }
            r9.ᲇᲈᛱᛵ(false);
        }
        r9.ᲇᲈᛱᛵ(false);
        return r1;
    }

    public static ᛶᲁᛵᛸ ᛷᲀᛴᛱ(ᛶᲁᛵᛸ r3) {
        return r3.ᲇᛲᛲᛳ(new ᲁᛲᲇᲈ(0.0f, 0.0f, 10));
    }

    public static final ᛶᲁᛵᛸ ᛷᲈᛸᲀ(float f, float f2) {
        return new ᛷᛶᛱᛷ(f, f2);
    }

    public static final void ᛸᛲᛵᲁ(final ᛶᲈᛸᛲ r9, final boolean z, final ᛷᛲᲁᛶ r11, final ᛷᛲᲁᛶ r12, ᛶᲁᲀᲁ r13, final int i) {
        r13.ᲇᛳᛸᛱ(1220469155);
        int i2 = (r13.ᛴᛱᛲᛵ(r9) ? 4 : 2) | i | (r13.ᛲᛲᛸᲈ(z) ? 32 : 16) | (r13.ᲁᲈᲁᛶ(r11) ? 256 : 128);
        if (r13.ᛶᛵ(i2 & 1, (i2 & 1171) != 1170)) {
            Object obj = r13.ᛶᛲᲈᲈ();
            ᛴᛶᛲᲀ r6 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (obj == r6) {
                obj = new ᲁᛲᛷᲁ((byte) 15);
                r13.ᲇᛴᲈᲈ(obj);
            }
            ᛷᛲᲁᛶ r2 = (ᛷᛲᲁᛶ) obj;
            Object obj2 = r13.ᛶᛲᲈᲈ();
            if (obj2 == r6) {
                obj2 = new ᲁᛲᛷᲁ((byte) 16);
                r13.ᲇᛴᲈᲈ(obj2);
            }
            int i3 = (i2 & 14) | 3504;
            int i4 = i2 << 9;
            ᲇᛸᛵᛶ(r9, false, r2, (ᛷᛲᲁᛶ) obj2, z, r11, r12, r13, i3 | (57344 & i4) | (i4 & 458752) | 1572864);
        } else {
            r13.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r0 = r13.ᛸᛳᛶᲁ();
        if (r0 != null) {
            r0.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ(z, r11, r12, i) { // from class: yyds.ᛷᲈᛸᛲ
                public final /* synthetic */ boolean ᛲᛲᛸᲈ;
                public final /* synthetic */ ᛷᛲᲁᛶ ᛸᛳᛱᛷ;
                public final /* synthetic */ ᛷᛲᲁᛶ ᲁᲈᲁᛶ;

                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int i5 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(3073);
                    ᛷᛴᛱᲀ.ᛸᛲᛵᲁ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, (ᛶᲁᲀᲁ) obj3, i5);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static final ᲁᛶᛵᲀ ᛸᛳᛶᲁ(ᲁᛶᛵᲀ r2) {
        ᲀᛷᲈᲁ r3 = r2.ᲁᛵᲀᛵ.ᲁᛵᲀᛵ;
        while (true) {
            ᲀᛷᲈᲁ r0 = r3.ᛸᛳᛶᲁ();
            ᲀᛷᲈᲁ r1 = null;
            if ((r0 != null ? r0.ᛶᛲᲁᲀ : null) == null) {
                return ((ᛴᛶᛴᲀ) r3.ᛶᲈᛸ.ᛸᛳᛱᛷ).ᲈᛷᛵᛱ();
            }
            ᲀᛷᲈᲁ r4 = r3.ᛸᛳᛶᲁ();
            if (r4 != null) {
                r1 = r4.ᛶᛲᲁᲀ;
            }
            r1.getClass();
            r3 = r3.ᛸᛳᛶᲁ().ᛶᛲᲁᲀ;
        }
    }

    public static ᛲᛲᛷ ᛸᛴᲈᛳ(ᛲᛲᛷ r2) {
        ᲀᛶᛲᲀ r0 = r2 instanceof ᲀᛶᛲᲀ ? (ᲀᛶᛲᲀ) r2 : null;
        if (r0 == null || (r2 = r0.ᲁᲈᲁᛶ) != null) {
            return r2;
        }
        ᛴᛶᛲᛳ r3 = (ᛴᛶᛲᛳ) r0.ᛶᛴᛵᲁ().ᛳᲈᲁᛲ(ᛱᲇᛵ.ᲁᲈᲁᛶ);
        ᛲᛲᛷ r1 = r3 != null ? new ᛴᛷᛴᛸ(r3, r0) : r0;
        r0.ᲁᲈᲁᛶ = r1;
        return r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ᛲᛲᛷ ᲀᛵᛵᲁ(ᛲᛲᛷ r2, ᛲᛲᛷ r3, ᛶᲀᲇᲁ r4) {
        if (r4 instanceof ᛲᛲᛷᛲ) {
            return ((ᛲᛲᛷᛲ) r4).ᲁᲈᛳᛸ(r2, r3);
        }
        ᲁᲇᛷᛱ r0 = r3.ᛶᛴᛵᲁ();
        return r0 == ᛲᛲᲈᛶ.ᛴᛱᛲᛵ ? new ᲈᛲᛷᛴ(r3, r2, r4) : new ᛲᛶᲇᛶ(r3, r0, r4, r2);
    }

    public static final int ᲀᲈᛳᲁ(ᛱᛲᛲᛱ r10) {
        int i;
        int i2 = r10.ᲈᛵᲇᛶ;
        int i3 = r10.ᲈᛵᲇᛶ(0);
        while (r10.ᲈᛵᲇᛶ != 0 && r10.ᲈᛵᲇᛶ(0) == i3) {
            int i4 = r10.ᲈᛵᲇᛶ;
            if (i4 == 0) {
                ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("IntList is empty.");
                return 0;
            }
            r10.ᛸᛲᛵᲁ(0, r10.ᛶᛴᛵᲁ[i4 - 1]);
            r10.ᲇᛲᛲᛳ(r10.ᲈᛵᲇᛶ - 1);
            int i5 = r10.ᲈᛵᲇᛶ;
            int i6 = i5 >>> 1;
            int i7 = 0;
            while (i7 < i6) {
                int i8 = r10.ᲈᛵᲇᛶ(i7);
                int i9 = (i7 + 1) << 1;
                int i10 = i9 - 1;
                int i11 = r10.ᲈᛵᲇᛶ(i10);
                if (i9 < i5 && (i = r10.ᲈᛵᲇᛶ(i9)) > i11) {
                    if (i <= i8) {
                        break;
                    }
                    r10.ᛸᛲᛵᲁ(i7, i);
                    r10.ᛸᛲᛵᲁ(i9, i8);
                    i7 = i9;
                } else {
                    if (i11 <= i8) {
                        break;
                    }
                    r10.ᛸᛲᛵᲁ(i7, i11);
                    r10.ᛸᛲᛵᲁ(i10, i8);
                    i7 = i10;
                }
            }
        }
        return i3;
    }

    public static void ᲁᛱᲀᲈ(int i, ᛳᛶᛳᛶ r20, ᛷᛶᲈᛲ r21) {
        boolean z;
        ᲀᲁᛷᲁ r12;
        ᲀᲁᛷᲁ r13;
        ᲀᲁᛷᲁ r10;
        ᲀᲁᛷᲁ r11;
        if (r21.ᲁᛱᲇᛳ) {
            return;
        }
        if (!(r21 instanceof ᛱᛳᲁᲇ) && r21.ᛶᛱᛳᛸ() && ᲁᲈᲁᛶ(r21)) {
            ᛱᛳᲁᲇ.ᛶᛱᛸᛲ(r21, r20, new ᛵᲇᛵᛷ());
        }
        ᲀᲁᛷᲁ r3 = r21.ᛲᛲᛸᲈ(3);
        ᲀᲁᛷᲁ r4 = r21.ᛲᛲᛸᲈ(5);
        int i2 = r3.ᲇᛲᛲᛳ();
        int i3 = r4.ᲇᛲᛲᛳ();
        HashSet<ᲀᲁᛷᲁ> hashSet = r3.ᛶᛴᛵᲁ;
        if (hashSet != null && r3.ᲇᛲᛲᛳ) {
            for (ᲀᲁᛷᲁ r7 : hashSet) {
                ᛷᛶᲈᛲ r14 = r7.ᛸᛲᛵᲁ;
                int i4 = i + 1;
                boolean z2 = ᲁᲈᲁᛶ(r14);
                ᲀᲁᛷᲁ r15 = r14.ᲁᛱᲀᲈ;
                ᲀᲁᛷᲁ r8 = r14.ᛵᛱᛲᛴ;
                if (r14.ᛶᛱᛳᛸ() && z2) {
                    ᛱᛳᲁᲇ.ᛶᛱᛸᛲ(r14, r20, new ᛵᲇᛵᛷ());
                }
                boolean z3 = (r7 == r15 && (r11 = r8.ᛴᛱᛲᛵ) != null && r11.ᲇᛲᛲᛳ) || (r7 == r8 && (r10 = r15.ᛴᛱᛲᛵ) != null && r10.ᲇᛲᛲᛳ);
                int i5 = r14.ᛳᛶᲇᛵ[1];
                if (i5 != 3 || z2) {
                    if (!r14.ᛶᛱᛳᛸ()) {
                        if (r7 == r15 && r8.ᛴᛱᛲᛵ == null) {
                            int i6 = r15.ᛸᛲᛵᲁ() + i2;
                            r14.ᛶᲈᛸ(i6, r14.ᛸᛳᛱᛷ() + i6);
                            ᲁᛱᲀᲈ(i4, r20, r14);
                        } else if (r7 == r8 && r15.ᛴᛱᛲᛵ == null) {
                            int i7 = i2 - r8.ᛸᛲᛵᲁ();
                            r14.ᛶᲈᛸ(i7 - r14.ᛸᛳᛱᛷ(), i7);
                            ᲁᛱᲀᲈ(i4, r20, r14);
                        } else if (z3 && !r14.ᲈᛴᛱᲇ()) {
                            ᛱᛸᛷᛸ(i4, r20, r14);
                        }
                    }
                } else if (i5 == 3 && r14.ᲇᲈᛷᲈ >= 0 && r14.ᛶᛱᛳᛸ >= 0 && (r14.ᲇᛴᲈᲈ == 8 || (r14.ᲁᛵᲀᛵ == 0 && r14.ᛳᛱᲈᛳ == 0.0f))) {
                    if (!r14.ᲈᛴᛱᲇ() && z3 && !r14.ᲈᛴᛱᲇ()) {
                        ᲇᛵᲀᛷ(i4, r21, r20, r14);
                    }
                }
            }
        }
        boolean z4 = true;
        z4 = true;
        z4 = true;
        if (r21 instanceof ᛷᛲᛷᛸ) {
            return;
        }
        HashSet<ᲀᲁᛷᲁ> hashSet2 = r4.ᛶᛴᛵᲁ;
        if (hashSet2 != null && r4.ᲇᛲᛲᛳ) {
            for (ᲀᲁᛷᲁ r5 : hashSet2) {
                ᛷᛶᲈᛲ r6 = r5.ᛸᛲᛵᲁ;
                int i8 = i + 1;
                boolean z5 = ᲁᲈᲁᛶ(r6);
                ᲀᲁᛷᲁ r16 = r6.ᲁᛱᲀᲈ;
                ᲀᲁᛷᲁ r17 = r6.ᛵᛱᛲᛴ;
                if (r6.ᛶᛱᛳᛸ() && z5) {
                    ᛱᛳᲁᲇ.ᛶᛱᛸᛲ(r6, r20, new ᛵᲇᛵᛷ());
                }
                boolean z6 = (r5 == r16 && (r13 = r17.ᛴᛱᛲᛵ) != null && r13.ᲇᛲᛲᛳ) || (r5 == r17 && (r12 = r16.ᛴᛱᛲᛵ) != null && r12.ᲇᛲᛲᛳ);
                int i9 = r6.ᛳᛶᲇᛵ[1];
                if (i9 != 3 || z5) {
                    if (!r6.ᛶᛱᛳᛸ()) {
                        if (r5 == r16 && r17.ᛴᛱᛲᛵ == null) {
                            int i10 = r16.ᛸᛲᛵᲁ() + i3;
                            r6.ᛶᲈᛸ(i10, r6.ᛸᛳᛱᛷ() + i10);
                            ᲁᛱᲀᲈ(i8, r20, r6);
                        } else if (r5 == r17 && r16.ᛴᛱᛲᛵ == null) {
                            int i11 = i3 - r17.ᛸᛲᛵᲁ();
                            r6.ᛶᲈᛸ(i11 - r6.ᛸᛳᛱᛷ(), i11);
                            ᲁᛱᲀᲈ(i8, r20, r6);
                        } else if (z6 && !r6.ᲈᛴᛱᲇ()) {
                            ᛱᛸᛷᛸ(i8, r20, r6);
                        }
                    }
                } else if (i9 == 3 && r6.ᲇᲈᛷᲈ >= 0 && r6.ᛶᛱᛳᛸ >= 0 && (r6.ᲇᛴᲈᲈ == 8 || (r6.ᲁᛵᲀᛵ == 0 && r6.ᛳᛱᲈᛳ == 0.0f))) {
                    if (!r6.ᲈᛴᛱᲇ() && z6 && !r6.ᲈᛴᛱᲇ()) {
                        ᲇᛵᲀᛷ(i8, r21, r20, r6);
                    }
                }
            }
        }
        ᲀᲁᛷᲁ r9 = r21.ᛲᛲᛸᲈ(6);
        if (r9.ᛶᛴᛵᲁ != null && r9.ᲇᛲᛲᛳ) {
            int i12 = r9.ᲇᛲᛲᛳ();
            for (ᲀᲁᛷᲁ r18 : r9.ᛶᛴᛵᲁ) {
                ᛷᛶᲈᛲ r19 = r18.ᛸᛲᛵᲁ;
                int i13 = i + 1;
                boolean z7 = ᲁᲈᲁᛶ(r19);
                ᲀᲁᛷᲁ r22 = r19.ᛶᛲᲈᲈ;
                if (r19.ᛶᛱᛳᛸ() && z7) {
                    ᛱᛳᲁᲇ.ᛶᛱᛸᛲ(r19, r20, new ᛵᲇᛵᛷ());
                }
                if (r19.ᛳᛶᲇᛵ[z4 ? 1 : 0] != 3 || z7) {
                    if (!r19.ᛶᛱᛳᛸ()) {
                        if (r18 == r22) {
                            int i14 = r18.ᛸᛲᛵᲁ() + i12;
                            if (r19.ᲇᛵᲀᛷ) {
                                int i15 = i14 - r19.ᛲᲁᛷᛶ;
                                int i16 = r19.ᲀᛱᛶ + i15;
                                r19.ᛷᲇᛲᛷ = i15;
                                r19.ᲁᛱᲀᲈ.ᛸᛳᛱᛷ(i15);
                                r19.ᛵᛱᛲᛴ.ᛸᛳᛱᛷ(i16);
                                r22.ᛸᛳᛱᛷ(i14);
                                z = z4 ? 1 : 0;
                                r19.ᲁᲈᛳᛸ = z;
                            } else {
                                z = z4 ? 1 : 0;
                            }
                            ᲁᛱᲀᲈ(i13, r20, r19);
                        }
                        z4 = z;
                    }
                }
                z = z4 ? 1 : 0;
                z4 = z;
            }
        }
        r21.ᲁᛱᲇᛳ = z4;
    }

    public static ᲁᛴᲀᛳ ᲁᛱᲇᛳ(ᲁᛴᲀᛳ r1, ᛱᛶᛸᲀ r2) {
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1.getKey(), r2)) {
            return r1;
        }
        return null;
    }

    public static void ᲁᛵᛵᛶ(int i, ᛳᛶᛳᛶ r7, ᛷᛶᲈᛲ r8, boolean z) {
        float f = r8.ᲈᛴᛸᲀ;
        ᲀᲁᛷᲁ r1 = r8.ᛵᛸᛵᛴ;
        int i2 = r1.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ();
        ᲀᲁᛷᲁ r3 = r8.ᛷᲀᛴᛱ;
        int i3 = r3.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ();
        int i4 = r1.ᛸᛲᛵᲁ() + i2;
        int i5 = i3 - r3.ᛸᛲᛵᲁ();
        if (i2 == i3) {
            f = 0.5f;
        } else {
            i2 = i4;
            i3 = i5;
        }
        int i6 = r8.ᛲᛴᲁᛷ();
        int i7 = (i3 - i2) - i6;
        if (i2 > i3) {
            i7 = (i2 - i3) - i6;
        }
        int i8 = ((int) (i7 > 0 ? (f * i7) + 0.5f : f * i7)) + i2;
        int i9 = i8 + i6;
        if (i2 > i3) {
            i9 = i8 - i6;
        }
        r8.ᲀᲈᛳᲁ(i8, i9);
        ᲈᛶᛱᛳ(i + 1, r7, r8, z);
    }

    public static final ᛶᲁᛵᛸ ᲁᛵᲀᛵ(ᛶᲁᛵᛸ r2, float f) {
        return r2.ᲇᛲᛲᛳ(new ᲁᛲᲇᲈ(f, f, 5));
    }

    public static final ᛴᛵᛳᛷ ᲁᲈᛳᛸ(ᛴᛵᛳᛷ r1) {
        ᛴᛵᛳᛷ r2 = ((ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(r1).getFocusOwner()).ᛴᛱᛲᛵ();
        if (r2 == null || !r2.ᲁᛵᲀᛵ) {
            return null;
        }
        return r2;
    }

    public static boolean ᲁᲈᲁᛶ(ᛷᛶᲈᛲ r8) {
        int[] iArr = r8.ᛳᛶᲇᛵ;
        int i = iArr[0];
        int i2 = iArr[1];
        ᛱᛳᲁᲇ r4 = r8.ᛸᛲᲁᲀ;
        if (r4 == null) {
            r4 = null;
        }
        if (r4 != null) {
            int[] iArr2 = r4.ᛳᛶᲇᛵ;
            int i3 = iArr2[0];
            int i4 = iArr2[1];
        }
        boolean z = i == 1 || r8.ᲇᲈᛷᲈ() || i == 2 || (i == 3 && r8.ᛸᛳᛶᲁ == 0 && r8.ᛳᛱᲈᛳ == 0.0f && r8.ᛸᛳᛶᲁ(0)) || (i == 3 && r8.ᛸᛳᛶᲁ == 1 && r8.ᲁᛵᲀᛵ(0, r8.ᛲᛴᲁᛷ()));
        boolean z2 = i2 == 1 || r8.ᛳᲈᲁᛲ() || i2 == 2 || (i2 == 3 && r8.ᲁᛵᲀᛵ == 0 && r8.ᛳᛱᲈᛳ == 0.0f && r8.ᛸᛳᛶᲁ(1)) || (i2 == 3 && r8.ᲁᛵᲀᛵ == 1 && r8.ᲁᛵᲀᛵ(1, r8.ᛸᛳᛱᛷ()));
        return (r8.ᛳᛱᲈᛳ > 0.0f && (z || z2)) || (z && z2);
    }

    public static final void ᲇᛲᛲᛳ(ᲀᛳᛶᲁ r16, ᲀᛸᲁᛱ r17, ᛶᲁᛵᛸ r18, ᲁᛲᲁᲁ r19, ᛶᛱᛳᛵ r20, ᲁᛷᛷᛴ r21, ᛶᲁᲀᲁ r22, int i) {
        int i2;
        ᲁᛲᲁᲁ r4;
        ᛶᛱᛳᛵ r6;
        ᲁᛷᛷᛴ r11;
        r22.ᲇᛳᛸᛱ(1706321816);
        if ((i & 6) == 0) {
            i2 = (r22.ᛴᛱᛲᛵ(r16) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= r22.ᲁᲈᲁᛶ(r17) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= r22.ᛴᛱᛲᛵ(r18) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            r4 = r19;
            i2 |= r22.ᛴᛱᛲᛵ(r4) ? 2048 : 1024;
        } else {
            r4 = r19;
        }
        if ((i & 24576) == 0) {
            r6 = r20;
            i2 |= r22.ᛴᛱᛲᛵ(r6) ? 16384 : 8192;
        } else {
            r6 = r20;
        }
        if ((i & 196608) == 0) {
            r11 = r21;
            i2 |= r22.ᲁᲈᲁᛶ(r11) ? 131072 : 65536;
        } else {
            r11 = r21;
        }
        if (r22.ᛶᛵ(i2 & 1, (74899 & i2) != 74898)) {
            int i3 = i2 & 112;
            int i4 = i2 & 14;
            boolean z = (i3 == 32) | (i4 == 4);
            Object obj = r22.ᛶᛲᲈᲈ();
            ᛴᛶᛲᲀ r14 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (z || obj == r14) {
                obj = new ᲀᛶᲀᛵ(r17, r16);
                r22.ᲇᛴᲈᲈ(obj);
            }
            ᛶᲁᛵᛸ r3 = ᲀᛵᛴᛶ.ᲇᲈᛷᲈ(r18, (ᛱᲀᛶᲁ) obj);
            Object obj2 = r22.ᛶᛲᲈᲈ();
            if (obj2 == r14) {
                obj2 = ᛷᛴᛸᛳ.ᲁᲈᲁᛶ;
                r22.ᲇᛴᲈᲈ(obj2);
            }
            ᛶᛴᛵᲁ(r16, r17, r3, r4, r6, (ᛶᲀᲇᲁ) obj2, r11, r22, i4 | 196608 | i3 | (i2 & 7168) | (57344 & i2) | ((i2 << 6) & 29360128));
        } else {
            r22.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r8 = r22.ᛸᛳᛶᲁ();
        if (r8 != null) {
            r8.ᛸᛲᛵᲁ = new ᛸᛵᛵᲀ(r16, r17, r18, r19, r20, r21, i);
        }
    }

    public static void ᲇᛵᲀᛷ(int i, ᛷᛶᲈᛲ r8, ᛳᛶᛳᛶ r9, ᛷᛶᲈᛲ r10) {
        float f = r10.ᛸᛲᛱᲀ;
        ᲀᲁᛷᲁ r1 = r10.ᲁᛱᲀᲈ;
        int i2 = r1.ᛸᛲᛵᲁ() + r1.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ();
        ᲀᲁᛷᲁ r2 = r10.ᛵᛱᛲᛴ;
        int i3 = r2.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ() - r2.ᛸᛲᛵᲁ();
        if (i3 >= i2) {
            int iMax = r10.ᛸᛳᛱᛷ();
            if (r10.ᲇᛴᲈᲈ != 8) {
                int i4 = r10.ᲁᛵᲀᛵ;
                if (i4 == 2) {
                    iMax = (int) (f * 0.5f * (r8 instanceof ᛱᛳᲁᲇ ? r8.ᛸᛳᛱᛷ() : r8.ᛸᛲᲁᲀ.ᛸᛳᛱᛷ()));
                } else if (i4 == 0) {
                    iMax = i3 - i2;
                }
                iMax = Math.max(r10.ᛶᛱᛳᛸ, iMax);
                int i5 = r10.ᲇᲈᛷᲈ;
                if (i5 > 0) {
                    iMax = Math.min(i5, iMax);
                }
            }
            int i6 = i2 + ((int) ((f * ((i3 - i2) - iMax)) + 0.5f));
            r10.ᛶᲈᛸ(i6, iMax + i6);
            ᲁᛱᲀᲈ(i + 1, r9, r10);
        }
    }

    public static final void ᲇᛸᛵᛶ(final ᛶᲈᛸᛲ r20, final boolean z, final ᛷᛲᲁᛶ r22, final ᛷᛲᲁᛶ r23, final boolean z2, final ᛷᛲᲁᛶ r25, final ᛷᛲᲁᛶ r26, ᛶᲁᲀᲁ r27, final int i) {
        int i2;
        final ᛷᛲᲁᛶ r3;
        ᛷᛲᲁᛶ r5;
        boolean z3;
        ᛷᛲᲁᛶ r13;
        ᛷᛲᲁᛶ r15;
        final ᛲᛲᲈᲀ r1;
        boolean z4;
        r27.ᲇᛳᛸᛱ(898330592);
        if ((i & 6) == 0) {
            i2 = (r27.ᛴᛱᛲᛵ(r20) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= r27.ᛲᛲᛸᲈ(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            r3 = r22;
            i2 |= r27.ᲁᲈᲁᛶ(r3) ? 256 : 128;
        } else {
            r3 = r22;
        }
        if ((i & 3072) == 0) {
            r5 = r23;
            i2 |= r27.ᲁᲈᲁᛶ(r5) ? 2048 : 1024;
        } else {
            r5 = r23;
        }
        if ((i & 24576) == 0) {
            z3 = z2;
            i2 |= r27.ᛲᛲᛸᲈ(z3) ? 16384 : 8192;
        } else {
            z3 = z2;
        }
        if ((196608 & i) == 0) {
            r13 = r25;
            i2 |= r27.ᲁᲈᲁᛶ(r13) ? 131072 : 65536;
        } else {
            r13 = r25;
        }
        if ((1572864 & i) == 0) {
            r15 = r26;
            i2 |= r27.ᲁᲈᲁᛶ(r15) ? 1048576 : 524288;
        } else {
            r15 = r26;
        }
        if (r27.ᛶᛵ(i2 & 1, (i2 & 599187) != 599186)) {
            ᛷᲇᛴᛱ r12 = (ᛷᲇᛴᛱ) r27.ᲀᛵᛵᲁ(ᲀᛵᛲᛳ.ᛶᛴᛵᲁ);
            if (r12 == null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("No NavigationEventDispatcher was provided via LocalNavigationEventDispatcherOwner");
                return;
            }
            Object obj = r12.ᛶᛴᛵᲁ;
            int i3 = i2 & 14;
            boolean z5 = i3 == 4;
            Object obj2 = r27.ᛶᛲᲈᲈ();
            ᛴᛶᛲᲀ r4 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            Object obj3 = obj2;
            if (z5 || obj2 == r4) {
                ᲈᛴᲀᛲ r2 = (ᲈᛴᲀᛲ) r20.ᲇᛲᛲᛳ.getValue();
                new ᛸᛲᲁᲀ((Object) r20, (byte) 20);
                ᛲᛲᲈᲀ r11 = new ᛲᛲᲈᲀ();
                r11.ᛶᛴᛵᲁ = r2;
                ᛶᛳᛲᲇ r6 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                r11.ᲈᛵᲇᛶ = r6;
                r11.ᲇᛲᛲᛳ = r6;
                r11.ᛸᛲᛵᲁ = false;
                r11.ᲇᛸᛵᛶ = false;
                r27.ᲇᛴᲈᲈ(r11);
                obj3 = r11;
            }
            ᛲᛲᲈᲀ r14 = (ᛲᛲᲈᲀ) obj3;
            boolean z6 = r27.ᲁᲈᲁᛶ(r14) | ((i2 & 112) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384) | ((458752 & i2) == 131072) | ((i2 & 3670016) == 1048576) | (i3 == 4);
            Object obj4 = r27.ᛶᛲᲈᲈ();
            if (z6 || obj4 == r4) {
                r1 = r14;
                final ᛷᛲᲁᛶ r7 = r13;
                z4 = false;
                final ᛷᛲᲁᛶ r8 = r5;
                final boolean z7 = z3;
                final ᛷᛲᲁᛶ r9 = r15;
                obj4 = new ᛷᛲᲁᛶ(z, r3, r8, z7, r7, r9, r20) { // from class: yyds.ᛶᛲᛶᛵ
                    public final /* synthetic */ boolean ᛲᛲᛸᲈ;
                    public final /* synthetic */ ᛶᲈᛸᛲ ᛸᛳᛱᛷ;
                    public final /* synthetic */ boolean ᲁᲈᲁᛶ;

                    {
                        this.ᲁᲈᲁᛶ = z7;
                        this.ᛸᛳᛱᛷ = r20;
                    }

                    @Override // yyds.ᛷᛲᲁᛶ
                    public final Object ᲈᛵᲇᛶ() {
                        ᛷᛸᛶᛳ r10;
                        ᛷᛸᛶᛳ r16;
                        ᛷᛸᛶᛳ r17;
                        ᛲᛲᲈᲀ r0 = this.ᛴᛱᛲᛵ;
                        boolean z8 = r0.ᲇᛸᛵᛶ;
                        boolean z9 = this.ᛲᛲᛸᲈ;
                        if (z8 != z9) {
                            r0.ᲇᛸᛵᛶ = z9;
                            ᲈᲈᛸᛳ r18 = r0.ᛴᛱᛲᛵ;
                            if (r18 != null && (r17 = r18.ᲈᛵᲇᛶ) != null) {
                                r17.ᛶᛴᛵᲁ();
                            }
                        }
                        boolean z10 = r0.ᛸᛲᛵᲁ;
                        boolean z11 = this.ᲁᲈᲁᛶ;
                        if (z10 != z11) {
                            r0.ᛸᛲᛵᲁ = z11;
                            ᲈᲈᛸᛳ r19 = r0.ᛴᛱᛲᛵ;
                            if (r19 != null && (r16 = r19.ᲈᛵᲇᛶ) != null) {
                                r16.ᛶᛴᛵᲁ();
                            }
                        }
                        ᛶᲈᛸᛲ r21 = this.ᛸᛳᛱᛷ;
                        ᲈᛴᲀᛲ r24 = (ᲈᛴᲀᛲ) r21.ᲇᛲᛲᛳ.getValue();
                        List list = (List) r21.ᲈᛵᲇᛶ.getValue();
                        List list2 = (List) r21.ᛸᛲᛵᲁ.getValue();
                        r0.ᛶᛴᛵᲁ = r24;
                        r0.ᲈᛵᲇᛶ = list;
                        r0.ᲇᛲᛲᛳ = list2;
                        ᲈᲈᛸᛳ r28 = r0.ᛴᛱᛲᛵ;
                        if (r28 != null && (r10 = r28.ᲈᛵᲇᛶ) != null) {
                            r10.ᲇᛲᛲᛳ(r0);
                        }
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
                r27.ᲇᛴᲈᲈ(obj4);
            } else {
                r1 = r14;
                z4 = false;
            }
            ᛱᛵᲀᛸ.ᲇᛸᛵᛶ((ᛷᛲᲁᛶ) obj4, r27);
            boolean z8 = (i3 == 4 ? true : z4) | r27.ᲁᲈᲁᛶ(r1) | r27.ᲁᲈᲁᛶ(obj);
            Object obj5 = r27.ᛶᛲᲈᲈ();
            if (z8 || obj5 == r4) {
                obj5 = new ᛳᲈᲁᛲ((Object) r20, (Object) r1, obj, (byte) 8);
                r27.ᲇᛴᲈᲈ(obj5);
            }
            ᛱᛵᲀᛸ.ᲈᛵᲇᛶ(r20, (ᲀᛸᲁᛱ) obj5, r27);
        } else {
            r27.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r10 = r27.ᛸᛳᛶᲁ();
        if (r10 != null) {
            r10.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᛷᛳᛵᛵ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    ᛷᛴᛱᲀ.ᲇᛸᛵᛶ(r20, z, r22, r23, z2, r25, r26, (ᛶᲁᲀᲁ) obj6, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1));
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static void ᲇᲀᛴᛸ(int i, ᛷᛶᲈᛲ r8, ᛳᛶᛳᛶ r9, ᛷᛶᲈᛲ r10, boolean z) {
        float f = r10.ᲈᛴᛸᲀ;
        ᲀᲁᛷᲁ r1 = r10.ᛵᛸᛵᛴ;
        int i2 = r1.ᛸᛲᛵᲁ() + r1.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ();
        ᲀᲁᛷᲁ r2 = r10.ᛷᲀᛴᛱ;
        int i3 = r2.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ() - r2.ᛸᛲᛵᲁ();
        if (i3 >= i2) {
            int iMax = r10.ᛲᛴᲁᛷ();
            if (r10.ᲇᛴᲈᲈ != 8) {
                int i4 = r10.ᛸᛳᛶᲁ;
                if (i4 == 2) {
                    iMax = (int) (r10.ᲈᛴᛸᲀ * 0.5f * (r8 instanceof ᛱᛳᲁᲇ ? r8.ᛲᛴᲁᛷ() : r8.ᛸᛲᲁᲀ.ᛲᛴᲁᛷ()));
                } else if (i4 == 0) {
                    iMax = i3 - i2;
                }
                iMax = Math.max(r10.ᛵᲇᛴᲇ, iMax);
                int i5 = r10.ᛸᛴᲈᛳ;
                if (i5 > 0) {
                    iMax = Math.min(i5, iMax);
                }
            }
            int i6 = i2 + ((int) ((f * ((i3 - i2) - iMax)) + 0.5f));
            r10.ᲀᲈᛳᲁ(i6, iMax + i6);
            ᲈᛶᛱᛳ(i + 1, r9, r10, z);
        }
    }

    public static final int ᲇᲈᛱᛵ(ᛷᛱᲁᛵ r7, String str) {
        int i = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r7, str);
        if (i >= 0) {
            return i;
        }
        int columnCount = r7.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i2 = 0; i2 < columnCount; i2++) {
            arrayList.add(r7.getColumnName(i2));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, null, null, null, null, 63) + ']');
    }

    public static ᲁᲇᛷᛱ ᲇᲈᛷᲈ(ᲁᛴᲀᛳ r1, ᛱᛶᛸᲀ r2) {
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1.getKey(), r2) ? ᛲᛲᲈᛶ.ᛴᛱᛲᛵ : r1;
    }

    public static final boolean ᲈᛴᛱᲇ(ᛴᛵᛳᛷ r2) {
        ᲀᛷᲈᲁ r0;
        ᛴᛶᛴᲀ r3;
        ᲀᛷᲈᲁ r4;
        ᛴᛶᛴᲀ r1 = r2.ᛶᛲᲁᲀ;
        return (r1 == null || (r0 = r1.ᲁᛵᲀᛵ) == null || !r0.ᲀᲈᛳᲁ() || (r3 = r2.ᛶᛲᲁᲀ) == null || (r4 = r3.ᲁᛵᲀᛵ) == null || !r4.ᲇᛵᲀᛷ()) ? false : true;
    }

    public static final void ᲈᛵᲇᛶ(ᛱᲀᛳᛱ r24, ᛶᲁᛵᛸ r25, ᲁᛲᲁᲁ r26, ᛶᛱᛳᛵ r27, String str, ᲁᛷᛷᛴ r29, ᛶᲁᲀᲁ r30, int i, int i2) {
        ᲁᛲᲁᲁ r5;
        int i3;
        ᛶᛱᛳᛵ r7;
        int i4;
        ᲁᛲᲁᲁ r3;
        ᛶᛱᛳᛵ r4;
        String str2;
        boolean z;
        ᛶᛱᛳᛵ r6;
        r30.ᲇᛳᛸᛱ(657024243);
        int i5 = i | (r30.ᛴᛱᛲᛵ(r24) ? 4 : 2) | (r30.ᛴᛱᛲᛵ(r25) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i5 | 384;
            r5 = r26;
        } else {
            r5 = r26;
            i3 = i5 | (r30.ᛴᛱᛲᛵ(r5) ? 256 : 128);
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i4 = i3 | 3072;
            r7 = r27;
        } else {
            r7 = r27;
            i4 = i3 | (r30.ᛴᛱᛲᛵ(r7) ? 2048 : 1024);
        }
        int i8 = i4 | 24576;
        if (r30.ᛶᛵ(i8 & 1, (74899 & i8) != 74898)) {
            if (i6 != 0) {
                ᲁᛲᲁᲁ r8 = ᛳᛷᛲᲇ.ᛶᛴᛵᲁ(null, 3);
                Map map = ᛴᛱᛲᛶ.ᛶᛴᛵᲁ;
                r5 = r8.ᛶᛴᛵᲁ(new ᲁᛲᲁᲁ(new ᲇᛱᛶᛸ((ᲀᛶᛴᛴ) null, (ᛴᛳᛲᲈ) null, new ᛱᛲᛱᛷ(ᲀᛷᛱᲁ.ᛵᲇᛴᲇ, ᛳᲁᛲᲁ.ᛲᲀᛳᛶ(0.0f, 400.0f, new ᛸᲇᛵᛶ(4294967297L), 1)), (ᛶᛵᲇᛲ) null, (LinkedHashMap) null, 123)));
            }
            if (i7 != 0) {
                ᛶᛱᛳᛵ r2 = ᛳᛷᛲᲇ.ᲈᛵᲇᛶ(null, 3);
                Map map2 = ᛴᛱᛲᛶ.ᛶᛴᛵᲁ;
                z = true;
                r6 = r2.ᛶᛴᛵᲁ(new ᛶᛱᛳᛵ(new ᲇᛱᛶᛸ((ᲀᛶᛴᛴ) null, (ᛴᛳᛲᲈ) null, new ᛱᛲᛱᛷ(ᲀᛷᛱᲁ.ᛸᛴᲈᛳ, ᛳᲁᛲᲁ.ᛲᲀᛳᛶ(0.0f, 400.0f, new ᛸᲇᛵᛶ(4294967297L), 1)), (ᛶᛵᲇᛲ) null, (LinkedHashMap) null, 123)));
            } else {
                z = true;
                r6 = r7;
            }
            int i9 = (i8 & 14) | 48;
            boolean z2 = ((((i9 & 14) ^ 6) <= 4 || !r30.ᛴᛱᛲᛵ(r24)) && (i9 & 6) != 4) ? false : z;
            Object obj = r30.ᛶᛲᲈᲈ();
            Object obj2 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (z2 || obj == obj2) {
                ᛷᛳᲇᛲ r9 = ᛸᲁᛴᛵ.ᲁᛱᲇᛳ();
                ᲀᛸᲁᛱ r10 = r9 != null ? r9.ᲇᛸᛵᛶ() : null;
                ᛷᛳᲇᛲ r11 = ᛸᲁᛴᛵ.ᛶᛱᛳᛸ(r9);
                try {
                    Object obj3 = new ᲀᛳᛶᲁ(r24, null, "AnimatedVisibility");
                    ᛸᲁᛴᛵ.ᛶᲈᛸ(r9, r11, r10);
                    r30.ᲇᛴᲈᲈ(obj3);
                    obj = obj3;
                } catch (Throwable th) {
                    ᛸᲁᛴᛵ.ᛶᲈᛸ(r9, r11, r10);
                    throw th;
                }
            }
            ᲀᛳᛶᲁ r12 = (ᲀᛳᛶᲁ) obj;
            r30.ᛷᲀᛸᛶ(-1356604288);
            r12.ᛶᛴᛵᲁ(r24.ᲇᛲᛲᛳ.getValue(), r30, 0);
            r30.ᲇᲈᛱᛵ(false);
            boolean z3 = r30.ᛴᛱᛲᛵ(r12);
            Object obj4 = r30.ᛶᛲᲈᲈ();
            if (z3 || obj4 == obj2) {
                obj4 = new ᛵᛸᲈᲈ(r12);
                r30.ᲇᛴᲈᲈ(obj4);
            }
            ᛱᛵᲀᛸ.ᲈᛵᲇᛶ(r12, (ᲀᛸᲁᛱ) obj4, r30);
            Object obj5 = r30.ᛶᛲᲈᲈ();
            if (obj5 == obj2) {
                obj5 = ᲀᛷᛱᲁ.ᲁᲈᛳᛸ;
                r30.ᲇᛴᲈᲈ(obj5);
            }
            int i10 = i8 << 3;
            ᲇᛲᛲᛳ(r12, (ᲀᛸᲁᛱ) obj5, r25, r5, r6, r29, r30, (i10 & 896) | 48 | (i10 & 7168) | (i10 & 57344) | 196608);
            r3 = r5;
            r4 = r6;
            str2 = "AnimatedVisibility";
        } else {
            r30.ᛶᛱᛸᛲ();
            r3 = r5;
            r4 = r7;
            str2 = str;
        }
        ᛸᛳᲇᲇ r13 = r30.ᛸᛳᛶᲁ();
        if (r13 != null) {
            r13.ᛸᛲᛵᲁ = new ᛱᛵᛷᲇ(r24, r25, r3, r4, str2, r29, i, i2);
        }
    }

    public static void ᲈᛶᛱᛳ(int i, ᛳᛶᛳᛶ r20, ᛷᛶᲈᛲ r21, boolean z) {
        ᲀᲁᛷᲁ r11;
        ᲀᲁᛷᲁ r12;
        boolean z2;
        ᲀᲁᛷᲁ r13;
        ᲀᲁᛷᲁ r14;
        if (r21.ᛶᛲᲁᲀ) {
            return;
        }
        if (!(r21 instanceof ᛱᛳᲁᲇ) && r21.ᛶᛱᛳᛸ() && ᲁᲈᲁᛶ(r21)) {
            ᛱᛳᲁᲇ.ᛶᛱᛸᛲ(r21, r20, new ᛵᲇᛵᛷ());
        }
        ᲀᲁᛷᲁ r3 = r21.ᛲᛲᛸᲈ(2);
        ᲀᲁᛷᲁ r4 = r21.ᛲᛲᛸᲈ(4);
        int i2 = r3.ᲇᛲᛲᛳ();
        int i3 = r4.ᲇᛲᛲᛳ();
        HashSet<ᲀᲁᛷᲁ> hashSet = r3.ᛶᛴᛵᲁ;
        if (hashSet != null && r3.ᲇᛲᛲᛳ) {
            for (ᲀᲁᛷᲁ r7 : hashSet) {
                ᛷᛶᲈᛲ r15 = r7.ᛸᛲᛵᲁ;
                int i4 = i + 1;
                boolean z3 = ᲁᲈᲁᛶ(r15);
                ᲀᲁᛷᲁ r8 = r15.ᛵᛸᛵᛴ;
                ᲀᲁᛷᲁ r16 = r15.ᛷᲀᛴᛱ;
                if (r15.ᛶᛱᛳᛸ() && z3) {
                    z2 = true;
                    ᛱᛳᲁᲇ.ᛶᛱᛸᛲ(r15, r20, new ᛵᲇᛵᛷ());
                } else {
                    z2 = true;
                }
                boolean z4 = ((r7 == r8 && (r14 = r16.ᛴᛱᛲᛵ) != null && r14.ᲇᛲᛲᛳ) || (r7 == r16 && (r13 = r8.ᛴᛱᛲᛵ) != null && r13.ᲇᛲᛲᛳ)) ? z2 : false;
                int i5 = r15.ᛳᛶᲇᛵ[0];
                if (i5 != 3 || z3) {
                    if (!r15.ᛶᛱᛳᛸ()) {
                        if (r7 == r8 && r16.ᛴᛱᛲᛵ == null) {
                            int i6 = r8.ᛸᛲᛵᲁ() + i2;
                            r15.ᲀᲈᛳᲁ(i6, r15.ᛲᛴᲁᛷ() + i6);
                            ᲈᛶᛱᛳ(i4, r20, r15, z);
                        } else if (r7 == r16 && r8.ᛴᛱᛲᛵ == null) {
                            int i7 = i2 - r16.ᛸᛲᛵᲁ();
                            r15.ᲀᲈᛳᲁ(i7 - r15.ᛲᛴᲁᛷ(), i7);
                            ᲈᛶᛱᛳ(i4, r20, r15, z);
                        } else if (z4 && !r15.ᛸᛴᲈᛳ()) {
                            ᲁᛵᛵᛶ(i4, r20, r15, z);
                        }
                    }
                } else if (i5 == 3 && r15.ᛸᛴᲈᛳ >= 0 && r15.ᛵᲇᛴᲇ >= 0 && (r15.ᲇᛴᲈᲈ == 8 || (r15.ᛸᛳᛶᲁ == 0 && r15.ᛳᛱᲈᛳ == 0.0f))) {
                    if (!r15.ᛸᛴᲈᛳ() && z4 && !r15.ᛸᛴᲈᛳ()) {
                        ᲇᲀᛴᛸ(i4, r21, r20, r15, z);
                    }
                }
            }
        }
        if (r21 instanceof ᛷᛲᛷᛸ) {
            return;
        }
        HashSet<ᲀᲁᛷᲁ> hashSet2 = r4.ᛶᛴᛵᲁ;
        if (hashSet2 != null && r4.ᲇᛲᛲᛳ) {
            for (ᲀᲁᛷᲁ r5 : hashSet2) {
                ᛷᛶᲈᛲ r6 = r5.ᛸᛲᛵᲁ;
                int i8 = i + 1;
                boolean z5 = ᲁᲈᲁᛶ(r6);
                ᲀᲁᛷᲁ r9 = r6.ᛵᛸᛵᛴ;
                ᲀᲁᛷᲁ r10 = r6.ᛷᲀᛴᛱ;
                if (r6.ᛶᛱᛳᛸ() && z5) {
                    ᛱᛳᲁᲇ.ᛶᛱᛸᛲ(r6, r20, new ᛵᲇᛵᛷ());
                }
                boolean z6 = (r5 == r9 && (r12 = r10.ᛴᛱᛲᛵ) != null && r12.ᲇᛲᛲᛳ) || (r5 == r10 && (r11 = r9.ᛴᛱᛲᛵ) != null && r11.ᲇᛲᛲᛳ);
                int i9 = r6.ᛳᛶᲇᛵ[0];
                if (i9 != 3 || z5) {
                    if (!r6.ᛶᛱᛳᛸ()) {
                        if (r5 == r9 && r10.ᛴᛱᛲᛵ == null) {
                            int i10 = r9.ᛸᛲᛵᲁ() + i3;
                            r6.ᲀᲈᛳᲁ(i10, r6.ᛲᛴᲁᛷ() + i10);
                            ᲈᛶᛱᛳ(i8, r20, r6, z);
                        } else if (r5 == r10 && r9.ᛴᛱᛲᛵ == null) {
                            int i11 = i3 - r10.ᛸᛲᛵᲁ();
                            r6.ᲀᲈᛳᲁ(i11 - r6.ᛲᛴᲁᛷ(), i11);
                            ᲈᛶᛱᛳ(i8, r20, r6, z);
                        } else if (z6 && !r6.ᛸᛴᲈᛳ()) {
                            ᲁᛵᛵᛶ(i8, r20, r6, z);
                        }
                    }
                } else if (i9 == 3 && r6.ᛸᛴᲈᛳ >= 0 && r6.ᛵᲇᛴᲇ >= 0 && (r6.ᲇᛴᲈᲈ == 8 || (r6.ᛸᛳᛶᲁ == 0 && r6.ᛳᛱᲈᛳ == 0.0f))) {
                    if (!r6.ᛸᛴᲈᛳ() && z6 && !r6.ᛸᛴᲈᛳ()) {
                        ᲇᲀᛴᛸ(i8, r21, r20, r6, z);
                    }
                }
            }
        }
        r21.ᛶᛲᲁᲀ = true;
    }

    public void ᛸᛳᛱᛷ() {
    }
}
