package yyds;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲈᛴᛸᲀ implements Iterator, ᛸᛱᛳᛸ {
    public int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᛴᛸᲀ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return this.ᛲᛲᛸᲈ < ((ᲇᛴᲈᲈ) obj).ᛶᛴᛵᲁ();
            case 1:
                return this.ᛲᛲᛸᲈ < ((Object[]) obj).length;
            default:
                return this.ᛲᛲᛸᲈ < ((ViewGroup) obj).getChildCount();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (!hasNext()) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                int i = this.ᛲᛲᛸᲈ;
                this.ᛲᛲᛸᲈ = i + 1;
                return ((ᲇᛴᲈᲈ) obj).get(i);
            case 1:
                try {
                    int i2 = this.ᛲᛲᛸᲈ;
                    this.ᛲᛲᛸᲈ = i2 + 1;
                    return ((Object[]) obj)[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.ᛲᛲᛸᲈ--;
                    ᛶᲀᲁᛲ.ᲁᛵᲀᛵ(e.getMessage());
                    return null;
                }
            default:
                int i3 = this.ᛲᛲᛸᲈ;
                this.ᛲᛲᛸᲈ = i3 + 1;
                View childAt = ((ViewGroup) obj).getChildAt(i3);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ViewGroup viewGroup = (ViewGroup) this.ᲁᲈᲁᛶ;
                int i = this.ᛲᛲᛸᲈ - 1;
                this.ᛲᛲᛸᲈ = i;
                viewGroup.removeViewAt(i);
                return;
        }
    }
}
