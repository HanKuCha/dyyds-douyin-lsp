package yyds;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛶᲁ implements ᲁᛴᲀᛳ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Object ᲁᲈᲁᛶ;

    public ᛵᛸᛶᲁ(ᛱᲇᛴᛱ r2) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = new ᛲᛷᛷᲈ((byte) 0);
    }

    @Override // yyds.ᲁᛴᲀᛳ
    public final ᛱᛶᛸᲀ getKey() {
        return ᛶᲀᲇᛶ.ᛲᲀᛳᛶ;
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᛴᲀᛳ ᛳᲈᲁᛲ(ᛱᛶᛸᲀ r2) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 1:
                break;
        }
        return ᛷᛴᛱᲀ.ᲁᛱᲇᛳ(this, r2);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final Object ᛶᛴᛵᲁ(ᲀᛸᲁᛱ r9, ᲀᛶᛲᲀ r10) {
        ᲁᛵᛶᛳ r0;
        boolean z;
        Object obj;
        byte b = 0;
        byte b2 = 1;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛶᛸ r1 = (ᲁᛶᛸ) this.ᲁᲈᲁᛶ;
                ᛶᛴᛲᛵ r3 = new ᛶᛴᛲᛵ(1, ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r10));
                r3.ᲈᛴᛱᲇ();
                ᛳᛵᲈᲁ r11 = new ᛳᛵᲈᲁ(r3, this, r9);
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1.ᛲᛲᛸᲈ, (Choreographer) this.ᛲᛲᛸᲈ)) {
                    synchronized (r1.ᛸᛳᛱᛷ) {
                        r1.ᛷᲈᛸᲀ.add(r11);
                        if (!r1.ᲁᛱᲇᛳ) {
                            r1.ᲁᛱᲇᛳ = true;
                            r1.ᛲᛲᛸᲈ.postFrameCallback(r1.ᛲᛴᲁᛷ);
                        }
                        break;
                    }
                    r3.ᲇᲈᛷᲈ(new ᛳᛱᛴᛱ(r1, r11, b));
                } else {
                    ((Choreographer) this.ᛲᛲᛸᲈ).postFrameCallback(r11);
                    r3.ᲇᲈᛷᲈ(new ᛳᛱᛴᛱ(this, r11, b2));
                }
                return r3.ᲁᛵᲀᛵ();
            case 1:
                ᛶᛴᛲᛵ r2 = new ᛶᛴᛲᛵ(1, ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r10));
                r2.ᲈᛴᛱᲇ();
                ᛲᛷᛷᲈ r12 = (ᛲᛷᛷᲈ) this.ᲁᲈᲁᛶ;
                ᲈᲀᲀᛵ r4 = new ᲈᲀᲀᛵ();
                r4.ᛶᛴᛵᲁ = r2;
                r4.ᲈᛵᲇᛶ = r9;
                r2.ᲇᲈᛷᲈ(new ᲈᛲᛸᲇ(r12.ᛶᛴᛵᲁ(r4, (ᛱᲇᛴᛱ) this.ᛲᛲᛸᲈ), b));
                return r2.ᲁᛵᲀᛵ();
            default:
                if (r10 instanceof ᲁᛵᛶᛳ) {
                    r0 = (ᲁᛵᛶᛳ) r10;
                    int i = r0.ᲁᲈᛳᛸ;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        r0.ᲁᲈᛳᛸ = i - Integer.MIN_VALUE;
                    } else {
                        r0 = new ᲁᛵᛶᛳ(this, r10);
                    }
                } else {
                    r0 = new ᲁᛵᛶᛳ(this, r10);
                }
                Object obj2 = r0.ᲀᛵᛵᲁ;
                ᛱᲇᛶ r5 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                int i2 = r0.ᲁᲈᛳᛸ;
                if (i2 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
                    ᲀᲇᲈ r13 = (ᲀᲇᲈ) this.ᲁᲈᲁᛶ;
                    r0.ᛸᛳᛱᛷ = r9;
                    r0.ᲁᲈᛳᛸ = 1;
                    synchronized (r13.ᲇᛲᛲᛳ) {
                        z = r13.ᛶᛴᛵᲁ;
                    }
                    if (z) {
                        obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    } else {
                        ᛶᛴᛲᛵ r6 = new ᛶᛴᛲᛵ(1, ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r0));
                        r6.ᲈᛴᛱᲇ();
                        synchronized (r13.ᲇᛲᛲᛳ) {
                            ((ArrayList) r13.ᲈᛵᲇᛶ).add(r6);
                        }
                        r6.ᲇᲈᛷᲈ(new ᛶᲀᲁᛴ(r13, r6, b2));
                        obj = r6.ᲁᛵᲀᛵ();
                        if (obj != r5) {
                            obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                    }
                    if (obj != r5) {
                    }
                    return r5;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
                        return obj2;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r9 = r0.ᛸᛳᛱᛷ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
                ᛵᛸᛶᲁ r8 = (ᛵᛸᛶᲁ) this.ᛲᛲᛸᲈ;
                r0.ᛸᛳᛱᛷ = null;
                r0.ᲁᲈᛳᛸ = 2;
                Object obj3 = r8.ᛶᛴᛵᲁ(r9, r0);
                if (obj3 != r5) {
                    return obj3;
                }
                return r5;
        }
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲁᛱᲇᛳ(ᛱᛶᛸᲀ r2) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 1:
                break;
        }
        return ᛷᛴᛱᲀ.ᲇᲈᛷᲈ(this, r2);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final Object ᲇᛸᛵᛶ(Object obj, ᛶᲀᲇᲁ r3) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 1:
                break;
        }
        return r3.ᛴᛱᛲᛵ(obj, this);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲇᲀᛴᛸ(ᲁᲇᛷᛱ r2) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 1:
                break;
        }
        return ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(this, r2);
    }

    public ᛵᛸᛶᲁ(ᛵᛸᛶᲁ r2) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = new ᲀᲇᲈ();
    }

    public ᛵᛸᛶᲁ(Choreographer choreographer, ᲁᛶᛸ r3) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = choreographer;
        this.ᲁᲈᲁᛶ = r3;
    }
}
