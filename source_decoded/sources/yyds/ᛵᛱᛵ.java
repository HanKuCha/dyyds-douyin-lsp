package yyds;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛵᛱᛵ implements ᲀᛴᲁᛴ, ᲀᛲᛷᛴ, ᲇᛸᲀᛸ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛵᛱᛵ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // yyds.ᲇᛸᲀᛸ
    public final Object get() {
        return new ᲀᛶᲇᛱ((com.bumptech.glide.ᛶᛴᛵᲁ) this.ᛲᛲᛸᲈ);
    }

    @Override // yyds.ᲀᛲᛷᛴ
    public final void ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r1) {
        ᲀᛷᛷᛱ.ᛷᲈᛸᲀ((ᛲᲁᲇᛱ) this.ᛲᛲᛸᲈ, null);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    public final boolean ᛸᛲᛵᲁ(MotionEvent motionEvent) {
        ᛶᛶᛳᛱ r6 = (ᛶᛶᛳᛱ) this.ᛲᛲᛸᲈ;
        View view = r6.ᲀᛵᛵᲁ;
        if (!r6.ᲁᲈᛳᛸ) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Rect rect = r6.ᛶᛴᛵᲁ();
        int action = motionEvent.getAction();
        if (action == 0) {
            r6.ᲁᛱᲇᛳ = x;
            r6.ᛲᛴᲁᛷ = y;
            if (view.getAlpha() > 0.0f && r6.ᛸᛲᛵᲁ(view, x, y)) {
                r6.ᛵᛷᛶ = y;
                r6.ᛸᛳᛶᲁ = r6.ᛶᛲᲁᲀ;
                r6.ᛲᛲᛸᲈ(true);
            }
        } else if (action == 1) {
            r6.ᛲᛲᛸᲈ(false);
        } else if (action == 2) {
            if (!r6.ᲁᛵᲀᛵ && r6.ᛸᛲᛵᲁ(r6.ᛸᛳᛱᛷ, r6.ᲁᛱᲇᛳ, r6.ᛲᛴᲁᛷ) && Math.abs(y - r6.ᛲᛴᲁᛷ) > r6.ᲈᛵᲇᛶ) {
                if (r6.ᛸᛲᛵᲁ(view, r6.ᲁᛱᲇᛳ, r6.ᛲᛴᲁᛷ)) {
                    r6.ᛵᛷᛶ = r6.ᲇᲈᛱᛵ;
                    r6.ᛸᛳᛶᲁ = r6.ᛶᛲᲁᲀ;
                } else {
                    r6.ᛵᛷᛶ = y;
                    int i = (int) ((y - rect.top) - (r6.ᲁᲈᲁᛶ / 2.0f));
                    r6.ᛸᛳᛶᲁ = i;
                    r6.ᛴᛱᛲᛵ(i);
                }
                r6.ᛲᛲᛸᲈ(true);
            }
            if (r6.ᲁᛵᲀᛵ) {
                r6.ᛴᛱᛲᛵ(r6.ᛸᛳᛶᲁ + ((int) (y - r6.ᛵᛷᛶ)));
            }
        } else if (action == 3) {
            r6.ᛲᛲᛸᲈ(false);
        }
        r6.ᲇᲈᛱᛵ = y;
        return r6.ᲁᛵᲀᛵ;
    }

    public final void ᲇᛲᛲᛳ() {
        ᛶᲀᲇᲁ r8 = (ᛶᲀᲇᲁ) this.ᛲᛲᛸᲈ;
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            List list = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ;
            ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
            boolean z = false;
            for (Object obj : list) {
                boolean z2 = true;
                if (!z && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, r8)) {
                    z = true;
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(obj);
                }
            }
            ᛲᲁᲈᲇ.ᲁᲈᲁᛶ = arrayList;
        }
    }

    @Override // yyds.ᲀᛴᲁᛴ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Constructor constructor = (Constructor) obj;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e) {
                    ᛳᛴᛱᛸ r0 = ᛴᛱᛱᛸ.ᛶᛴᛵᲁ;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
                } catch (InstantiationException e2) {
                    throw new RuntimeException("Failed to invoke constructor '" + ᛴᛱᛱᛸ.ᲈᛵᲇᛶ(constructor) + "' with no args", e2);
                } catch (InvocationTargetException e3) {
                    throw new RuntimeException("Failed to invoke constructor '" + ᛴᛱᛱᛸ.ᲈᛵᲇᛶ(constructor) + "' with no args", e3.getCause());
                }
            default:
                Class cls = (Class) obj;
                try {
                    return ᲈᛷᛸᲀ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(cls);
                } catch (Exception e4) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e4);
                }
        }
    }
}
