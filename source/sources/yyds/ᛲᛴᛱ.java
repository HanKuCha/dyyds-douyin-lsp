package yyds;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᛴᛱ implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ MediaPlayer ᲇᛲᛲᛳ;
    public final /* synthetic */ ᲁᛸᛲᛶ ᲈᛵᲇᛶ;

    public /* synthetic */ ᛲᛴᛱ(ᲁᛸᛲᛶ r1, MediaPlayer mediaPlayer, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = mediaPlayer;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        byte b = this.ᛶᛴᛵᲁ;
        MediaPlayer mediaPlayer2 = this.ᲇᛲᛲᛳ;
        ᲁᛸᛲᛶ r4 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (r4.ᛱᛸᛷᛸ == mediaPlayer2 && !r4.ᲇᛱᲈᛵ) {
                    r4.ᲇᛵᲀᛷ = -1;
                    ᲈᛱᲇᛲ r5 = r4.ᛶᲈᛸ;
                    if (r5 != null) {
                        r5.ᛸᛳᛱᛷ(-1);
                    }
                    break;
                }
                break;
            default:
                if (r4.ᛱᛸᛷᛸ == mediaPlayer2 && !r4.ᲇᛱᲈᛵ) {
                    r4.ᛷᲇᛲᛷ = false;
                    r4.ᛶᛱᛳᛸ.setImageResource(1711800700);
                    r4.ᛳᲈᲁᛲ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108920915365888L));
                    r4.ᲇᲈᛷᲈ.setProgress(0);
                    try {
                        mediaPlayer2.seekTo(0);
                        break;
                    } catch (Throwable unused) {
                    }
                    r4.ᛲᛴᲁᛷ();
                    break;
                }
                break;
        }
    }
}
