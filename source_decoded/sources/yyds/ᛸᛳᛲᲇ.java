package yyds;

import android.view.View;
import android.widget.SeekBar;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᛳᛲᲇ implements View.OnClickListener {
    public final /* synthetic */ SeekBar ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᛳᛲᲇ(SeekBar seekBar, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = seekBar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        SeekBar seekBar = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (seekBar.getProgress() > 0) {
                    seekBar.setProgress(seekBar.getProgress() - 1);
                }
                break;
            case 1:
                if (seekBar.getProgress() < 100) {
                    seekBar.setProgress(seekBar.getProgress() + 1);
                }
                break;
            case 2:
                int progress = seekBar.getProgress();
                if (progress > 0) {
                    seekBar.setProgress(progress - 1);
                }
                break;
            case 3:
                int progress2 = seekBar.getProgress();
                if (progress2 < seekBar.getMax()) {
                    seekBar.setProgress(progress2 + 1);
                }
                break;
            case 4:
                int progress3 = seekBar.getProgress();
                if (progress3 > seekBar.getMin()) {
                    seekBar.setProgress(progress3 - 1);
                }
                break;
            case 5:
                int progress4 = seekBar.getProgress();
                if (progress4 < seekBar.getMax()) {
                    seekBar.setProgress(progress4 + 1);
                }
                break;
            case 6:
                int progress5 = seekBar.getProgress();
                if (progress5 > 0) {
                    int i = progress5 - 1;
                    if (i < 0) {
                        i = 0;
                    }
                    seekBar.setProgress(i);
                }
                break;
            case 7:
                int progress6 = seekBar.getProgress();
                if (progress6 < seekBar.getMax()) {
                    int i2 = progress6 + 1;
                    seekBar.setProgress(i2 <= 100 ? i2 : 100);
                }
                break;
            case 8:
                int progress7 = seekBar.getProgress();
                if (progress7 > 0) {
                    seekBar.setProgress(progress7 - 1);
                }
                break;
            default:
                int progress8 = seekBar.getProgress();
                if (progress8 < seekBar.getMax()) {
                    seekBar.setProgress(progress8 + 1);
                }
                break;
        }
    }
}
