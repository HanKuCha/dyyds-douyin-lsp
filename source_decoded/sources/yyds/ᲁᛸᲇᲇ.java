package yyds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᲇᲇ extends ᲇᲇᛴ implements ᛶᲀᲇᲁ {
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ Iterator ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public /* synthetic */ ᛲᛲᛷ ᲁᲈᛳᛸ;
    public Iterator ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᛸᲇᲇ(Iterator it, ᛲᛲᛷ r2) {
        super(r2);
        this.ᛶᛲᲁᲀ = it;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        ᛳᛳᛴᛸ r9;
        ᲈᛴᛳᛲ r1 = (ᲈᛴᛳᛲ) this.ᲁᲈᛳᛸ;
        byte b = this.ᛷᲈᛸᲀ;
        boolean z = true;
        ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        i4 = this.ᲀᛵᛵᲁ;
                        int i6 = this.ᛸᛳᛱᛷ;
                        Iterator it2 = this.ᲁᲈᲁᛶ;
                        ᛳᛳᛴᛸ r12 = (ᛳᛳᛴᛸ) this.ᛲᛲᛸᲈ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        r12.ᲈᛵᲇᛶ();
                        while (true) {
                            int i7 = r12.ᛲᛲᛸᲈ;
                            Object[] objArr = r12.ᛴᛱᛲᛵ;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                r9 = r12;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (r12.ᛶᛴᛵᲁ() == i7) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ring buffer is full");
                                return null;
                            }
                            int i8 = r12.ᲁᲈᲁᛶ;
                            int i9 = r12.ᛸᛳᛱᛷ;
                            objArr[(i8 + i9) % i7] = next;
                            r12.ᛸᛳᛱᛷ = i9 + 1;
                            if (r12.ᛶᛴᛵᲁ() == i7) {
                                if (r12.ᛸᛳᛱᛷ >= 2) {
                                    ArrayList arrayList2 = new ArrayList(r12);
                                    this.ᲁᲈᛳᛸ = r1;
                                    this.ᛲᛲᛸᲈ = r12;
                                    this.ᲁᲈᲁᛶ = it2;
                                    this.ᛸᛳᛱᛷ = i6;
                                    this.ᲀᛵᛵᲁ = i4;
                                    this.ᛷᲈᛸᲀ = (byte) 3;
                                    r1.ᲇᛲᛲᛳ(arrayList2, this);
                                    return r6;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 2) {
                                    i10 = 2;
                                }
                                r12 = new ᛳᛳᛴᛸ(r12.ᛸᛳᛱᛷ, r12.ᲁᲈᲁᛶ == 0 ? Arrays.copyOf(objArr, i10) : r12.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b == 4) {
                        i4 = this.ᲀᛵᛵᲁ;
                        i5 = this.ᛸᛳᛱᛷ;
                        r9 = (ᛳᛳᛴᛸ) this.ᛲᛲᛸᲈ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        r9.ᲈᛵᲇᛶ();
                    } else {
                        if (b != 5) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (r9.ᛸᛳᛱᛷ > 2) {
                        ArrayList arrayList3 = new ArrayList(r9);
                        this.ᲁᲈᛳᛸ = r1;
                        this.ᛲᛲᛸᲈ = r9;
                        this.ᲁᲈᲁᛶ = null;
                        this.ᛸᛳᛱᛷ = i5;
                        this.ᲀᛵᛵᲁ = i4;
                        this.ᛷᲈᛸᲀ = (byte) 4;
                        r1.ᲇᛲᛲᛳ(arrayList3, this);
                        return r6;
                    }
                    if (!r9.isEmpty()) {
                        this.ᲁᲈᛳᛸ = null;
                        this.ᛲᛲᛸᲈ = null;
                        this.ᲁᲈᲁᛶ = null;
                        this.ᛸᛳᛱᛷ = i5;
                        this.ᲀᛵᛵᲁ = i4;
                        this.ᛷᲈᛸᲀ = (byte) 5;
                        r1.ᲇᛲᛲᛳ(r9, this);
                        return r6;
                    }
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            } else {
                i = this.ᲀᛵᛵᲁ;
                int i11 = this.ᛸᛳᛱᛷ;
                Iterator it3 = this.ᲁᲈᲁᛶ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                arrayList = new ArrayList(2);
                it = it3;
                i3 = i11;
                i2 = i;
            }
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        i = 0;
        i2 = 0;
        arrayList = new ArrayList(2);
        it = this.ᛶᛲᲁᲀ;
        i3 = 2;
        while (it.hasNext()) {
            Object next2 = it.next();
            if (i > 0) {
                i--;
            } else {
                arrayList.add(next2);
                if (arrayList.size() == 2) {
                    this.ᲁᲈᛳᛸ = r1;
                    this.ᛲᛲᛸᲈ = arrayList;
                    this.ᲁᲈᲁᛶ = it;
                    this.ᛸᛳᛱᛷ = i3;
                    this.ᲀᛵᛵᲁ = i2;
                    this.ᛷᲈᛸᲀ = (byte) 1;
                    r1.ᲇᛲᛲᛳ(arrayList, this);
                    return r6;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.ᲁᲈᛳᛸ = null;
            this.ᛲᛲᛸᲈ = null;
            this.ᲁᲈᲁᛶ = null;
            this.ᛸᛳᛱᛷ = i3;
            this.ᲀᛵᛵᲁ = i2;
            this.ᛷᲈᛸᲀ = (byte) 2;
            r1.ᲇᛲᛲᛳ(arrayList, this);
            return r6;
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲁᛸᲇᲇ) ᲁᲈᛳᛸ((ᲈᛴᛳᛲ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        ᲁᛸᲇᲇ r0 = new ᲁᛸᲇᲇ(this.ᛶᛲᲁᲀ, r3);
        r0.ᲁᲈᛳᛸ = (ᛲᛲᛷ) obj;
        return r0;
    }
}
