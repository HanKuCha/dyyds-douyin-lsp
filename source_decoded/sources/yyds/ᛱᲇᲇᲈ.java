package yyds;

import android.content.Context;
import android.content.res.Resources;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᲇᲇᲈ {
    public static volatile WeakReference ᛶᛴᛵᲁ = null;
    public static int ᛷᲈᛸᲀ = 1;
    public static boolean ᛸᛲᛵᲁ = true;
    public static int ᲁᲈᛳᛸ = 1;
    public static ᛶᛷᛵᛴ ᲇᛲᛲᛳ;
    public static final ᲁᛳᲀᛸ ᲈᛵᲇᛶ = new ᲁᛳᲀᛸ((byte) 7);
    public static final int ᲇᛸᛵᛶ = (int) ((35.0f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    public static final String[] ᛴᛱᛲᛵ = {"com.bytedance.sdk.openadsdk.stub.activity", "com.mobile.auth.gatewayauth", "com.google.android.gms.ads"};
    public static final int ᛲᛲᛸᲈ = -1;
    public static final int ᲁᲈᲁᛶ = -1;
    public static final int ᛸᛳᛱᛷ = -1;
    public static final boolean ᲀᛵᛵᲁ = true;

    public static Context ᛶᛴᛵᲁ() {
        WeakReference weakReference = ᛶᛴᛵᲁ;
        if (weakReference == null) {
            return null;
        }
        return (Context) weakReference.get();
    }
}
