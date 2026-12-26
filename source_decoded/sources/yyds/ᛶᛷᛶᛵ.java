package yyds;

import android.os.Build;
import android.util.Log;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛷᛶᛵ {
    public static WeakHashMap ᛶᛴᛵᲁ;
    public static final ᲈᛲᛷᛳ ᲈᛵᲇᛶ = new ᲈᛲᛷᛳ();
    public static final ᛸᛳᛳᛸ ᲇᛲᛲᛳ = new ᛸᛳᛳᛸ();

    public static ᲀᲀᛴᛱ ᛶᛴᛵᲁ(View view) {
        WeakHashMap weakHashMap = ᛶᛴᛵᲁ;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            ᛶᛴᛵᲁ = weakHashMap;
        }
        ᲀᲀᛴᛱ r0 = (ᲀᲀᛴᛱ) weakHashMap.get(view);
        if (r0 != null) {
            return r0;
        }
        ᲀᲀᛴᛱ r1 = new ᲀᲀᛴᛱ(view);
        ᛶᛴᛵᲁ.put(view, r1);
        return r1;
    }

    public static void ᛸᛲᛵᲁ(View view, ᛳᛷᲀᛵ r2) {
        if (r2 == null && (ᛷᛷᲁ.ᛶᛴᛵᲁ(view) instanceof ᛲᛵᛱᛲ)) {
            r2 = new ᛳᛷᲀᛵ();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(r2 == null ? null : r2.ᛲᛲᛸᲈ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ᛶᲀᛵᲈ ᲇᛲᛲᛳ(View view, ᛶᲀᛵᲈ r4) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + r4 + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return ᛵᛲᛲᛳ.ᲈᛵᲇᛶ(view, r4);
        }
        ᲁᛷᲇᲁ r0 = (ᲁᛷᲇᲁ) view.getTag(1711867085);
        ᲇᛳᲇᛲ r1 = ᲈᛵᲇᛶ;
        if (r0 == null) {
            if (view instanceof ᲇᛳᲇᛲ) {
                r1 = (ᲇᛳᲇᛲ) view;
            }
            return r1.ᛶᛴᛵᲁ(r4);
        }
        ᛶᲀᛵᲈ r5 = ᲁᛷᲇᲁ.ᛶᛴᛵᲁ(view, r4);
        if (r5 == null) {
            return null;
        }
        if (view instanceof ᲇᛳᲇᛲ) {
            r1 = (ᲇᛳᲇᛲ) view;
        }
        return r1.ᛶᛴᛵᲁ(r5);
    }

    public static void ᲇᛸᛵᛶ(View view, CharSequence charSequence) {
        ᲇᛲᛶᲇ.ᛸᛲᛵᲁ(view, charSequence);
        ᛸᛳᛳᛸ r0 = ᲇᛲᛲᛳ;
        if (charSequence == null) {
            r0.ᛴᛱᛲᛵ.remove(view);
            view.removeOnAttachStateChangeListener(r0);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(r0);
        } else {
            r0.ᛴᛱᛲᛵ.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(r0);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(r0);
            }
        }
    }

    public static String[] ᲈᛵᲇᛶ(ᲇᛶᛵᛴ r2) {
        return Build.VERSION.SDK_INT >= 31 ? ᛵᛲᛲᛳ.ᛶᛴᛵᲁ(r2) : (String[]) r2.getTag(1711867086);
    }
}
