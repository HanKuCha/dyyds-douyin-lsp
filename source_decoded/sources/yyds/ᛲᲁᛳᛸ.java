package yyds;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᛳᛸ implements ViewTranslationCallback {
    public static final ᛲᲁᛳᛸ ᛶᛴᛵᲁ = new ᛲᲁᛳᛸ();

    /* JADX WARN: Code duplicated, block: B:25:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0077 A[LOOP:0: B:5:0x0018->B:26:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x007a A[EDGE_INSN: B:29:0x007a->B:27:0x007a BREAK  A[LOOP:0: B:5:0x0018->B:26:0x0077], SYNTHETIC] */
    public final boolean onClearTranslation(View view) {
        ᛷᛲᲁᛶ r9;
        ᛴᛸᲁᛵ contentCaptureManager$ui = ((ᲈᛲᛵᛷ) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.ᲀᛵᛵᲁ = 1;
        ᛲᲁᛸᛳ r13 = contentCaptureManager$ui.ᛲᛲᛸᲈ();
        Object[] objArr = r13.ᲇᛲᛲᛳ;
        long[] jArr = r13.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            ᛴᲀᛶᛷ r10 = ((ᛶᲈᛲᲇ) objArr[(i << 3) + i3]).ᛶᛴᛵᲁ.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ;
                            Object obj = r10.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲇᲀᛴᛸ);
                            if (obj == null) {
                                obj = null;
                            }
                            if (obj != null) {
                                Object obj2 = r10.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛶᛲᲁᲀ);
                                ᛵᲈᛲᛴ r11 = (ᛵᲈᛲᛴ) (obj2 != null ? obj2 : null);
                                if (r11 != null && (r9 = (ᛷᛲᲁᛶ) r11.ᲈᛵᲇᛶ) != null) {
                                }
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x007f A[LOOP:0: B:5:0x0018->B:27:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[EDGE_INSN: B:30:0x0082->B:28:0x0082 BREAK  A[LOOP:0: B:5:0x0018->B:27:0x007f], SYNTHETIC] */
    public final boolean onHideTranslation(View view) {
        ᲀᛸᲁᛱ r9;
        ᛴᛸᲁᛵ contentCaptureManager$ui = ((ᲈᛲᛵᛷ) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.ᲀᛵᛵᲁ = 1;
        ᛲᲁᛸᛳ r13 = contentCaptureManager$ui.ᛲᛲᛸᲈ();
        Object[] objArr = r13.ᲇᛲᛲᛳ;
        long[] jArr = r13.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            ᛴᲀᛶᛷ r10 = ((ᛶᲈᛲᲇ) objArr[(i << 3) + i3]).ᛶᛴᛵᲁ.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ;
                            Object obj = r10.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲇᲀᛴᛸ);
                            if (obj == null) {
                                obj = null;
                            }
                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, Boolean.TRUE)) {
                                Object obj2 = r10.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲁᲈᛳᛸ);
                                ᛵᲈᛲᛴ r11 = (ᛵᲈᛲᛴ) (obj2 != null ? obj2 : null);
                                if (r11 != null && (r9 = (ᲀᛸᲁᛱ) r11.ᲈᛵᲇᛶ) != null) {
                                }
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        ᲀᛸᲁᛱ r8;
        ᛴᛸᲁᛵ contentCaptureManager$ui = ((ᲈᛲᛵᛷ) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.ᲀᛵᛵᲁ = 2;
        ᛲᲁᛸᛳ r12 = contentCaptureManager$ui.ᛲᛲᛸᲈ();
        Object[] objArr = r12.ᲇᛲᛲᛳ;
        long[] jArr = r12.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        ᛴᲀᛶᛷ r9 = ((ᛶᲈᛲᲇ) objArr[(i << 3) + i3]).ᛶᛴᛵᲁ.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ;
                        Object obj = r9.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲇᲀᛴᛸ);
                        if (obj == null) {
                            obj = null;
                        }
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, Boolean.FALSE)) {
                            Object obj2 = r9.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲁᲈᛳᛸ);
                            ᛵᲈᛲᛴ r10 = (ᛵᲈᛲᛴ) (obj2 != null ? obj2 : null);
                            if (r10 != null && (r8 = (ᲀᛸᲁᛱ) r10.ᲈᛵᲇᛶ) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
