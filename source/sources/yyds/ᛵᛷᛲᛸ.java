package yyds;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛵᛷᛲᛸ implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᲁᛸᛲᛶ ᲈᛵᲇᛶ;

    public /* synthetic */ ᛵᛷᛲᛸ(ᲁᛸᛲᛶ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        byte b = this.ᛶᛴᛵᲁ;
        ᲁᛸᛲᛶ r2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (r2.ᛱᛸᛷᛸ == mediaPlayer && !r2.ᲇᛱᲈᛵ) {
                    r2.ᛲᲁᛷᛶ = true;
                    r2.ᛲᲀᛳᛶ.setText(ᲁᛸᛲᛶ.ᛸᛲᛵᲁ(mediaPlayer.getDuration()));
                    r2.ᛳᲈᲁᛲ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108895145562112L));
                    r2.ᲇᲈᛷᲈ.setProgress(0);
                    r2.ᛶᛱᛳᛸ.setImageResource(1711800700);
                    r2.ᛸᛳᛶᲁ();
                    break;
                }
                break;
            default:
                if (r2.ᛱᛸᛷᛸ == mediaPlayer && !r2.ᲇᛱᲈᛵ) {
                    mediaPlayer.start();
                    break;
                }
                break;
        }
    }
}
