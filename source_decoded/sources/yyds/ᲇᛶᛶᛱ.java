package yyds;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᛶᛱ extends ᲈᛳᛷᛷ {
    public final /* synthetic */ byte ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;

    public /* synthetic */ ᲇᛶᛶᛱ(Object obj, byte b) {
        this.ᛸᛳᛱᛷ = b;
        this.ᲀᛵᛵᲁ = obj;
    }

    @Override // yyds.ᲈᛳᛷᛷ
    public final void ᛳᲈᲁᛲ() {
        ᛳᲈᛵᛱ r6;
        byte b = this.ᛸᛳᛱᛷ;
        ᲀᲈᛳᛸ r1 = ᲀᲈᛳᛸ.ᲁᲈᲁᛶ;
        Object obj = this.ᲀᛵᛵᲁ;
        byte b2 = 1;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛷᲇᛸ r7 = ((ᛳᛳᛸᛳ) obj).ᲈᛶᛱᛳ;
                r7.ᛲᛴᲁᛷ = true;
                r7.ᲁᛱᲀᲈ(r1);
                r7.getClass();
                new ᛶᛷᛵᛴ((byte) 1).ᛴᛱᛲᛵ(r7.ᲀᛱᛶ);
                ᛱᛷᲇᛸ r0 = r7.ᲀᛱᛶ;
                r7.ᛱᛸᛷᛸ();
                r7.ᛶᛷᛷᛶ();
                break;
            case 1:
                ᲇᲇᛶᲀ r2 = (ᲇᲇᛶᲀ) obj;
                EditText editText = r2.ᲁᲈᲁᛶ;
                ᛳᲇᲇᛶ r4 = r2.ᛲᛴᲁᛷ;
                r4.ᛲᛴᲁᛷ = true;
                r4.ᲁᛱᲀᲈ(r1);
                r4.ᛱᛸᛷᛸ();
                new ᛶᛷᛵᛴ((byte) 2).ᛴᛱᛲᛵ(r4.ᲇᛵᲀᛷ);
                ᛳᲇᲇᛶ r3 = r4.ᲇᛵᲀᛷ;
                ᛳᛱᛶᛸ r5 = r4.ᛵᛸᛵᛴ;
                if (r5 == null) {
                    r5 = new ᛳᛱᛶᛸ(r2, b2);
                    r4.ᛵᛸᛵᛴ = r5;
                }
                r5.ᛷᲈᛸᲀ(r3);
                r4.ᲇᲈᛱᛵ.getClass();
                ᛳᲇᲇᛶ r8 = r4.ᲇᛵᲀᛷ;
                if (!(r8 instanceof ᲁᛳᲇᛳ) || !r4.ᛵᛷᛶ) {
                    if ((r8 instanceof ᲁᛳᲇᛳ) && (r6 = r4.ᛶᛱᛸᛲ) != null && r6.ᛸᛲᛵᲁ) {
                        editText.clearFocus();
                        editText.requestFocus();
                        editText.selectAll();
                        break;
                    }
                } else {
                    editText.postDelayed(new ᛵᲁᲈᲁ(this, (byte) 12), 300L);
                    break;
                }
                break;
            default:
                ᛳᲁᛶᛳ r9 = (ᛳᲁᛶᛳ) obj;
                ᛵᲀᛲᲀ r10 = r9.ᛸᛳᛱᛷ;
                r10.ᛲᛴᲁᛷ = true;
                r10.ᲁᛱᲀᲈ(r1);
                r9.ᲈᛵᲇᛶ.setAlpha(0.0f);
                r9.bkg.post(new ᛵᲁᲈᲁ(this, (byte) 20));
                break;
        }
    }

    @Override // yyds.ᲈᛳᛷᛷ
    public final void ᲇᲈᛷᲈ() {
        switch (this.ᛸᛳᛱᛷ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᛳᛸᛳ r3 = (ᛳᛳᛸᛳ) this.ᲀᛵᛵᲁ;
                ᛱᛷᲇᛸ r0 = r3.ᲈᛶᛱᛳ;
                r0.ᛲᛴᲁᛷ = false;
                new ᛶᛷᛵᛴ((byte) 1).ᲇᛲᛲᛳ(r0.ᲀᛱᛶ);
                ᛱᛷᲇᛸ r1 = r0.ᲀᛱᛶ;
                r0.ᲁᛱᲀᲈ(ᲀᲈᛳᛸ.ᛴᛱᛲᛵ);
                r0.dialogImpl = null;
                r3.ᛶᛴᛵᲁ = null;
                WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
                break;
            case 1:
                ᛳᲇᲇᛶ r4 = ((ᲇᲇᛶᲀ) this.ᲀᛵᛵᲁ).ᛲᛴᲁᛷ;
                r4.ᛲᛴᲁᛷ = false;
                new ᛶᛷᛵᛴ((byte) 2).ᲇᛲᛲᛳ(r4.ᲇᛵᲀᛷ);
                r4.ᲁᛱᲀᲈ(ᲀᲈᛳᛸ.ᛴᛱᛲᛵ);
                WeakReference weakReference2 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
                break;
            default:
                ((ᛳᲁᛶᛳ) this.ᲀᛵᛵᲁ).ᛸᛳᛱᛷ.ᲁᛳᛵᲀ();
                break;
        }
    }
}
