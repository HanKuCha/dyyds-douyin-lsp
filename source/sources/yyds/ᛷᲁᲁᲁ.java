package yyds;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛷᲁᲁᲁ implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᲁᛸᛲᛶ ᲈᛵᲇᛶ;

    public /* synthetic */ ᛷᲁᲁᲁ(ᲁᛸᛲᛶ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        byte b = this.ᛶᛴᛵᲁ;
        ᲁᛸᛲᛶ r0 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (r0.ᛱᛸᛷᛸ == mediaPlayer) {
                    r0.ᲇᛵᲀᛷ = -1;
                    ᲈᛱᲇᛲ r1 = r0.ᛶᲈᛸ;
                    if (r1 != null) {
                        r1.ᛸᛳᛱᛷ(-1);
                    }
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109212973142016L));
                }
                break;
            default:
                if (r0.ᛱᛸᛷᛸ == mediaPlayer) {
                    r0.ᛷᲇᛲᛷ = false;
                    r0.ᛲᲁᛷᛶ = false;
                    r0.ᛲᛴᲁᛷ();
                    r0.ᛶᛱᛳᛸ.setImageResource(1711800700);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108946685169664L));
                }
                break;
        }
        return true;
    }
}
