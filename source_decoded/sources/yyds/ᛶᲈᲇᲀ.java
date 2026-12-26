package yyds;

import android.widget.SeekBar;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲈᲇᲀ implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ TextView ᲈᛵᲇᛶ;

    public /* synthetic */ ᛶᲈᲇᲀ(TextView textView, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = textView;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        byte b = this.ᛶᛴᛵᲁ;
        TextView textView = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                textView.setText(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Float.valueOf(i / 10.0f)}, 1, "%.1f", -360782092570624L).concat("x"));
                break;
            case 1:
                textView.setText(i + "sp");
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛶᛵ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[38], Integer.valueOf(i));
                ᲁᛴᛱᛵ.ᛸᛴᲈᛳ();
                break;
            case 2:
                textView.setText(String.valueOf(i));
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛳᲁᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[40], Integer.valueOf(i));
                ᲁᛴᛱᛵ.ᛸᛴᲈᛳ();
                break;
            case 3:
                textView.setText(i + "dp");
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛸᛲᲁᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[42], Integer.valueOf(i));
                ᲁᛴᛱᛵ.ᛸᛴᲈᛳ();
                break;
            default:
                textView.setText(i + "dp");
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛶᛷᛷᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[43], Integer.valueOf(i));
                ᲁᛴᛱᛵ.ᛸᛴᲈᛳ();
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        long j;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                j = -360833632178176L;
                break;
            case 1:
                j = -313919704403968L;
                break;
            case 2:
                j = -295180762091520L;
                break;
            case 3:
                j = -79624943439872L;
                break;
            default:
                j = -124120804626432L;
                break;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        long j;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                j = -360867991916544L;
                break;
            case 1:
                j = -313954064142336L;
                break;
            case 2:
                j = -295215121829888L;
                break;
            case 3:
                j = -79659303178240L;
                break;
            default:
                j = -124155164364800L;
                break;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
    }
}
