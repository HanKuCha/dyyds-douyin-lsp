package yyds;

import android.graphics.Rect;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛶᛱᲇ {
    public final String ᛶᛴᛵᲁ;
    public final Rect ᛸᛲᛵᲁ;
    public final Rect ᲇᛲᛲᛳ;
    public final WeakReference ᲈᛵᲇᛶ;

    public ᛵᛶᛱᲇ(String str, WeakReference weakReference, Rect rect, Rect rect2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-920734158819328L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-920751338688512L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-920781403459584L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-920828648099840L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = weakReference;
        this.ᲇᛲᛲᛳ = rect;
        this.ᛸᛲᛵᲁ = rect2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛶᛱᲇ)) {
            return false;
        }
        ᛵᛶᛱᲇ r3 = (ᛵᛶᛱᲇ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-921034806530048L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -921086346137600L);
        ᲁᛸᛵᛴ.ᛸᛳᛶᲁ(sb, this.ᲈᛵᲇᛶ, -921129295810560L);
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-921189425352704L));
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(')');
        return sb.toString();
    }
}
