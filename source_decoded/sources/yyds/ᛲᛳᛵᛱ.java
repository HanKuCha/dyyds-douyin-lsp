package yyds;

import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛳᛵᛱ {
    public final ᲀᛷᲈᲁ ᛶᛴᛵᲁ;
    public final ᛸᛱᛴᛸ ᛸᛲᛵᲁ = new ᛸᛱᛴᛸ(2);
    public final ᛱᛲᛱᲀ ᲇᛲᛲᛳ;
    public final ᲈᲀᛱᛲ ᲈᛵᲇᛶ;

    public ᛲᛳᛵᛱ(ᲀᛷᲈᲁ r1, ᲈᲀᛱᛲ r2, ᛱᛲᛱᲀ r3) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
    }

    public final ᛵᛲᛸ ᛶᛴᛵᲁ() {
        return new ᛵᛲᛸ(this.ᲈᛵᲇᛶ, false, this.ᛶᛴᛵᲁ, new ᛵᲁᛲᲇ());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    public final void ᲈᛵᲇᛶ(ᲀᛷᲈᲁ r18, ᛵᲁᛲᲇ r19) {
        String str;
        String str2;
        ᛱᛳᛵᛸ r12;
        ᛱᛳᛵᛸ r13;
        ᛱᛳᲈᲀ r14;
        ᛱᛳᲈᲀ r15;
        ᛸᛱᛴᛸ r0 = this.ᛸᛲᛵᲁ;
        Object[] objArr = r0.ᛶᛴᛵᲁ;
        int i = r0.ᲈᛵᲇᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ᲈᛵᛲ r5 = (ᲈᛵᛲ) objArr[i2];
            ᲁᲀᛵᲀ r6 = r5.ᛴᛱᛲᛵ;
            AutofillManager autofillManager = (AutofillManager) r6.ᛴᛱᛲᛵ;
            ᲈᛲᛵᛷ r8 = r5.ᲁᲈᲁᛶ;
            ᛵᲁᛲᲇ r9 = r18.ᛵᲇᛴᲇ();
            int i3 = r18.ᛲᛲᛸᲈ;
            if (r19 != null) {
                Object obj = r19.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛱᛸᛷᛸ);
                if (obj == null) {
                    obj = null;
                }
                ᲇᛶᛷᛵ r16 = (ᲇᛶᛷᛵ) obj;
                if (r16 != null) {
                    str = r16.ᛲᛲᛸᲈ;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            if (r9 != null) {
                Object obj2 = r9.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛱᛸᛷᛸ);
                if (obj2 == null) {
                    obj2 = null;
                }
                ᲇᛶᛷᛵ r17 = (ᲇᛶᛷᛵ) obj2;
                if (r17 != null) {
                    str2 = r17.ᛲᛲᛸᲈ;
                } else {
                    str2 = null;
                }
            } else {
                str2 = null;
            }
            if (str != str2) {
                if (str == null) {
                    r6.ᲁᛵᛵᛶ(r8, i3, true);
                } else if (str2 == null) {
                    r6.ᲁᛵᛵᛶ(r8, i3, false);
                } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((ᲁᛲᛲᛷ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r9, ᛲᛵᲁᛷ.ᛸᛳᛶᲁ), ᛴᛳᛳᛵ.ᲁᲈᲁᛶ)) {
                    if (str2.length() >= 5000) {
                        str2 = (Character.isHighSurrogate(str2.charAt(4999)) && Character.isLowSurrogate(str2.charAt(5000))) ? ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(4999, str2) : ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(5000, str2);
                    }
                    autofillManager.notifyValueChanged(r8, i3, AutofillValue.forText(str2));
                }
            }
            if (r19 != null) {
                Object obj3 = r19.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛵᛸᛵᛴ);
                if (obj3 == null) {
                    obj3 = null;
                }
                r12 = (ᛱᛳᛵᛸ) obj3;
            } else {
                r12 = null;
            }
            if (r9 != null) {
                Object obj4 = r9.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛵᛸᛵᛴ);
                if (obj4 == null) {
                    obj4 = null;
                }
                r13 = (ᛱᛳᛵᛸ) obj4;
            } else {
                r13 = null;
            }
            if (r12 != r13) {
                if (r12 == null) {
                    r6.ᲁᛵᛵᛶ(r8, i3, true);
                } else if (r13 == null) {
                    r6.ᲁᛵᛵᛶ(r8, i3, false);
                } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((ᲁᛲᛲᛷ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r9, ᛲᛵᲁᛷ.ᛸᛳᛶᲁ), ᛴᛳᛳᛵ.ᛸᛳᛱᛷ)) {
                    int iOrdinal = r13.ordinal();
                    Boolean bool = iOrdinal != 0 ? iOrdinal != 1 ? null : Boolean.FALSE : Boolean.TRUE;
                    if (bool != null) {
                        autofillManager.notifyValueChanged(r8, i3, AutofillValue.forToggle(bool.booleanValue()));
                    }
                }
            }
            if (r19 != null) {
                Object obj5 = r19.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲁᛵᲀᛵ);
                if (obj5 == null) {
                    obj5 = null;
                }
                r14 = (ᛱᛳᲈᲀ) obj5;
            } else {
                r14 = null;
            }
            if (r9 != null) {
                Object obj6 = r9.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲁᛵᲀᛵ);
                if (obj6 == null) {
                    obj6 = null;
                }
                r15 = (ᛱᛳᲈᲀ) obj6;
            } else {
                r15 = null;
            }
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r14, r15)) {
                if (r14 == null) {
                    r6.ᲁᛵᛵᛶ(r8, i3, true);
                } else if (r15 == null) {
                    r6.ᲁᛵᛵᛶ(r8, i3, false);
                } else {
                    autofillManager.notifyValueChanged(r8, i3, r15.ᛶᛴᛵᲁ);
                }
            }
            boolean z = r19 != null && r19.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(ᛲᛵᲁᛷ.ᛵᛷᛶ);
            boolean z2 = r9 != null && r9.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(ᛲᛵᲁᛷ.ᛵᛷᛶ);
            if (z != z2) {
                ᲇᲈᲈᲇ r7 = r5.ᲁᲈᛳᛸ;
                if (z2) {
                    r7.ᛶᛴᛵᲁ(i3);
                } else {
                    r7.ᲇᛸᛵᛶ(i3);
                }
            }
        }
    }
}
