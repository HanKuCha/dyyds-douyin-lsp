package yyds;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᛸᲈ implements View.OnClickListener {
    public final /* synthetic */ ᛳᛳᛸᛳ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛷᛸᛸᲈ(ᛳᛳᛸᛳ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛳᛳᛸᛳ r2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛷᲇᛸ r3 = r2.ᲈᛶᛱᛳ;
                r3.getClass();
                ᛱᛴᲀᲁ.ᛸᛴᲈᛳ(view);
                r3.ᛷᲀᛸᛶ = 3;
                ᛵᛷᛳᲁ r4 = r3.ᛷᲀᛴᛱ;
                if (r4 == null) {
                    r3.ᛶᛵ();
                } else if (!(r4 instanceof ᲀᲀᛳᛴ)) {
                    if (!r4.ᛶᛴᛵᲁ(r3.ᲀᛱᛶ)) {
                        r3.ᛶᛵ();
                    }
                } else if (!((ᲀᲀᛳᛴ) r4).ᛶᛴᛵᲁ(r3.ᲀᛱᛶ)) {
                    r3.ᛶᛵ();
                }
                break;
            case 1:
                ᛱᛷᲇᛸ r5 = r2.ᲈᛶᛱᛳ;
                r5.getClass();
                ᛱᛴᲀᲁ.ᛸᛴᲈᛳ(view);
                r5.ᛷᲀᛸᛶ = 4;
                ᛱᛷᲇᛸ r6 = r5.ᲀᛱᛶ;
                ᛲᲀᛶᛵ r0 = r5.ᛶᛲᲈᲈ;
                if (r0 != null) {
                    if (r0 instanceof ᲀᲀᛳᛴ) {
                        if (!((ᲀᲀᛳᛴ) r0).ᛶᛴᛵᲁ(r6)) {
                            r5.ᛶᛵ();
                        }
                        break;
                    } else if ((r0 instanceof ᛵᛷᛳᲁ) && !((ᛵᛷᛳᲁ) r0).ᛶᛴᛵᲁ(r6)) {
                        r5.ᛶᛵ();
                        break;
                    }
                } else {
                    r5.ᛶᛵ();
                    break;
                }
                break;
            case 2:
                ᛱᛷᲇᛸ r7 = r2.ᲈᛶᛱᛳ;
                r7.getClass();
                ᛱᛴᲀᲁ.ᛸᛴᲈᛳ(view);
                r7.ᛷᲀᛸᛶ = 2;
                ᛱᛷᲇᛸ r8 = r7.ᲀᛱᛶ;
                ᛲᲀᛶᛵ r1 = r7.ᛵᛱᛲᛴ;
                if (r1 != null) {
                    if (r1 instanceof ᲀᲀᛳᛴ) {
                        if (!((ᲀᲀᛳᛴ) r1).ᛶᛴᛵᲁ(r8)) {
                            r7.ᛶᛵ();
                        }
                        break;
                    } else if ((r1 instanceof ᛵᛷᛳᲁ) && !((ᛵᛷᛳᲁ) r1).ᛶᛴᛵᲁ(r8)) {
                        r7.ᛶᛵ();
                        break;
                    }
                } else {
                    r7.ᛶᛵ();
                    break;
                }
                break;
            case 3:
                if (r2.ᲈᛶᛱᛳ.ᲇᛱᲈᛵ == null) {
                    r2.ᛶᛴᛵᲁ(view);
                }
                break;
            default:
                r2.ᲈᛵᲇᛶ.callOnClick();
                break;
        }
    }
}
