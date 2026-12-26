package yyds;

import android.os.Trace;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲇᛷᛶ extends ᛵᲁᛴᛳ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᲇᛷᛶ(ᛱᛸᲈᲁ r1, ᛵᲇᛷᲁ r2) {
        super(0);
        this.ᛲᛲᛸᲈ = (byte) 0;
        this.ᲁᲈᲁᛶ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x006f A[LOOP:0: B:11:0x003a->B:21:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0072 A[SYNTHETIC] */
    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        ᲇᛸᲇᛶ r0;
        byte b = this.ᛲᛲᛸᲈ;
        boolean z = false;
        ᛲᛱᛴᲀ r4 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛱᛸᲈᲁ) obj).getClass();
                return r4;
            case 1:
                ᲀᛳᛶᲁ r1 = (ᲀᛳᛶᲁ) obj;
                Object obj2 = r1.ᲇᛲᛲᛳ();
                ᲀᛱᲇᲇ r5 = ᲀᛱᲇᲇ.ᲁᲈᲁᛶ;
                if (obj2 == r5 && r1.ᛸᛲᛵᲁ.getValue() == r5) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                boolean z2 = ᛸᲇᛵᛶ.ᛶᛴᛵᲁ(0L, 0L);
                View view = ((ᛵᲀᛴᲁ) obj).ᛶᛴᛵᲁ;
                return z2 ? ᛴᛵᲈᛷ.ᛸᛲᛵᲁ(view) : new ᛵᛳᲁ(0L, ᛲᲈᛴᛵ.ᛶᛴᛵᲁ(view.getContext()).ᛸᛳᛶᲁ(ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(0L)));
            case 3:
                return ᛱᛸᛴᛷ.ᲇᛲᛲᛳ(((ᛱᲀᛳᲀ) obj).ᲇᛲᛲᛳ);
            case 4:
                ᲁᛷᲁᛳ r2 = (ᲁᛷᲁᛳ) obj;
                return "(" + ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(r2.ᲇᛲᛲᛳ, "", null, null, ᲀᛷᛱᲁ.ᛲᛴᲁᛷ, 30) + ")" + ᛱᛸᛴᛷ.ᲇᛲᛲᛳ(r2.ᛸᛲᛵᲁ);
            case 5:
                ((ᛴᛵᛳᛷ) obj).ᛲᛶᲀᲀ();
                return r4;
            case 6:
                return (InputMethodManager) ((View) ((ᛸᲀᲈᛷ) obj).ᲁᲈᲁᛶ).getContext().getSystemService("input_method");
            case 7:
                ᲈᛷᲀᛳ r3 = ((ᲀᛷᲈᲁ) obj).ᛵᛸᛵᛴ;
                r3.ᲇᲈᛱᛵ.ᲇᲀᛴᛸ = true;
                ᲀᛴᲈᛴ r6 = r3.ᛵᛷᛶ;
                if (r6 != null) {
                    r6.ᛶᛱᛳᛸ = true;
                }
                return r4;
            case 8:
                ᲇᛲᛷᲀ r7 = (ᲇᛲᛷᲀ) obj;
                if (!((Boolean) r7.ᛴᛱᛲᛵ.getValue()).booleanValue() && (r0 = r7.ᲇᛲᛲᛳ) != null) {
                    r0.ᛷᲈᛸᲀ();
                }
                return r4;
            case 9:
                ᲇᛶᛳᲇ r8 = (ᲇᛶᛳᲇ) ((ᛴᛵᲇᛸ) obj).ᛶᛴᛵᲁ.ᛲᛲᛸᲈ;
                if (!r8.ᛲᛲᛸᲈ) {
                    if (r8.ᲁᲈᲁᛶ) {
                        ᲈᲀᛸᲇ.ᛶᛴᛵᲁ("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    r8.ᛶᛴᛵᲁ();
                    r8.ᲁᲈᲁᛶ = true;
                }
                return r4;
            case 10:
                ᛱᛳᛲᛲ r9 = (ᛱᛳᛲᛲ) obj;
                r9.ᲁᲈᲁᛶ = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    r9.ᛶᛴᛵᲁ();
                    return r4;
                } finally {
                    Trace.endSection();
                }
            case 11:
                ᛷᲈᲁᛱ r10 = ((ᲁᲀᛸᛱ) obj).ᛶᛴᛵᲁ();
                ᲀᛷᲈᲁ r11 = r10.ᛴᛱᛲᛵ;
                if (r10.ᛸᛳᛶᲁ != ((ᛳᛶᛸᲀ) r11.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᲁᲈᲁᛶ) {
                    ᛴᲀᛶᛷ r12 = r10.ᲀᛵᛵᲁ;
                    Object[] objArr = r12.ᲇᛲᛲᛳ;
                    long[] jArr = r12.ᛶᛴᛵᲁ;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i2 = 8 - ((~(i - length)) >>> 31);
                                for (int i3 = 0; i3 < i2; i3++) {
                                    if ((255 & j) < 128) {
                                        ((ᲇᛲᛷᲀ) objArr[(i << 3) + i3]).ᛸᛲᛵᲁ = true;
                                    }
                                    j >>= 8;
                                }
                                if (i2 == 8) {
                                    if (i != length) {
                                        i++;
                                    }
                                }
                            } else if (i != length) {
                                i++;
                            }
                        }
                    }
                    if (r11.ᛶᛲᲁᲀ != null) {
                        if (!r11.ᛵᛸᛵᛴ.ᲇᛸᛵᛶ) {
                            ᲀᛷᲈᲁ.ᛴᛸᲁᛷ(r11, false, 7);
                        }
                    } else if (!r11.ᛲᛴᲁᛷ()) {
                        ᲀᛷᲈᲁ.ᛶᛱᛸᛲ(r11, false, 7);
                    }
                }
                return r4;
            default:
                return new BaseInputConnection(((ᛴᛲᲈᲀ) obj).ᛶᛴᛵᲁ, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛸᲇᛷᛶ(Object obj, byte b) {
        super(0);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = obj;
    }
}
