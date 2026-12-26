package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛷᛱᛷ extends ᲀᛶᛲᲀ implements ᛷᲁᲈᲈ {
    public ᛲᛲᛷ ᛶᛲᲁᲀ;
    public final int ᛷᲈᛸᲀ;
    public final ᛷᲁᲈᲈ ᛸᛳᛱᛷ;
    public final ᲁᲇᛷᛱ ᲀᛵᛵᲁ;
    public ᲁᲇᛷᛱ ᲁᲈᛳᛸ;

    public ᛶᛷᛱᛷ(ᛷᲁᲈᲈ r3, ᲁᲇᛷᛱ r4) {
        super(ᲇᲀᛵᛱ.ᲁᲈᲁᛶ, ᛲᛲᲈᛶ.ᛴᛱᛲᛵ);
        this.ᛸᛳᛱᛷ = r3;
        this.ᲀᛵᛵᲁ = r4;
        this.ᛷᲈᛸᲀ = ((Number) r4.ᲇᛸᛵᛶ(0, new ᲈᛲᲀᲇ((byte) 25))).intValue();
    }

    @Override // yyds.ᛲᛲᛷᛲ, yyds.ᛵᲇᲀᛱ
    public final ᛵᲇᲀᛱ ᛲᛲᛸᲈ() {
        ᛲᛲᛷ r1 = this.ᛶᛲᲁᲀ;
        if (r1 instanceof ᛵᲇᲀᛱ) {
            return (ᛵᲇᲀᛱ) r1;
        }
        return null;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th != null) {
            this.ᲁᲈᛳᛸ = new ᛷᛸᲁᛵ(th, ᛶᛴᛵᲁ());
        }
        ᛲᛲᛷ r3 = this.ᛶᛲᲁᲀ;
        if (r3 != null) {
            r3.ᛷᲈᛸᲀ(obj);
        }
        return ᛱᲇᛶ.ᛴᛱᛲᛵ;
    }

    public final Object ᛵᛷᛶ(ᛲᛲᛷ r10, Object obj) {
        ᲁᲇᛷᛱ r0 = r10.ᛶᛴᛵᲁ();
        ᛳᛲᛵᲁ.ᛴᛱᛲᛵ(r0);
        ᲁᲇᛷᛱ r1 = this.ᲁᲈᛳᛸ;
        if (r1 != r0) {
            byte b = 10;
            int i = 0;
            if (r1 instanceof ᛷᛸᲁᛵ) {
                String str = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((ᛷᛸᲁᛵ) r1).ᛲᛲᛸᲈ + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                List list = ᛷᛶᲈᛳ.ᲈᛴᛸᲀ(str);
                ArrayList<String> arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList, 10));
                for (String str2 : arrayList) {
                    int length = str2.length();
                    int length2 = 0;
                    while (true) {
                        if (length2 >= length) {
                            length2 = -1;
                            break;
                        }
                        if (!ᛶᛸᛵᛶ.ᛱᛸᛷᛸ(str2.charAt(length2))) {
                            break;
                        }
                        length2++;
                    }
                    if (length2 == -1) {
                        length2 = str2.length();
                    }
                    arrayList2.add(Integer.valueOf(length2));
                }
                Integer num = (Integer) ᲈᛴᛱᛵ.ᛵᛵᛴ(arrayList2);
                int iIntValue = num != null ? num.intValue() : 0;
                int length3 = str.length();
                list.size();
                int i2 = ᛸᲁᛴᛵ.ᛵᛷᛶ(list);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : list) {
                    int i3 = i + 1;
                    if (i < 0) {
                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                        throw null;
                    }
                    String str3 = (String) obj3;
                    String str4 = ((i == 0 || i == i2) && ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) ? null : ᛷᛶᲈᛳ.ᛶᛱᛸᛲ(iIntValue, str3);
                    if (str4 != null) {
                        arrayList3.add(str4);
                    }
                    i = i3;
                }
                StringBuilder sb = new StringBuilder(length3);
                ᲈᛴᛱᛵ.ᛸᲀᲇᛲ(arrayList3, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) r0.ᲇᛸᛵᛶ(0, new ᲁᲈᛳᛸ(this, b))).intValue() != this.ᛷᲈᛸᲀ) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.ᲀᛵᛵᲁ + ",\n\t\tbut emission happened in " + r0 + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.ᲁᲈᛳᛸ = r0;
        }
        this.ᛶᛲᲁᲀ = r10;
        Object obj4 = ᲈᛴᛴᛴ.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(this.ᛸᛳᛱᛷ, obj, this);
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj4, ᛱᲇᛶ.ᛴᛱᛲᛵ)) {
            this.ᛶᛲᲁᲀ = null;
        }
        return obj4;
    }

    @Override // yyds.ᲀᛶᛲᲀ, yyds.ᛲᛲᛷ
    public final ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        ᲁᲇᛷᛱ r0 = this.ᲁᲈᛳᛸ;
        return r0 == null ? ᛲᛲᲈᛶ.ᛴᛱᛲᛵ : r0;
    }

    @Override // yyds.ᛷᲁᲈᲈ
    public final Object ᛸᛲᛵᲁ(Object obj, ᛲᛲᛷ r3) {
        try {
            Object obj2 = ᛵᛷᛶ(r3, obj);
            return obj2 == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj2 : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        } catch (Throwable th) {
            this.ᲁᲈᛳᛸ = new ᛷᛸᲁᛵ(th, r3.ᛶᛴᛵᲁ());
            throw th;
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final StackTraceElement ᲁᛱᲇᛳ() {
        return null;
    }
}
