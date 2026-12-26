package yyds;

import android.view.View;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲁᛲᲈ implements View.OnClickListener {
    public final /* synthetic */ ᲇᲇᛶᲀ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛵᲁᛲᲈ(ᲇᲇᛶᲀ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        ᲇᲇᛶᲀ r6 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᲇᲇᛶ r0 = r6.ᛲᛴᲁᛷ;
                EditText editText = r6.ᲁᲈᲁᛶ;
                if (editText != null) {
                    r0.ᲈᛴᛱᲇ(editText, false);
                }
                ᛱᛴᲀᲁ.ᛸᛴᲈᛳ(view);
                ᛳᲇᲇᛶ r2 = r0.ᲇᛵᲀᛷ;
                ᛲᲀᛶᛵ r4 = r0.ᛸᛲᲁᲀ;
                if (r4 != null) {
                    if (r4 instanceof ᲈᛱᲁᛷ) {
                        if (!((ᲈᛱᲁᛷ) r0.ᛸᛲᲁᲀ).ᲈᛵᲇᛶ(r0.ᲇᛵᲀᛷ, editText != null ? editText.getText().toString() : "")) {
                            r6.ᛶᛴᛵᲁ(view);
                        }
                        break;
                    } else if (r4 instanceof ᲀᲀᛳᛴ) {
                        if (!((ᲀᲀᛳᛴ) r4).ᛶᛴᛵᲁ(r2)) {
                            r6.ᛶᛴᛵᲁ(view);
                        }
                        break;
                    } else if ((r4 instanceof ᛵᛷᛳᲁ) && !((ᛵᛷᛳᲁ) r4).ᛶᛴᛵᲁ(r2)) {
                        r6.ᛶᛴᛵᲁ(view);
                        break;
                    }
                } else {
                    r6.ᛶᛴᛵᲁ(view);
                    break;
                }
                break;
            case 1:
                ᛳᲇᲇᛶ r1 = r6.ᛲᛴᲁᛷ;
                EditText editText2 = r6.ᲁᲈᲁᛶ;
                if (editText2 != null) {
                    r1.ᲈᛴᛱᲇ(editText2, false);
                }
                ᛱᛴᲀᲁ.ᛸᛴᲈᛳ(view);
                ᛳᲇᲇᛶ r3 = r1.ᲇᛵᲀᛷ;
                ᲀᲀᛳᛴ r5 = r1.ᛶᛷᛷᛶ;
                if (r5 == null) {
                    r6.ᛶᛴᛵᲁ(view);
                } else if (!(r5 instanceof ᲈᛱᲁᛷ)) {
                    if (!(r5 instanceof ᛵᛷᛳᲁ)) {
                        if (!r5.ᛶᛴᛵᲁ(r3)) {
                            r6.ᛶᛴᛵᲁ(view);
                        }
                    } else if (!((ᛵᛷᛳᲁ) r5).ᛶᛴᛵᲁ(r3)) {
                        r6.ᛶᛴᛵᲁ(view);
                    }
                } else if (!((ᲈᛱᲁᛷ) r1.ᛶᛷᛷᛶ).ᲈᛵᲇᛶ(r1.ᲇᛵᲀᛷ, editText2 != null ? editText2.getText().toString() : "")) {
                    r6.ᛶᛴᛵᲁ(view);
                }
                break;
            case 2:
                ᛳᲇᲇᛶ r7 = r6.ᛲᛴᲁᛷ;
                EditText editText3 = r6.ᲁᲈᲁᛶ;
                if (editText3 != null) {
                    r7.ᲈᛴᛱᲇ(editText3, false);
                }
                ᛱᛴᲀᲁ.ᛸᛴᲈᛳ(view);
                ᛱᛴᲀᲁ r8 = r7.ᲇᛵᲀᛷ;
                ᲀᲀᛳᛴ r9 = r7.ᲀᛱᛶ;
                if (r9 == null) {
                    r6.ᛶᛴᛵᲁ(view);
                } else if (!(r9 instanceof ᛵᛷᛳᲁ)) {
                    if (!r9.ᛶᛴᛵᲁ(r8)) {
                        r6.ᛶᛴᛵᲁ(view);
                    }
                } else if (!((ᛵᛷᛳᲁ) r9).ᛶᛴᛵᲁ(r8)) {
                    r6.ᛶᛴᛵᲁ(view);
                }
                break;
            default:
                r6.ᛶᛴᛵᲁ(view);
                break;
        }
    }
}
