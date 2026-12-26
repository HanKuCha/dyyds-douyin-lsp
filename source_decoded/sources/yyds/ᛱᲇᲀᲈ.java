package yyds;

import android.content.Context;
import android.content.res.AssetManager;
import android.view.LayoutInflater;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᲇᲀᲈ {
    public static String ᛶᛴᛵᲁ = "";
    public static final WeakHashMap ᲈᛵᲇᛶ = new WeakHashMap();

    public static LayoutInflater ᛶᛴᛵᲁ(Context context) {
        if (!ᛶᛴᛵᲁ.isEmpty()) {
            try {
                AssetManager assets = context.getResources().getAssets();
                WeakHashMap weakHashMap = ᲈᛵᲇᛶ;
                if (!weakHashMap.containsKey(assets)) {
                    Method declaredMethod = AssetManager.class.getDeclaredMethod("addAssetPath", String.class);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(assets, ᛶᛴᛵᲁ);
                    weakHashMap.put(assets, Boolean.TRUE);
                }
            } catch (Exception unused) {
            }
        }
        ᲈᛳᛷᲁ r0 = new ᲈᛳᛷᲁ(context);
        return LayoutInflater.from(r0).cloneInContext(r0);
    }
}
