package yyds;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛴᛲ implements Iterator, ᛸᛱᛳᛸ {
    public Iterator ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Object ᲁᲈᲁᛶ;

    public ᛱᛲᛴᛲ(ᛶᲁᛵᛷ r2) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = r2.ᛶᛴᛵᲁ.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return this.ᛲᛲᛸᲈ.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛶᲁᛵᛷ) obj).ᲈᛵᲇᛶ.ᲁᲈᲁᛶ(this.ᛲᛲᛸᲈ.next());
            default:
                Object next = this.ᛲᛲᛸᲈ.next();
                ArrayList arrayList = (ArrayList) obj;
                View view = (View) next;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                ᲈᛴᛸᲀ r3 = viewGroup != null ? new ᲈᛴᛸᲀ(viewGroup, (byte) 2) : null;
                if (r3 != null && r3.hasNext()) {
                    arrayList.add(this.ᛲᛲᛸᲈ);
                    this.ᛲᛲᛸᲈ = r3;
                    return next;
                }
                while (!this.ᛲᛲᛸᲈ.hasNext() && !arrayList.isEmpty()) {
                    this.ᛲᛲᛸᲈ = (Iterator) ᲈᛴᛱᛵ.ᛶᛵᛵᛷ(arrayList);
                    if (arrayList.isEmpty()) {
                        ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("List is empty.");
                        return null;
                    }
                    arrayList.remove(ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList));
                }
                return next;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ᛱᛲᛴᛲ(ᲈᛴᛸᲀ r2) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᲁᲈᲁᛶ = new ArrayList();
        this.ᛲᛲᛸᲈ = r2;
    }
}
