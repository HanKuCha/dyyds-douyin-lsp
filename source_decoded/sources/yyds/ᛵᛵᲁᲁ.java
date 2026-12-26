package yyds;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛵᲁᲁ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public static final ᛵᛵᲁᲁ ᛲᛴᲁᛷ;
    public static final ᛵᛵᲁᲁ ᛶᛲᲁᲀ;
    public static final ᛵᛵᲁᲁ ᛷᲈᛸᲀ;
    public static final ᛵᛵᲁᲁ ᛸᛳᛱᛷ;
    public static final ᛵᛵᲁᲁ ᲀᛵᛵᲁ;
    public static final ᛵᛵᲁᲁ ᲁᛱᲇᛳ;
    public static final ᛵᛵᲁᲁ ᲁᲈᛳᛸ;
    public static final ᛵᛵᲁᲁ ᲁᲈᲁᛶ;
    public final /* synthetic */ byte ᛲᛲᛸᲈ;

    static {
        int i = 1;
        ᲁᲈᲁᛶ = new ᛵᛵᲁᲁ(i, (byte) 0);
        ᛸᛳᛱᛷ = new ᛵᛵᲁᲁ(i, (byte) 1);
        ᲀᛵᛵᲁ = new ᛵᛵᲁᲁ(i, (byte) 2);
        ᛷᲈᛸᲀ = new ᛵᛵᲁᲁ(i, (byte) 3);
        ᲁᲈᛳᛸ = new ᛵᛵᲁᲁ(i, (byte) 4);
        ᛶᛲᲁᲀ = new ᛵᛵᲁᲁ(i, (byte) 5);
        ᲁᛱᲇᛳ = new ᛵᛵᲁᲁ(i, (byte) 6);
        ᛲᛴᲁᛷ = new ᛵᛵᲁᲁ(i, (byte) 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛵᲁᲁ(int i) {
        super(1);
        this.ᛲᛲᛸᲈ = (byte) 10;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return r2;
            case 1:
                return r2;
            case 2:
                throw null;
            case 3:
                ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(obj);
                throw null;
            case 4:
                return r2;
            case 5:
                throw null;
            case 6:
                Object parent = ((View) obj).getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 7:
                Object tag = ((View) obj).getTag(1711867433);
                if (tag instanceof ᛱᲀᛲᛶ) {
                    return (ᛱᲀᛲᛶ) tag;
                }
                return null;
            case 8:
                return new ᛷᲀᲈᛶ(((long) Integer.valueOf((int) (((ᛸᲇᛵᛶ) obj).ᛶᛴᛵᲁ & 4294967295L)).intValue()) & 4294967295L);
            case 9:
                return new ᛷᲀᲈᛶ(((long) Integer.valueOf((int) (((ᛸᲇᛵᛶ) obj).ᛶᛴᛵᲁ & 4294967295L)).intValue()) & 4294967295L);
            case 10:
                return Boolean.valueOf(((ᛴᛵᛳᛷ) obj).ᛸᛸᛶᲈ());
            default:
                ᛸᛷᲀᲈ.ᛶᛴᛵᲁ((ᛳᛷᛴᛱ) obj);
                return r2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛵᛵᲁᲁ(int i, byte b) {
        super(i);
        this.ᛲᛲᛸᲈ = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛵᛵᲁᲁ(Object obj, byte b) {
        super(1);
        this.ᛲᛲᛸᲈ = b;
    }
}
