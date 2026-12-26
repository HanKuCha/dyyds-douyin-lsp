package yyds;

import android.media.MediaPlayer;
import android.widget.SeekBar;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛱᲀᛱ implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛲᛱᲀᛱ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    private final void ᛶᛴᛵᲁ(SeekBar seekBar) {
    }

    private final void ᛸᛲᛵᲁ(SeekBar seekBar) {
    }

    private final void ᲇᛲᛲᛳ(SeekBar seekBar) {
    }

    private final void ᲈᛵᲇᛶ(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        MediaPlayer mediaPlayer;
        String string;
        byte b = this.ᛶᛴᛵᲁ;
        int i2 = 100;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛸᛲᛶ r3 = (ᲁᛸᛲᛶ) obj;
                if (z && (mediaPlayer = r3.ᛱᛸᛷᛸ) != null) {
                    int duration = (mediaPlayer.getDuration() * i) / 100;
                    MediaPlayer mediaPlayer2 = r3.ᛱᛸᛷᛸ;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.seekTo(duration);
                    }
                    break;
                }
                break;
            case 1:
                ((ᛷᛲᲁᛶ) obj).ᲈᛵᲇᛶ();
                break;
            default:
                TextView textView = ((ᛷᲇᛷᛴ) obj).ᲁᛵᲀᛵ;
                ᛳᛵᛵᛵ.ᛲᛲᛸᲈ.getClass();
                if (i <= 0) {
                    i2 = 0;
                } else {
                    int i3 = i + 34;
                    if (i3 <= 100) {
                        i2 = i3;
                    }
                }
                if (i2 == 0) {
                    string = "跟随抖音";
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(i2);
                    sb.append('%');
                    string = sb.toString();
                }
                textView.setText(string);
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        switch (this.ᛶᛴᛵᲁ) {
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        int i;
        String string;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
            case 1:
                break;
            default:
                ᛳᛵᛵᛵ r0 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                int progress = seekBar.getProgress();
                r0.getClass();
                if (progress <= 0) {
                    i = 0;
                } else {
                    i = progress + 34;
                    if (i > 100) {
                        i = 100;
                    }
                }
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲈᲀᲈᲀ r1 = ᛷᛸᛵᛴ.ᛱᛳᛶᛳ;
                ᛳᛲᲇᲇ[] r2 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                if (((Number) r1.ᛶᛴᛵᲁ(r2[138])).intValue() != i) {
                    r1.ᲇᛲᛲᛳ(r2[138], Integer.valueOf(i));
                    TextView textView = ((ᛷᲇᛷᛴ) this.ᲈᛵᲇᛶ).ᲁᛵᲀᛵ;
                    r0.getClass();
                    int i2 = ᛳᛵᛵᛵ.ᲁᛱᲀᲈ();
                    if (i2 == 0) {
                        string = "跟随抖音";
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(i2);
                        sb.append('%');
                        string = sb.toString();
                    }
                    textView.setText(string);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("已保存，重新打开评论后生效");
                }
                break;
        }
    }
}
