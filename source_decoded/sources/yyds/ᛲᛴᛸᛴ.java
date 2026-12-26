package yyds;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᛸᛴ extends ᛶᛷᛷᛶ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛲᛴᛸᛴ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (obj == null ? true : obj instanceof ᛶᲈᛵᲁ) {
                    return super.contains((ᛶᲈᛵᲁ) obj);
                }
                return false;
            default:
                return ((ᲇᲀᲀᲇ) this.ᛲᛲᛸᲈ).containsValue(obj);
        }
    }

    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection
    public final boolean isEmpty() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛱᛲᛴᛲ(new ᛶᲁᛵᛷ(new ᛵᛴᛲᛷ(ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(this), (byte) 1), new ᛸᛲᲁᲀ((Object) this, (byte) 18)));
            default:
                ᛳᲀᛳᲀ r6 = ((ᲇᲀᲀᲇ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ;
                ᛲᲈᛵ[] r2 = new ᛲᲈᛵ[8];
                for (int i = 0; i < 8; i++) {
                    r2[i] = new ᲇᲈᛳᛴ((byte) 2);
                }
                return new ᛵᛱᛶᛱ(r6, r2);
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
                return ((ᲇᲀᲀᲇ) obj).ᛲᛲᛸᲈ;
        }
    }

    public final ᛶᲈᛵᲁ ᲈᛵᲇᛶ(int i) {
        Matcher matcher = ((ᲀᲈᲈᛴ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ;
        ᲁᛴᛲᲇ r0 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(matcher.start(i), matcher.end(i));
        if (r0.ᛴᛱᛲᛵ >= 0) {
            return new ᛶᲈᛵᲁ(matcher.group(i), r0);
        }
        return null;
    }
}
