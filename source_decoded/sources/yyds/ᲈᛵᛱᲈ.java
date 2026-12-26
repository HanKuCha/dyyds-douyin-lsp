package yyds;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛵᛱᲈ {
    public static final Method ᛶᛴᛵᲁ;
    public static final boolean ᛸᛲᛵᲁ;
    public static final Method ᲇᛲᛲᛳ;
    public static final Method ᲈᛵᲇᛶ;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
            ᛶᛴᛵᲁ = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            ᲈᛵᲇᛶ = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            ᲇᛲᛲᛳ = declaredMethod3;
            declaredMethod3.setAccessible(true);
            ᛸᛲᛵᲁ = true;
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
}
