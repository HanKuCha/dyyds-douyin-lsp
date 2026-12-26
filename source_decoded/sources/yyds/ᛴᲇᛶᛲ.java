package yyds;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲇᛶᛲ extends ᛲᛸᛲᲈ {
    @Override // yyds.ᛲᛸᛲᲈ
    public final Font ᲇᲈᛷᲈ(ᛳᛳᛶ r4) {
        Font font;
        Uri uri = r4.ᛶᛴᛵᲁ;
        boolean zEquals = Objects.equals(uri.getScheme(), "systemfont");
        String str = r4.ᲇᛸᛵᛶ;
        String authority = zEquals ? uri.getAuthority() : null;
        if (authority != null) {
            Typeface typefaceCreate = Typeface.create(authority, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                typefaceCreate = null;
            }
            if (typefaceCreate != null && (font = ᛲᲁᛸ.ᛴᛱᛲᛵ(typefaceCreate)) != null) {
                if (TextUtils.isEmpty(str)) {
                    return font;
                }
                try {
                    return new Font.Builder(font).setFontVariationSettings(str).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
        }
        return null;
    }
}
