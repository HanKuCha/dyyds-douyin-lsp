package yyds;

import android.view.View;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛵᛷᲈᲇ extends ᛵᛴᲇ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ byte ᛶᛲᲁᲀ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛵᛷᲈᲇ(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.ᛶᛲᲁᲀ = b;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0078 A[LOOP:0: B:13:0x0044->B:24:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0127 A[LOOP:4: B:62:0x00f8->B:73:0x0127, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x012a A[SYNTHETIC] */
    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        ᛶᛸᲁᛳ r10;
        byte b = this.ᛶᛲᲁᲀ;
        ᛲᛱᛴᲀ r6 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                View view = (View) obj;
                view.setImportantForContentCapture(1);
                ContentCaptureSession contentCaptureSession = view.getContentCaptureSession();
                if (contentCaptureSession != null) {
                    return new ᛸᛴᲇ(contentCaptureSession, view, (byte) 17);
                }
                return null;
            case 1:
                ᲀᛵᲁᛸ r0 = (ᲀᛵᲁᛸ) obj;
                r0.ᲈᛵᲇᛶ.clear();
                r0.ᲇᛲᛲᛳ = null;
                r0.ᛶᛴᛵᲁ(true);
                return r6;
            case 2:
                ((ᲁᛲᲇᲁ) obj).getClass();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return Boolean.valueOf(ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1303445809664000L), false));
            case 3:
                ((ᲁᛲᲇᲁ) obj).getClass();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return Boolean.valueOf(ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1303493054304256L), false));
            case 4:
                ᲁᛶᲇᛴ r1 = (ᲁᛶᲇᛴ) obj;
                ᛷᛲᛱᲇ r2 = r1.ᲇᛲᛲᛳ;
                ᛷᛲᛱᲇ r7 = r1.ᛸᛲᛵᲁ;
                ᲇᛴᲀᲈ r8 = r1.ᛶᛴᛵᲁ;
                ᛴᛵᛳᛷ r9 = r8.ᛴᛱᛲᛵ();
                if (r9 == null) {
                    Object[] objArr = r7.ᲈᛵᲇᛶ;
                    long[] jArr = r7.ᛶᛴᛵᲁ;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i2 = 8 - ((~(i - length)) >>> 31);
                                for (int i3 = 0; i3 < i2; i3++) {
                                    if ((j & 255) < 128) {
                                        ((ᲀᛶᛸᛶ) objArr[(i << 3) + i3]).ᛲᛸᛱᛷ();
                                        throw null;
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
                } else if (r9.ᲁᛵᲀᛵ) {
                    if (r2.ᲇᛲᛲᛳ(r9)) {
                        r9.ᲈᲇᛱᲀ();
                    }
                    r9.ᛷᛵᲈᛱ();
                    if (!r9.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                    }
                    ᲁᛱᛵᲁ r11 = r9.ᛴᛱᛲᛵ;
                    ᲀᛷᲈᲁ r12 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r9);
                    int i4 = 0;
                    while (r12 != null) {
                        if ((((ᲁᛱᛵᲁ) r12.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 5120) != 0) {
                            while (r11 != null) {
                                int i5 = r11.ᲁᲈᲁᛶ;
                                if ((i5 & 5120) != 0) {
                                    if ((i5 & 1024) != 0) {
                                        i4++;
                                    }
                                    if ((r11 instanceof ᲀᛶᛸᛶ) && r7.ᲇᛲᛲᛳ(r11)) {
                                        if (i4 <= 1) {
                                            ((ᲀᛶᛸᛶ) r11).ᛲᛸᛱᛷ();
                                            throw null;
                                        }
                                        ((ᲀᛶᛸᛶ) r11).ᛲᛸᛱᛷ();
                                        throw null;
                                    }
                                }
                                r11 = r11.ᲀᛵᛵᲁ;
                            }
                        }
                        r12 = r12.ᛸᛳᛶᲁ();
                        r11 = (r12 == null || (r10 = r12.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r10.ᲀᛵᛵᲁ;
                    }
                    Object[] objArr2 = r7.ᲈᛵᲇᛶ;
                    long[] jArr2 = r7.ᛶᛴᛵᲁ;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j2 = jArr2[i6];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                for (int i8 = 0; i8 < i7; i8++) {
                                    if ((j2 & 255) < 128) {
                                        ((ᲀᛶᛸᛶ) objArr2[(i6 << 3) + i8]).ᛲᛸᛱᛷ();
                                        throw null;
                                    }
                                    j2 >>= 8;
                                }
                                if (i7 == 8) {
                                    if (i6 != length2) {
                                        i6++;
                                    }
                                }
                            } else if (i6 != length2) {
                                i6++;
                            }
                        }
                    }
                }
                if (r8.ᛴᛱᛲᛵ() == null || ((ᛴᛵᛳᛷ) r8.ᛸᛳᛱᛷ).ᛷᛵᲈᛱ() == ᲇᛸᲇᲁ.ᲁᲈᲁᛶ) {
                    r8.ᲇᛲᛲᛳ();
                }
                r2.ᲈᛵᲇᛶ();
                r7.ᲈᛵᲇᛶ();
                r1.ᲇᛸᛵᛶ = false;
                return r6;
            case 5:
                return Boolean.valueOf(((ᛱᛵᲈᛸ) obj).ᛳᲈᲁᛲ.ᲈᛸᲇᛴ(7));
            default:
                ((ᛸᛱᛵᛲ) obj).ᛶᛴᛵᲁ.ᲈᛵᲇᛶ();
                return r6;
        }
    }
}
