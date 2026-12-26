package yyds;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛷᲁᛴ {
    public final List ᛶᛴᛵᲁ;
    public byte ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final ᛸᛴᲇ ᲈᛵᲇᛶ;

    /* JADX WARN: Code duplicated, block: B:39:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Multi-variable type inference failed */
    public ᛵᛷᲁᛴ(List list, ᛸᛴᲇ r11) {
        this.ᛶᛴᛵᲁ = list;
        this.ᲈᛵᲇᛶ = r11;
        MotionEvent motionEvent = ᛶᛴᛵᲁ();
        int i = 0;
        byte b = 0;
        this.ᲇᛲᛲᛳ = motionEvent != null ? motionEvent.getClassification() : 0;
        MotionEvent motionEvent2 = ᛶᛴᛵᲁ();
        if (motionEvent2 != null) {
            motionEvent2.getButtonState();
        }
        MotionEvent motionEvent3 = ᛶᛴᛵᲁ();
        if (motionEvent3 != null) {
            motionEvent3.getMetaState();
        }
        MotionEvent motionEvent4 = ᛶᛴᛵᲁ();
        if (motionEvent4 != null) {
            Object[] objArr = motionEvent4.getClassification() == 3;
            Object[] objArr2 = motionEvent4.getClassification() == 5;
            int actionMasked = motionEvent4.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        switch (actionMasked) {
                            case 5:
                                if (objArr == true) {
                                    b = 10;
                                } else if (objArr2 != true) {
                                    b = 1;
                                } else {
                                    b = 8;
                                }
                                break;
                            case 6:
                                if (objArr == true) {
                                    b = 12;
                                } else if (objArr2 != true) {
                                    b = 2;
                                } else {
                                    b = 8;
                                }
                                break;
                            case 7:
                                if (objArr == true) {
                                    b = 11;
                                } else if (objArr2 != true) {
                                    b = 3;
                                } else {
                                    b = 8;
                                }
                                break;
                            case 8:
                                b = 6;
                                break;
                            case 9:
                                b = 4;
                                break;
                            case 10:
                                b = 5;
                                break;
                        }
                    } else if (objArr == true) {
                        b = 11;
                    } else if (objArr2 != true) {
                        b = 8;
                    } else {
                        b = 3;
                    }
                } else if (objArr == true) {
                    b = 12;
                } else if (objArr2 == true) {
                    b = 9;
                } else {
                    b = 2;
                }
            } else if (objArr == true) {
                b = 10;
            } else if (objArr2 == true) {
                b = 7;
            } else {
                b = 1;
            }
        } else {
            int size = list.size();
            while (true) {
                if (i < size) {
                    ᲈᛱᛴᲀ r4 = (ᲈᛱᛴᲀ) list.get(i);
                    if (ᛱᛶᲀᲁ.ᲁᲈᲁᛶ(r4)) {
                        b = 2;
                    } else if (ᛱᛶᲀᲁ.ᛴᛱᛲᛵ(r4)) {
                        b = 1;
                    } else {
                        i++;
                    }
                } else {
                    b = 3;
                }
            }
        }
        this.ᛸᛲᛵᲁ = b;
    }

    public final MotionEvent ᛶᛴᛵᲁ() {
        ᛸᛴᲇ r0 = this.ᲈᛵᲇᛶ;
        if (r0 != null) {
            return (MotionEvent) ((ᲇᛱᛳᛶ) r0.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ;
        }
        return null;
    }
}
