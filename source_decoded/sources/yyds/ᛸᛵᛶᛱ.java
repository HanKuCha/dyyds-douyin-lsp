package yyds;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛵᛶᛱ implements ᛷᲀᲁ {
    public static final ᛸᲈᛴᛸ ᲈᛵᲇᛶ = new ᛸᲈᛴᛸ("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, ᛸᲈᛴᛸ.ᲇᛸᛵᛶ);
    public final Context ᛶᛴᛵᲁ;

    public ᛸᛵᛶᛱ(Context context) {
        this.ᛶᛴᛵᲁ = context.getApplicationContext();
    }

    @Override // yyds.ᛷᲀᲁ
    public final boolean ᛶᛴᛵᲁ(Object obj, ᛲᛷᛴᛶ r2) {
        String scheme = ((Uri) obj).getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    public final ᛳᛶᛴᲁ ᲇᛲᛲᛳ(Uri uri, ᛲᛷᛴᛶ r10) {
        Context contextCreatePackageContext;
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            ᛶᲀᲁᛲ.ᛸᛳᛱᛷ(uri, "Package name for ", " is null or empty");
            return null;
        }
        Context context = this.ᛶᛴᛵᲁ;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e) {
                if (!authority.contains(context.getPackageName())) {
                    throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
                }
                contextCreatePackageContext = context;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(uri, "Failed to find resource id for: ");
                return null;
            }
        } else {
            if (pathSegments.size() != 1) {
                ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(uri, "Unrecognized Uri format: ");
                return null;
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e2) {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e2);
            }
        }
        Resources.Theme theme = authority.equals(context.getPackageName()) ? (Resources.Theme) r10.ᲇᛲᛲᛳ(ᲈᛵᲇᛶ) : null;
        Drawable drawable = theme == null ? ᛷᛴᛱᲀ.ᛵᛷᛶ(context, contextCreatePackageContext, identifier, null) : ᛷᛴᛱᲀ.ᛵᛷᛶ(context, context, identifier, theme);
        if (drawable != null) {
            return new ᲈᛳᲁᛸ(drawable, (byte) 1);
        }
        return null;
    }

    @Override // yyds.ᛷᲀᲁ
    public final /* bridge */ /* synthetic */ ᛳᛶᛴᲁ ᲈᛵᲇᛶ(Object obj, int i, int i2, ᛲᛷᛴᛶ r4) {
        return ᲇᛲᛲᛳ((Uri) obj, r4);
    }
}
