package yyds;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲇᛸᛱ extends ᲁᛱᛵᲁ implements ᛶᛲᲇᛶ, ᛵᲇᛳᲀ, ᲈᲇᛷᛳ {
    public long ᛱᛸᛷᛸ;
    public final ᛵᲈᛴᛳ ᛲᲀᛳᛶ;
    public final ᛵᲈᛴᛳ ᛳᲈᲁᛲ;
    public Object ᛵᲇᛴᲇ;
    public ᛲᛶᛵᛴ ᛶᛱᛳᛸ;
    public Object[] ᛸᛴᲈᛳ;
    public final ᛵᲈᛴᛳ ᲁᛵᛵᛶ;
    public ᛵᛷᲁᛴ ᲇᲀᛴᛸ;
    public ᛵᛷᲁᛴ ᲇᲈᛷᲈ = ᛵᛵᲈᛲ.ᛶᛴᛵᲁ;
    public PointerInputEventHandler ᲈᛴᛱᲇ;
    public Object ᲈᛶᛱᛳ;

    public ᛱᲇᛸᛱ(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.ᲈᛶᛱᛳ = obj;
        this.ᛵᲇᛴᲇ = obj2;
        this.ᛸᛴᲈᛳ = objArr;
        this.ᲈᛴᛱᲇ = pointerInputEventHandler;
        ᛵᲈᛴᛳ r1 = new ᛵᲈᛴᛳ(new ᛴᛶᛵᲁ[16]);
        this.ᛳᲈᲁᛲ = r1;
        this.ᛲᲀᛳᛶ = r1;
        this.ᲁᛵᛵᛶ = new ᛵᲈᛴᛳ(new ᛴᛶᛵᲁ[16]);
        this.ᛱᛸᛷᛸ = 0L;
    }

    @Override // yyds.ᲈᲇᛷᛳ
    public final void ᛱᛸᛷᛸ(ᛵᛷᲁᛴ r3, ᛴᛳᲁᛸ r4, long j) {
        this.ᛱᛸᛷᛸ = j;
        if (r4 == ᛴᛳᲁᛸ.ᛴᛱᛲᛵ) {
            this.ᲇᲈᛷᲈ = r3;
        }
        if (this.ᛶᛱᛳᛸ == null) {
            this.ᛶᛱᛳᛸ = ᛸᲁᲇᛱ.ᛵᛷᛶ(1, null, ᛸᛲᛱᲀ(), new ᛲᛶᛴᲈ(this, null));
        }
        ᛲᛸᛱᛷ(r3, r4);
        List list = r3.ᛶᛴᛵᲁ;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!ᛱᛶᲀᲁ.ᲁᲈᲁᛶ((ᲈᛱᛴᲀ) list.get(i))) {
                this.ᲇᲀᛴᛸ = r3;
            }
        }
        r3 = null;
        this.ᲇᲀᛴᛸ = r3;
    }

    public final void ᛲᛶᲀᲀ() {
        ᛲᛶᛵᛴ r0 = this.ᛶᛱᛳᛸ;
        if (r0 != null) {
            r0.ᲇᲈᛷᲈ(new ᛱᲀᛸ("Pointer input was reset", (byte) 1));
            this.ᛶᛱᛳᛸ = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0049 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:6:0x000d, B:12:0x001a, B:13:0x001f, B:14:0x0020, B:17:0x002c, B:19:0x0034, B:21:0x0038, B:22:0x003d, B:23:0x0040, B:25:0x0049, B:27:0x0051, B:29:0x0055), top: B:39:0x000d }] */
    public final void ᛲᛸᛱᛷ(ᛵᛷᲁᛴ r7, ᛴᛳᲁᛸ r8) {
        Object[] objArr;
        int i;
        int i2;
        ᛴᛶᛵᲁ r4;
        ᛶᛴᛲᛵ r5;
        ᛶᛴᛲᛵ r6;
        synchronized (this.ᛲᲀᛳᛶ) {
            ᛵᲈᛴᛳ r1 = this.ᲁᛵᛵᛶ;
            r1.ᛸᛲᛵᲁ(r1.ᲁᲈᲁᛶ, this.ᛳᲈᲁᛲ);
        }
        try {
            int iOrdinal = r8.ordinal();
            if (iOrdinal == 0) {
                ᛵᲈᛴᛳ r0 = this.ᲁᛵᛵᛶ;
                objArr = r0.ᛴᛱᛲᛵ;
                i = r0.ᲁᲈᲁᛶ;
                for (i2 = 0; i2 < i; i2++) {
                    r4 = (ᛴᛶᛵᲁ) objArr[i2];
                    if (r8 != r4.ᛸᛳᛱᛷ && (r5 = r4.ᲁᲈᲁᛶ) != null) {
                        r4.ᲁᲈᲁᛶ = null;
                        r5.ᛷᲈᛸᲀ(r7);
                    }
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new ᲀᛸᛳᲀ();
                }
                ᛵᲈᛴᛳ r2 = this.ᲁᛵᛵᛶ;
                objArr = r2.ᛴᛱᛲᛵ;
                i = r2.ᲁᲈᲁᛶ;
                while (i2 < i) {
                    r4 = (ᛴᛶᛵᲁ) objArr[i2];
                    if (r8 != r4.ᛸᛳᛱᛷ) {
                    }
                }
            } else {
                ᛵᲈᛴᛳ r3 = this.ᲁᛵᛵᛶ;
                int i3 = r3.ᲁᲈᲁᛶ - 1;
                Object[] objArr2 = r3.ᛴᛱᛲᛵ;
                if (i3 < objArr2.length) {
                    while (i3 >= 0) {
                        ᛴᛶᛵᲁ r9 = (ᛴᛶᛵᲁ) objArr2[i3];
                        if (r8 == r9.ᛸᛳᛱᛷ && (r6 = r9.ᲁᲈᲁᛶ) != null) {
                            r9.ᲁᲈᲁᛶ = null;
                            r6.ᛷᲈᛸᲀ(r7);
                        }
                        i3--;
                    }
                }
            }
            this.ᲁᛵᛵᛶ.ᛲᛲᛸᲈ();
        } catch (Throwable th) {
            this.ᲁᛵᛵᛶ.ᛲᛲᛸᲈ();
            throw th;
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛳᛵᲀᛶ() {
        ᛲᛶᲀᲀ();
    }

    @Override // yyds.ᲈᲇᛷᛳ
    public final void ᛵᛱᛲᛴ() {
        ᛵᛷᲁᛴ r1 = this.ᲇᲀᛴᛸ;
        if (r1 != null) {
            List list = r1.ᛶᛴᛵᲁ;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((ᲈᛱᛴᲀ) list.get(i)).ᛸᛲᛵᲁ) {
                    ArrayList arrayList = new ArrayList(list.size());
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ᲈᛱᛴᲀ r5 = (ᲈᛱᛴᲀ) list.get(i2);
                        long j = r5.ᛶᛴᛵᲁ;
                        long j2 = r5.ᲇᛲᛲᛳ;
                        long j3 = r5.ᲈᛵᲇᛶ;
                        float f = r5.ᲇᛸᛵᛶ;
                        boolean z = r5.ᛸᛲᛵᲁ;
                        arrayList.add(new ᲈᛱᛴᲀ(j, j3, j2, false, f, j3, j2, z, z, r5.ᛸᛳᛱᛷ, 0L, 1.0f, 0L));
                    }
                    ᛵᛷᲁᛴ r2 = new ᛵᛷᲁᛴ(arrayList, null);
                    this.ᲇᲈᛷᲈ = r2;
                    ᛲᛸᛱᛷ(r2, ᛴᛳᲁᛸ.ᛴᛱᛲᛵ);
                    ᛲᛸᛱᛷ(r2, ᛴᛳᲁᛸ.ᛲᛲᛸᲈ);
                    ᛲᛸᛱᛷ(r2, ᛴᛳᲁᛸ.ᲁᲈᲁᛶ);
                    this.ᲇᲀᛴᛸ = null;
                    return;
                }
            }
        }
    }

    @Override // yyds.ᛳᲈᲀᛳ, yyds.ᲈᲇᛷᛳ
    public final void ᛶᛴᛵᲁ() {
        ᛲᛶᲀᲀ();
    }

    public final Object ᛸᛸᛶᲈ(ᛶᲀᲇᲁ r3, ᛲᛲᛷ r4) {
        ᛶᛴᛲᛵ r0 = new ᛶᛴᛲᛵ(1, ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r4));
        r0.ᲈᛴᛱᲇ();
        ᛴᛶᛵᲁ r5 = new ᛴᛶᛵᲁ(this, r0);
        synchronized (this.ᛲᲀᛳᛶ) {
            this.ᛳᲈᲁᛲ.ᲈᛵᲇᛶ(r5);
            new ᲇᲀᛲᛷ(ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(ᛷᛴᛱᲀ.ᲀᛵᛵᲁ(r5, r5, r3))).ᛷᲈᛸᲀ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
        }
        r0.ᲇᲈᛷᲈ(new ᲁᛷᛸᲇ(r5, (byte) 16));
        return r0.ᲁᛵᲀᛵ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this).ᲁᛵᛵᛶ.ᲀᛵᛵᲁ();
    }

    @Override // yyds.ᲈᲇᛷᛳ
    public final void ᲁᛱᲀᲈ() {
        ᛲᛶᲀᲀ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this).ᲁᛵᛵᛶ.ᲈᛵᲇᛶ();
    }
}
