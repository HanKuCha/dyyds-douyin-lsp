package yyds;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᛷᛱ extends ᲇᛴᲈᲈ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛱᛳᛷᛱ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                String strGroup = ((ᲀᲈᲈᛴ) obj).ᛶᛴᛵᲁ.group(i);
                return strGroup == null ? "" : strGroup;
            default:
                List list = (List) obj;
                if (i >= 0 && i <= ᛸᲁᛴᛵ.ᛵᛷᛶ(this)) {
                    return list.get(ᛸᲁᛴᛵ.ᛵᛷᛶ(this) - i);
                }
                StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("Element index ", i, " must be in range [");
                sb.append(new ᲁᛴᛲᲇ(0, ᛸᲁᛴᛵ.ᛵᛷᛶ(this), 1));
                sb.append("].");
                throw new IndexOutOfBoundsException(sb.toString());
        }
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                return new ᲁᛸᛵᛷ(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final ListIterator listIterator() {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                return new ᲁᛸᛵᛷ(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // yyds.ᛶᛷᛷᛶ
    public final int ᛶᛴᛵᲁ() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲀᲈᲈᛴ) obj).ᛶᛴᛵᲁ.groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                return new ᲁᛸᛵᛷ(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
