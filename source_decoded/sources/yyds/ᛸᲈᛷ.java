package yyds;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᲈᛷ {
    public static final ᛴᛸᛲᛶ ᛴᛱᛲᛵ = new ᛴᛸᛲᛶ(new ᲇᛵᛲᛴ(0));
    public static final int ᛲᛲᛸᲈ = -100;
    public static ᲁᛶᛳᲀ ᲁᲈᲁᛶ = null;
    public static ᲁᛶᛳᲀ ᛸᛳᛱᛷ = null;
    public static Boolean ᲀᛵᛵᲁ = null;
    public static boolean ᛷᲈᛸᲀ = false;
    public static final ᲇᛵᲇᛳ ᲁᲈᛳᛸ = new ᲇᛵᲇᛳ(0);
    public static final Object ᛶᛲᲁᲀ = new Object();
    public static final Object ᲁᛱᲇᛳ = new Object();

    public static void ᛸᛲᛵᲁ(ᲇᛷᲀᛳ r3) {
        synchronized (ᛶᛲᲁᲀ) {
            ᲇᛵᲇᛳ r1 = ᲁᲈᛳᛸ;
            r1.getClass();
            ᛲᛵᲇᛵ r2 = new ᛲᛵᲇᛵ(r1);
            while (r2.hasNext()) {
                ᛸᲈᛷ r4 = (ᛸᲈᛷ) ((WeakReference) r2.next()).get();
                if (r4 == r3 || r4 == null) {
                    r2.remove();
                }
            }
        }
    }

    public static boolean ᲈᛵᲇᛶ(Context context) {
        if (ᲀᛵᛵᲁ == null) {
            try {
                int i = ᲀᲈᲇᛴ.ᛴᛱᛲᛵ;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) ᲀᲈᲇᛴ.class), ᛸᲁᲁᛷ.ᛶᛴᛵᲁ() | 128).metaData;
                if (bundle != null) {
                    ᲀᛵᛵᲁ = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                ᲀᛵᛵᲁ = Boolean.FALSE;
            }
        }
        return ᲀᛵᛵᲁ.booleanValue();
    }

    public abstract void ᛲᛲᛸᲈ(int i);

    public abstract void ᛸᛳᛱᛷ(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void ᲀᛵᛵᲁ(CharSequence charSequence);

    public abstract void ᲁᲈᲁᛶ(View view);

    public abstract void ᲇᛲᛲᛳ();

    public abstract boolean ᲇᛸᛵᛶ(int i);
}
