package yyds;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᲀᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛶᛲᛸᲀ ᛶᛲᲁᲀ;
    public final /* synthetic */ String ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ boolean ᲁᛱᲇᛳ;
    public final /* synthetic */ String ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛲᲀᲈ(String str, String str2, ᛶᛲᛸᲀ r3, boolean z, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᛷᲈᛸᲀ = str;
        this.ᲁᲈᛳᛸ = str2;
        this.ᛶᛲᲁᲀ = r3;
        this.ᲁᛱᲇᛳ = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws Throwable {
        ᛱᲇᛶ r0 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        boolean z = this.ᲀᛵᛵᲁ;
        String str = null;
        Object[] objArr = 0;
        byte b = 1;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r10 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r11 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᲀᛸᲈᲁ r1 = new ᲀᛸᲈᲁ(this.ᲁᲈᛳᛸ, objArr == true ? 1 : 0, b);
            this.ᲀᛵᛵᲁ = true;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r11, r1, this);
            if (obj == r0) {
                return r0;
            }
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        ᛱᲁᛱᛱ r12 = (ᛱᲁᛱᛱ) obj;
        ᲈᛱᛱᛱ r2 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
        ᛶᛲᛸᲀ r3 = this.ᛶᛲᲁᲀ;
        String str2 = this.ᛷᲈᛸᲀ;
        boolean z2 = this.ᲁᛱᲇᛳ;
        String str3 = this.ᲁᲈᛳᛸ;
        synchronized (r2) {
            ᲈᛱᛱᛱ.ᲇᛲᛲᛳ.remove(r3);
            ᛸᛱᛳᛱ r4 = (ᛸᛱᛳᛱ) r2.ᲈᛵᲇᛶ().get(str2);
            if (r4 != null) {
                str = r4.ᲈᛵᲇᛶ;
                String str4 = r4.ᛶᛴᛵᲁ;
                String str5 = z2 ? str4 : str;
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
                    str = str5;
                } else if (!z2) {
                    str = str4;
                }
            }
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, str3)) {
                ᲈᛱᛱᛱ.ᲈᛵᲇᛶ.put(r3, new ᛵᛶᛶᲇ(str3, r12));
            } else {
                b = 0;
            }
        }
        if (b != 0) {
            ᛷᲀᛴᛱ r13 = new ᛷᲀᛴᛱ(this.ᛷᲈᛸᲀ, (byte) 11);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
                r13.ᲈᛵᲇᛶ();
            } else {
                ᲈᛱᛱᛱ.ᛴᛱᛲᛵ.post(new ᛵᲈᛸᛱ(r13, (byte) 2));
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛱᛲᲀᲈ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r8) {
        return new ᛱᛲᲀᲈ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r8);
    }
}
