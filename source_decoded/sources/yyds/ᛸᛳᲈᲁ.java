package yyds;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᲈᲁ implements ᛴᛵᛷᛸ {
    public final /* synthetic */ ᲀᲇᛷᛶ ᛴᛱᛲᛵ;

    public ᛸᛳᲈᲁ(EmojiCompatInitializer emojiCompatInitializer, ᲀᲇᛷᛶ r2) {
        this.ᛴᛱᛲᛵ = r2;
    }

    @Override // yyds.ᛴᛵᛷᛸ
    public final void ᲇᛲᛲᛳ() {
        ᛱᲈᛸᛷ.ᛶᛴᛵᲁ(Looper.getMainLooper()).postDelayed(new ᲈᛳᲈᛳ((byte) 1), 500L);
        this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ(this);
    }
}
