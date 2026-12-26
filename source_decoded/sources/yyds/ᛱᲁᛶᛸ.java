package yyds;

import android.media.MediaPlayer;
import android.os.Handler;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛶᛸ implements Runnable {
    public final /* synthetic */ MediaPlayer ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛴᛱᛲᛵ;
    public final /* synthetic */ TextView ᛷᲈᛸᲀ;
    public final /* synthetic */ Handler ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲀᛵᛵᲁ;
    public final /* synthetic */ long ᲁᲈᲁᛶ;

    public ᛱᲁᛶᛸ(ᛶᲀᛳᛲ r1, MediaPlayer mediaPlayer, long j, Handler handler, ᛶᲀᛳᛲ r6, TextView textView) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = mediaPlayer;
        this.ᲁᲈᲁᛶ = j;
        this.ᛸᛳᛱᛷ = handler;
        this.ᲀᛵᛵᲁ = r6;
        this.ᛷᲈᛸᲀ = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ᛶᲀᛳᛲ r0 = this.ᛴᛱᛲᛵ;
        Object obj = r0.ᛴᛱᛲᛵ;
        Handler handler = this.ᛸᛳᛱᛷ;
        MediaPlayer mediaPlayer = this.ᛲᛲᛸᲈ;
        if (obj == mediaPlayer && mediaPlayer.isPlaying() && mediaPlayer.getCurrentPosition() < this.ᲁᲈᲁᛶ) {
            handler.postDelayed(this, 80L);
        } else {
            ᛱᲇᛵ.ᲇᲈᛱᛵ(this.ᲀᛵᛵᲁ, handler, r0, this.ᛷᲈᛸᲀ);
        }
    }
}
