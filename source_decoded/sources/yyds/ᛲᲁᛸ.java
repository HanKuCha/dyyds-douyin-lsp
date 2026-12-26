package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᲁᛸ {
    public static final ᛲᛸᛲᲈ ᛶᛴᛵᲁ;
    public static Paint ᲇᛲᛲᛳ;
    public static final ᛵᛳᛲᛵ ᲈᛵᲇᛶ;

    static {
        ᛱᛵᲀᛸ.ᲀᛵᛵᲁ("TypefaceCompat static init");
        if (Build.VERSION.SDK_INT >= 31) {
            ᛶᛴᛵᲁ = new ᛴᲇᛶᛲ();
        } else {
            ᛶᛴᛵᲁ = new ᛲᛸᛲᲈ();
        }
        ᲈᛵᲇᛶ = new ᛵᛳᛲᛵ(16);
        ᲇᛲᛲᛳ = null;
        Trace.endSection();
    }

    public static Font ᛴᛱᛲᛵ(Typeface typeface) {
        Paint paint = ᲇᛲᛲᛳ;
        if (paint == null) {
            paint = new Paint();
            ᲇᛲᛲᛳ = paint;
        }
        paint.setTextSize(10.0f);
        ᲇᛲᛲᛳ.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, ᲇᛲᛲᛳ);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }

    public static Typeface ᛶᛴᛵᲁ(Context context, ᛳᛳᛶ[] r3, int i) {
        ᛱᛵᲀᛸ.ᲀᛵᛵᲁ("TypefaceCompat.createFromFontInfo");
        try {
            ᛲᛸᛲᲈ r0 = ᛶᛴᛵᲁ;
            r0.getClass();
            Typeface typefaceBuild = null;
            try {
                FontFamily fontFamily = r0.ᛸᛴᲈᛳ(r3, context.getContentResolver());
                if (fontFamily != null) {
                    typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamily).setStyle(ᛲᛸᛲᲈ.ᛵᲇᛴᲇ(fontFamily, i).getStyle()).build();
                }
            } catch (Exception e) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            }
            Trace.endSection();
            return typefaceBuild;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public static String ᛸᛲᛵᲁ(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface ᲇᛲᛲᛳ(Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceBuild;
        ᛶᛴᛵᲁ.getClass();
        try {
            Font fontBuild = new Font.Builder(resources, i).build();
            typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            typefaceBuild = null;
        }
        if (typefaceBuild != null) {
            ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(ᛸᛲᛵᲁ(resources, i, str, i2, i3), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static Typeface ᲇᛸᛵᛶ(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:127:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c0  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface ᲈᛵᲇᛶ(Context context, ᲁᲀᛴᛲ r18, Resources resources, int i, String str, int i2, int i3, ᲈᲀᲇᲀ r24, boolean z) {
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        byte b = 18;
        Typeface typefaceBuild2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (r18 instanceof ᲇᛶᲀᲀ) {
            ᲇᛶᲀᲀ r0 = (ᲇᛶᲀᲀ) r18;
            String str2 = r0.ᛸᛲᛵᲁ;
            byte b2 = 1;
            if (TextUtils.isEmpty(str2) || (typefaceBuild = ᲇᛸᛵᛶ(str2)) == null) {
                ArrayList arrayList = r0.ᛶᛴᛵᲁ;
                if (arrayList.size() != 1) {
                    if (Build.VERSION.SDK_INT < 31) {
                        typefaceBuild = null;
                        break;
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList.size()) {
                            int i5 = 0;
                            Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                            while (true) {
                                if (i5 < arrayList.size()) {
                                    ᲈᛵᛱᛷ r12 = (ᲈᛵᛱᛷ) arrayList.get(i5);
                                    if (i5 == arrayList.size() - 1 && TextUtils.isEmpty(r12.ᛴᛱᛲᛵ)) {
                                        customFallbackBuilder.setSystemFallback(r12.ᲇᛸᛵᛶ);
                                    } else {
                                        String str3 = r12.ᲇᛸᛵᛶ;
                                        String str4 = r12.ᛴᛱᛲᛵ;
                                        Font font = ᛴᛱᛲᛵ(ᲇᛸᛵᛶ(str3));
                                        if (font == null) {
                                            Log.w("TypefaceCompat", "Unable identify the primary font for " + r12.ᲇᛸᛵᛶ + ". Falling back to provider font.");
                                        } else {
                                            if (TextUtils.isEmpty(str4)) {
                                                fontFamilyBuild = new FontFamily.Builder(font).build();
                                            } else {
                                                try {
                                                    fontFamilyBuild = new FontFamily.Builder(ᛶᛴᛳᲈ.ᲈᛵᲇᛶ(font).setFontVariationSettings(str4).build()).build();
                                                } catch (IOException unused) {
                                                    Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                }
                                            }
                                            if (customFallbackBuilder == null) {
                                                customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
                                            } else {
                                                customFallbackBuilder.addCustomFallback(fontFamilyBuild);
                                            }
                                            i5++;
                                        }
                                    }
                                }
                                typefaceBuild = customFallbackBuilder.build();
                                break;
                            }
                        }
                        if (ᲇᛸᛵᛶ(((ᲈᛵᛱᛷ) arrayList.get(i4)).ᲇᛸᛵᛶ) != null) {
                            i4++;
                        }
                        typefaceBuild = null;
                        break;
                    }
                }
                typefaceBuild = ᲇᛸᛵᛶ(((ᲈᛵᛱᛷ) arrayList.get(0)).ᲇᛸᛵᛶ);
            }
            if (typefaceBuild != null) {
                if (r24 != null) {
                    new Handler(Looper.getMainLooper()).post(new ᲈᲈᲁᲀ(r24, typefaceBuild, b));
                }
                ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(ᛸᛲᛵᲁ(resources, i, str, i2, i3), typefaceBuild);
                return typefaceBuild;
            }
            Object[] objArr4 = !z ? r24 != null : r0.ᲇᛲᛲᛳ != 0;
            int i6 = z ? r0.ᲈᛵᲇᛶ : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            ᲁᲀᛵᲀ r11 = new ᲁᲀᛵᲀ();
            r11.ᛴᛱᛲᛵ = r24;
            ArrayList arrayList2 = r0.ᛶᛴᛵᲁ;
            ᛶᛳᛶᛶ r1 = new ᛶᛳᛶᛶ(handler);
            ᛸᛴᲇ r13 = new ᛸᛴᲇ(r11, r1, (byte) 12);
            byte b3 = 2;
            if (objArr4 != true) {
                String str5 = ᛱᛵᛴᛳ.ᛶᛴᛵᲁ(i3, arrayList2);
                Typeface typeface = (Typeface) ᛱᛵᛴᛳ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(str5);
                if (typeface != null) {
                    r1.execute(new ᛲᲀᛱᲁ(b3, r11, typeface, objArr2 == true ? 1 : 0));
                    typefaceBuild2 = typeface;
                } else {
                    ᛴᛳᲇᲇ r2 = new ᛴᛳᲇᲇ(r13, objArr == true ? 1 : 0);
                    synchronized (ᛱᛵᛴᛳ.ᲇᛲᛲᛳ) {
                        ᛶᲀᲈᛳ r3 = ᛱᛵᛴᛳ.ᛸᛲᛵᲁ;
                        ArrayList arrayList3 = (ArrayList) r3.get(str5);
                        if (arrayList3 != null) {
                            arrayList3.add(r2);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(r2);
                            r3.put(str5, arrayList4);
                            ᛴᛴᲇᲀ r4 = new ᛴᛴᲇᲀ(str5, context, arrayList2, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = ᛱᛵᛴᛳ.ᲈᛵᲇᛶ;
                            ᛴᛳᲇᲇ r5 = new ᛴᛳᲇᲇ(str5, b2);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            ᲇᛸᛳᛵ r6 = new ᲇᛸᛳᛵ();
                            r6.ᛲᛲᛸᲈ = r4;
                            r6.ᲁᲈᲁᛶ = r5;
                            r6.ᛸᛳᛱᛷ = handler2;
                            threadPoolExecutor.execute(r6);
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                ᲈᛵᛱᛷ r7 = (ᲈᛵᛱᛷ) arrayList2.get(0);
                ᛵᛳᛲᛵ r8 = ᛱᛵᛴᛳ.ᛶᛴᛵᲁ;
                String str6 = ᛱᛵᛴᛳ.ᛶᛴᛵᲁ(i3, List.of(r7));
                Typeface typeface2 = (Typeface) ᛱᛵᛴᛳ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(str6);
                if (typeface2 != null) {
                    r1.execute(new ᛲᲀᛱᲁ(b3, r11, typeface2, objArr3 == true ? 1 : 0));
                    typefaceBuild2 = typeface2;
                } else if (i6 == -1) {
                    ᛸᛶᲈᛲ r9 = ᛱᛵᛴᛳ.ᲈᛵᲇᛶ(str6, context, List.of(r7), i3);
                    r13.ᛵᛸᛵᛴ(r9);
                    typefaceBuild2 = r9.ᛶᛴᛵᲁ;
                } else {
                    try {
                        try {
                            try {
                                ᛸᛶᲈᛲ r10 = (ᛸᛶᲈᛲ) ᛱᛵᛴᛳ.ᲈᛵᲇᛶ.submit(new ᛴᛴᲇᲀ(str6, context, r7, i3, (byte) 0)).get(i6, TimeUnit.MILLISECONDS);
                                r13.ᛵᛸᛵᛴ(r10);
                                typefaceBuild2 = r10.ᛶᛴᛵᲁ;
                            } catch (ExecutionException e) {
                                throw new RuntimeException(e);
                            }
                        } catch (InterruptedException e2) {
                            throw e2;
                        } catch (TimeoutException unused2) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused3) {
                        ((ᛶᛳᛶᛶ) r13.ᲁᲈᲁᛶ).execute(new ᲈᛳᲈᛳ((ᲁᲀᛵᲀ) r13.ᛲᛲᛸᲈ, -3));
                    }
                }
            }
        } else {
            ᛷᲈᲀᲀ r14 = (ᛷᲈᲀᲀ) r18;
            ᛶᛴᛵᲁ.getClass();
            try {
                FontFamily.Builder builder = null;
                for (ᛳᲁᛲᲇ r15 : r14.ᛶᛴᛵᲁ) {
                    try {
                        try {
                            Font fontBuild = new Font.Builder(resources, r15.ᲇᛸᛵᛶ).setWeight(r15.ᛶᛴᛵᲁ).setSlant(r15.ᲈᛵᲇᛶ ? 1 : 0).setTtcIndex(r15.ᛸᛲᛵᲁ).setFontVariationSettings(r15.ᲇᛲᛲᛳ).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(fontBuild);
                            } else {
                                builder.addFont(fontBuild);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                            if (r24 != null) {
                                if (typefaceBuild2 != null) {
                                    new Handler(Looper.getMainLooper()).post(new ᲈᲈᲁᲀ(r24, typefaceBuild2, b));
                                } else {
                                    r24.ᛶᛴᛵᲁ(-3);
                                }
                            }
                            if (typefaceBuild2 != null) {
                                ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(ᛸᛲᛵᲁ(resources, i, str, i2, i3), typefaceBuild2);
                            }
                            return typefaceBuild2;
                        }
                    } catch (IOException unused4) {
                    }
                }
                if (builder != null) {
                    FontFamily fontFamilyBuild2 = builder.build();
                    typefaceBuild2 = new Typeface.CustomFallbackBuilder(fontFamilyBuild2).setStyle(ᛲᛸᛲᲈ.ᛵᲇᛴᲇ(fontFamilyBuild2, i3).getStyle()).build();
                }
            } catch (Exception e4) {
                e = e4;
            }
            if (r24 != null) {
                if (typefaceBuild2 != null) {
                    new Handler(Looper.getMainLooper()).post(new ᲈᲈᲁᲀ(r24, typefaceBuild2, b));
                } else {
                    r24.ᛶᛴᛵᲁ(-3);
                }
            }
        }
        if (typefaceBuild2 != null) {
            ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(ᛸᛲᛵᲁ(resources, i, str, i2, i3), typefaceBuild2);
        }
        return typefaceBuild2;
    }
}
