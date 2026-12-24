package yyds;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.SeekBar;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛸᛸᲈ implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ int ᛸᛲᛵᲁ;
    public final /* synthetic */ Object ᲇᛲᛲᛳ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public ᛶᛸᛸᲈ(ᛷᛳᛸᛳ r1, Context context, ᛶᲀᛳᛲ r3, int i) {
        this.ᛶᛴᛵᲁ = (byte) 2;
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = i;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        byte b = this.ᛶᛴᛵᲁ;
        int i2 = this.ᛸᛲᛵᲁ;
        Object obj = this.ᲇᛲᛲᛳ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-354374001364992L);
                if (z) {
                    ((EditText) obj2).setText(String.valueOf(i - i2));
                    ((ᛵᛶᲈᛷ) obj).ᲈᛵᲇᛶ();
                }
                break;
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394038024343552L);
                if (z) {
                    ((EditText) obj2).setText(String.valueOf(i - i2));
                    ((ᛵᛶᲈᛷ) obj).ᲈᛵᲇᛶ();
                }
                break;
            default:
                ᛷᛳᛸᛳ r4 = (ᛷᛳᛸᛳ) obj2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-363908828762112L);
                if (z) {
                    Object tag = r4.ᛴᛱᛲᛵ.getTag();
                    ᛱᛱᛷᲀ r5 = tag instanceof ᛱᛱᛷᲀ ? (ᛱᛱᛷᲀ) tag : null;
                    if (r5 != null) {
                        View view = ᛸᲁᲇᛱ.ᲀᛵᛵᲁ(r5.ᛸᛲᛵᲁ);
                        if (view != null) {
                            view.setAlpha(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i, 0, 100) / 100.0f);
                            ᲀᛷᛳᛷ r6 = ᲀᛷᛳᛷ.ᛶᛴᛵᲁ;
                            boolean zEquals = r5.ᲇᛸᛵᛶ.equals(((ᛶᲀᛳᛲ) obj).ᛴᛱᛲᛵ);
                            r6.getClass();
                            ᲀᛷᛳᛷ.ᛶᛴᛵᲁ(r4, r5, zEquals, i2);
                        } else {
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-363943188500480L).concat(r5.ᲇᛲᛲᛳ));
                        }
                    }
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        long j;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                j = -354386886266880L;
                break;
            case 1:
                j = -394050909245440L;
                break;
            default:
                j = -363977548238848L;
                break;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        long j;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                j = -354399771168768L;
                break;
            case 1:
                j = -394063794147328L;
                break;
            default:
                j = -364011907977216L;
                break;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
    }

    public /* synthetic */ ᛶᛸᛸᲈ(EditText editText, ᛵᛶᲈᛷ r2, int i, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = editText;
        this.ᲇᛲᛲᛳ = r2;
        this.ᛸᛲᛵᲁ = i;
    }
}
