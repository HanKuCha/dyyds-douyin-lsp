package yyds;

import android.view.View;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛲᲁᛵ implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲇᛲᛲᛳ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛳᛲᲁᛵ(Object obj, Object obj2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛲᛲᛳ = obj2;
    }

    private final void ᛶᛴᛵᲁ(SeekBar seekBar) {
    }

    private final void ᲈᛵᲇᛶ(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲇᛲᛲᛳ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (z) {
                    ((ᛶᲀᛳᛲ) obj2).ᛴᛱᛲᛵ = null;
                    ((ᲀᛸᲁᛱ) obj).ᲁᲈᲁᛶ(Integer.valueOf(i));
                }
                break;
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357436313047040L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛴᲀᛵᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[80], Integer.valueOf(i));
                ((TextView) obj2).setText(String.valueOf(i));
                ᛴᛷᲇᲈ.ᲇᛲᛲᛳ((View) obj);
                ᛵᛲᛴᛵ.ᲈᛵᲇᛶ(ᛵᛲᛴᛵ.ᛶᛴᛵᲁ);
                break;
            case 2:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-310810148081664L);
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append('%');
                ((TextView) obj2).setText(sb.toString());
                ((ᲀᛸᲁᛱ) obj).ᲁᲈᲁᛶ(Integer.valueOf(i));
                ᲇᛷᛱᛷ.ᛶᛴᛵᲁ();
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-332993654165504L);
                if (z) {
                    ((EditText) obj2).setText(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Float.valueOf((float) Math.exp(((((double) i) / 1000.0d) * 3.4011973667609943d) - 2.3025850780928847d))}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-333006539067392L), -333028013903872L));
                    ((ᛵᛶᲈᛷ) obj).ᲈᛵᲇᛶ();
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        long j;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return;
            case 1:
                j = -357449197948928L;
                break;
            case 2:
                j = -310844507820032L;
                break;
            default:
                j = -333079553511424L;
                break;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        long j;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return;
            case 1:
                j = -357462082850816L;
                break;
            case 2:
                j = -310878867558400L;
                break;
            default:
                j = -333092438413312L;
                break;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
    }
}
