package yyds;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲇᛸᛵ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᲁᛸᛲᛶ ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ File ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛲᲇᛸᛵ(ᲁᛸᛲᛶ r1, File file, ᛲᛲᛷ r3, byte b) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = r1;
        this.ᲁᲈᛳᛸ = file;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws Throwable {
        long jLongValue;
        byte b = this.ᲀᛵᛵᲁ;
        File file = this.ᲁᲈᛳᛸ;
        ᲁᛸᛲᛶ r6 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                Long l = r6.ᲀᛱᛶ;
                if (l == null) {
                    jLongValue = r6.ᛸᛳᛱᛷ(file);
                } else {
                    if (l.longValue() <= 0) {
                        l = null;
                    }
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = r6.ᛸᛳᛱᛷ(file);
                    }
                }
                return new Long(jLongValue);
            case 1:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return new Long(r6.ᛸᛳᛱᛷ(file));
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return new Long(r6.ᛸᛳᛱᛷ(file));
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 1:
                break;
        }
        return ((ᛲᲇᛸᛵ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        byte b = this.ᲀᛵᛵᲁ;
        File file = this.ᲁᲈᛳᛸ;
        ᲁᛸᛲᛶ r2 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛲᲇᛸᛵ(r2, file, r4, (byte) 0);
            case 1:
                return new ᛲᲇᛸᛵ(r2, file, r4, (byte) 1);
            default:
                return new ᛲᲇᛸᛵ(r2, file, r4, (byte) 2);
        }
    }
}
