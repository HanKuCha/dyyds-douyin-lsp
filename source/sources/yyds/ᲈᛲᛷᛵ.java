package yyds;

import android.media.MediaPlayer;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛲᛷᛵ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲁᛸᛲᛶ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲈᛲᛷᛵ(ᲁᛸᛲᛶ r1, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        MediaPlayer mediaPlayer;
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛱᲇᛶ r2 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        ᲁᛸᛲᛶ r3 = this.ᲁᲈᛳᛸ;
        int i = 0;
        Object[] objArr = 0;
        ᛲᛲᛷ r6 = null;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Spinner spinner = r3.ᛸᛳᛶᲁ;
                TextView textView = r3.ᲁᛵᛵᛶ;
                boolean z = this.ᛷᲈᛸᲀ;
                try {
                    if (!z) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        textView.setVisibility(0);
                        ᛳᛶᲈᲇ r11 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        ᛷᲀᛸᛱ r12 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                        ᛷᲁᲇᛱ r8 = new ᛷᲁᲇᛱ(r3, r6, objArr == true ? 1 : 0);
                        this.ᛷᲈᛸᲀ = true;
                        obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r12, r8, this);
                        if (obj == r2) {
                            return r2;
                        }
                    } else {
                        if (!z) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-134918352408576L));
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    List list = (List) obj;
                    r3.ᛸᛲᲁᲀ = list;
                    ArrayAdapter arrayAdapter = new ArrayAdapter(r3.ᛶᛴᛵᲁ, 1712062583, list);
                    arrayAdapter.setDropDownViewResource(1712062584);
                    spinner.setAdapter((SpinnerAdapter) arrayAdapter);
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    String str = (String) ᛷᛸᛵᛴ.ᛸᛴᲈᛶ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[218]);
                    if (str.length() > 0) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                i = -1;
                            } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲇᲈᛳᛲ) it.next()).ᛶᛴᛵᲁ, str)) {
                                i++;
                            }
                        }
                        if (i >= 0) {
                            spinner.setSelection(i);
                        }
                    }
                    textView.setVisibility(8);
                    return r1;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-134785208422400L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, e2);
                    textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-134823863128064L));
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-134871107768320L) + e2.getMessage());
                    return r1;
                }
            default:
                boolean z2 = this.ᛷᲈᛸᲀ;
                if (z2 && !z2) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-360099192770560L));
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                while (r3.ᛷᲇᛲᛷ && (mediaPlayer = r3.ᛱᛸᛷᛸ) != null && mediaPlayer.isPlaying()) {
                    try {
                        int currentPosition = mediaPlayer.getCurrentPosition();
                        int duration = mediaPlayer.getDuration();
                        if (duration > 0) {
                            r3.ᲇᲈᛷᲈ.setProgress((currentPosition * 100) / duration);
                            r3.ᛳᲈᲁᛲ.setText(ᲁᛸᛲᛶ.ᛸᛲᛵᲁ(currentPosition));
                        }
                    } catch (Exception e3) {
                        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-360060538064896L) + e3.getMessage();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (str3.length() != 0) {
                            int length = str3.length();
                            int i2 = 0;
                            while (i2 < length) {
                                int i3 = i2 + 2000;
                                if (i3 > length) {
                                    i3 = length;
                                }
                                String strSubstring = str3.substring(i2, i3);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                i2 = i3;
                            }
                        }
                    }
                    this.ᛷᲈᛸᲀ = true;
                    if (ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(100L, this) == r2) {
                        return r2;
                    }
                    break;
                }
                return r1;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return ((ᲈᛲᛷᛵ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        byte b = this.ᲀᛵᛵᲁ;
        ᲁᛸᛲᛶ r1 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲈᛲᛷᛵ(r1, r3, (byte) 0);
            default:
                return new ᲈᛲᛷᛵ(r1, r3, (byte) 1);
        }
    }
}
