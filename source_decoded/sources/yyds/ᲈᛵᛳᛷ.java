package yyds;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛳᛷ implements View.OnClickListener {
    public final String ᛲᛲᛸᲈ;
    public final View ᛴᛱᛲᛵ;
    public Context ᛸᛳᛱᛷ;
    public Method ᲁᲈᲁᛶ;

    public ᲈᛵᛳᛷ(View view, String str) {
        this.ᛴᛱᛲᛵ = view;
        this.ᛲᛲᛸᲈ = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        Method method2 = this.ᲁᲈᲁᛶ;
        if (method2 == null) {
            View view2 = this.ᛴᛱᛲᛵ;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.ᛲᛲᛸᲈ;
                if (context == null) {
                    int id = view2.getId();
                    if (id == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    sb.append(view2.getClass());
                    sb.append(str);
                    throw new IllegalStateException(sb.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.ᲁᲈᲁᛶ = method;
                        this.ᛸᛳᛱᛷ = context;
                        method2 = method;
                        break;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        try {
            method2.invoke(this.ᛸᛳᛱᛷ, view);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e2) {
            throw new IllegalStateException("Could not execute method for android:onClick", e2);
        }
    }
}
