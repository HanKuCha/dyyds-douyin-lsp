package yyds;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public class ᛲᛸᛲᲈ implements ᛵᛳᛷᛷ, ᲈᲈᛷᛱ, ᛷᲇᲀᲀ, ᛳᛶᛲ, ᛷᛴᲇ, ᲈᛵᲈᲈ, ᛳᛶᛲᛱ, ᛴᲀᛴᛸ, ᛱᲇᛷᛷ, ᛱᲁᛴᲇ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public ᛲᛸᛲᲈ() {
        this.ᛴᛱᛲᛵ = (byte) 17;
    }

    public static int ᛳᲈᲁᛲ(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public static Font ᛵᲇᛴᲇ(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int i2 = ᛳᲈᲁᛲ(fontStyle, font.getStyle());
        for (int i3 = 1; i3 < fontFamily.getSize(); i3++) {
            Font font2 = fontFamily.getFont(i3);
            int i4 = ᛳᲈᲁᛲ(fontStyle, font2.getStyle());
            if (i4 < i2) {
                font = font2;
                i2 = i4;
            }
        }
        return font;
    }

    @Override // yyds.ᛴᲀᛴᛸ
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // yyds.ᛴᲀᛴᛸ
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 13:
                int iHashCode = hashCode();
                ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(16);
                return "CreationExtras.Key@" + Integer.toString(iHashCode, 16) + "<" + ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᛷᛵᲇᲁ.class).ᲇᛲᛲᛳ() + ">";
            case 19:
                int iHashCode2 = hashCode();
                ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(16);
                return "CreationExtras.Key@" + Integer.toString(iHashCode2, 16) + "<" + ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Application.class).ᲇᛲᛲᛳ() + ">";
            default:
                return super.toString();
        }
    }

    @Override // yyds.ᛱᲁᛴᲇ
    public final void ᛵᛷᛶ(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // yyds.ᲈᛵᲈᲈ
    public final void ᛶᛱᛳᛸ() {
    }

    public final Typeface ᛶᛲᲁᲀ(Context context, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamily = ᛸᛴᲈᛳ((ᛳᛳᛶ[]) list.get(0), contentResolver);
            if (fontFamily == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamily);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily fontFamily2 = ᛸᛴᲈᛳ((ᛳᛳᛶ[]) list.get(i2), contentResolver);
                if (fontFamily2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamily2);
                }
            }
            return customFallbackBuilder.setStyle(ᛵᲇᛴᲇ(fontFamily, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // yyds.ᛵᛳᛷᛷ
    public final Class ᛶᛴᛵᲁ() {
        return InputStream.class;
    }

    @Override // yyds.ᛳᛶᛲᛱ
    public final void ᛸᛲᛵᲁ(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    public final void ᛸᛳᛱᛷ(ᛷᛱᲁᛵ r4, Object obj) {
        ᛲᲁᛶᛱ r5 = (ᛲᲁᛶᛱ) obj;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-421061958569984L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-421104908242944L);
        String str = r5.ᛶᛴᛵᲁ;
        r4.ᲈᛵᲇᛶ(1, str);
        r4.ᲈᛵᲇᛶ(2, r5.ᲈᛵᲇᛶ);
        r4.ᲈᛵᲇᛶ(3, r5.ᲇᛲᛲᛳ);
        r4.ᲈᛵᲇᛶ(4, r5.ᛸᛲᛵᲁ);
        r4.ᲈᛵᲇᛶ(5, r5.ᲇᛸᛵᛶ);
        r4.ᲈᛵᲇᛶ(6, r5.ᛴᛱᛲᛵ);
        r4.ᲁᛵᲀᛵ(7, r5.ᛲᛲᛸᲈ);
        r4.ᲁᛵᲀᛵ(8, r5.ᲁᲈᲁᛶ);
        String str2 = r5.ᛸᛳᛱᛷ;
        if (str2 == null) {
            r4.ᛸᛳᛱᛷ(9);
        } else {
            r4.ᲈᛵᲇᛶ(9, str2);
        }
        String str3 = r5.ᲀᛵᛵᲁ;
        if (str3 == null) {
            r4.ᛸᛳᛱᛷ(10);
        } else {
            r4.ᲈᛵᲇᛶ(10, str3);
        }
        String str4 = r5.ᛷᲈᛸᲀ;
        if (str4 == null) {
            r4.ᛸᛳᛱᛷ(11);
        } else {
            r4.ᲈᛵᲇᛶ(11, str4);
        }
        String str5 = r5.ᲁᲈᛳᛸ;
        if (str5 == null) {
            r4.ᛸᛳᛱᛷ(12);
        } else {
            r4.ᲈᛵᲇᛶ(12, str5);
        }
        r4.ᲈᛵᲇᛶ(13, str);
    }

    public final FontFamily ᛸᛴᲈᛳ(ᛳᛳᛶ[] r10, ContentResolver contentResolver) {
        Font fontBuild;
        FontFamily.Builder builder = null;
        for (ᛳᛳᛶ r4 : r10) {
            if (Objects.equals(r4.ᛶᛴᛵᲁ.getScheme(), "systemfont")) {
                fontBuild = ᲇᲈᛷᲈ(r4);
            } else {
                try {
                    Uri uri = r4.ᛶᛴᛵᲁ;
                    String str = r4.ᲇᛸᛵᛶ;
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        fontBuild = null;
                    } else {
                        try {
                            Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(r4.ᲇᛲᛲᛳ).setSlant(r4.ᛸᛲᛵᲁ ? 1 : 0).setTtcIndex(r4.ᲈᛵᲇᛶ);
                            if (!TextUtils.isEmpty(str)) {
                                ttcIndex.setFontVariationSettings(str);
                            }
                            fontBuild = ttcIndex.build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                    fontBuild = null;
                }
            }
            if (fontBuild != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontBuild);
                } else {
                    builder.addFont(fontBuild);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    @Override // yyds.ᲈᲈᛷᛱ
    public final void ᲀᛵᛵᲁ(String str, StringBuilder sb) {
        try {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '\f') {
                    sb.append("\\f");
                } else if (cCharAt == '\r') {
                    sb.append("\\r");
                } else if (cCharAt == '\"') {
                    sb.append("\\\"");
                } else if (cCharAt != '\\') {
                    switch (cCharAt) {
                        case '\b':
                            sb.append("\\b");
                            break;
                        case '\t':
                            sb.append("\\t");
                            break;
                        case '\n':
                            sb.append("\\n");
                            break;
                        default:
                            if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                sb.append(cCharAt);
                            } else {
                                sb.append("\\u");
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                sb.append("0123456789ABCDEF".charAt(cCharAt & 15));
                            }
                            break;
                    }
                } else {
                    sb.append("\\\\");
                }
            }
        } catch (IOException unused) {
            throw new RuntimeException("Impossible Exception");
        }
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r3) {
        return new ᛸᛳᲇᛷ(r3.ᛲᛲᛸᲈ(Uri.class, ParcelFileDescriptor.class), (byte) 0);
    }

    @Override // yyds.ᛳᛶᛲᛱ
    public final void ᲁᲈᛳᛸ() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // yyds.ᛳᛶᛲ
    public final Object ᲁᲈᲁᛶ() {
        return new ᛱᛲᛳᛷ();
    }

    @Override // yyds.ᛵᛳᛷᛷ
    public final void ᲇᛲᛲᛳ(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    @Override // yyds.ᛷᛴᲇ
    public final ᲈᛲᛶᛱ ᲇᛸᛵᛶ(String str) {
        return ᲁᛴᲀᛸ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛵᛳᛷᛷ
    public final Object ᲇᲈᛱᛵ(File file) {
        return new FileInputStream(file);
    }

    public Font ᲇᲈᛷᲈ(ᛳᛳᛶ r1) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    @Override // yyds.ᛱᲁᛴᲇ
    public final void ᲈᛶᛱᛳ(MediaExtractor mediaExtractor, Object obj) throws IOException {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    public /* synthetic */ ᛲᛸᛲᲈ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }
}
