package yyds;

import android.media.MediaPlayer;
import android.widget.EditText;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛳᛳᲁᛸ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᲁᛸᛲᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛳᲁᛸ(ᲁᛸᛲᛶ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:60:0x022c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0231  */
    /* JADX WARN: Code duplicated, block: B:64:0x024f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0266  */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0266, please report this as an issue */
    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        File file;
        long length;
        MediaPlayer mediaPlayer;
        byte b = this.ᛴᛱᛲᛵ;
        ᲁᛸᛲᛶ r1 = this.ᛲᛲᛸᲈ;
        byte b2 = 0;
        ᛲᛱᛴᲀ r3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        int i = -1;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᲇᲇᲇ r13 = (ᛶᲇᲇᲇ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108353979682816L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108405519290368L);
                StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108461353865216L));
                String str = r13.ᲈᛵᲇᛶ;
                ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, str, -108500008570880L);
                String str2 = r13.ᲇᛸᛵᛶ;
                sb.append(str2);
                String string = sb.toString();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (string.length() != 0) {
                    int length2 = string.length();
                    int i2 = 0;
                    while (i2 < length2) {
                        int i3 = i2 + 2000;
                        if (i3 > length2) {
                            i3 = length2;
                        }
                        String strSubstring = string.substring(i2, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i2 = i3;
                    }
                }
                Iterator it = r1.ᛸᛲᲁᲀ.iterator();
                int i4 = 0;
                while (it.hasNext()) {
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲇᲈᛳᛲ) it.next()).ᛶᛴᛵᲁ, r13.ᲇᛲᛲᛳ)) {
                        i = i4;
                        if (i >= 0) {
                            r1.ᛸᛳᛶᲁ.setSelection(i);
                        }
                        r1.ᲁᛵᲀᛵ.setText(str);
                        file = new File(str2);
                        StringBuilder sb2 = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108530073341952L));
                        sb2.append(file.exists());
                        sb2.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108577317982208L));
                        if (file.exists()) {
                            length = file.length();
                        } else {
                            length = 0;
                        }
                        sb2.append(length);
                        sb2.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108607382753280L));
                        ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(sb2.toString());
                        if (file.exists()) {
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108637447524352L) + file.getName());
                            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108688987131904L) + file.getAbsolutePath());
                        } else {
                            r1.ᛶᛷᛷᛶ = file;
                            r1.ᛵᲇᛴᲇ.setVisibility(8);
                            r1.ᛸᛴᲈᛳ.setVisibility(8);
                            r1.ᲈᛴᛱᲇ.setVisibility(0);
                            r1.ᲇᛸᛵᛶ(file);
                        }
                    } else {
                        i4++;
                    }
                    break;
                }
                if (i >= 0) {
                    r1.ᛸᛳᛶᲁ.setSelection(i);
                }
                r1.ᲁᛵᲀᛵ.setText(str);
                file = new File(str2);
                StringBuilder sb3 = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108530073341952L));
                sb3.append(file.exists());
                sb3.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108577317982208L));
                if (file.exists()) {
                    length = file.length();
                } else {
                    length = 0;
                }
                sb3.append(length);
                sb3.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108607382753280L));
                ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(sb3.toString());
                if (file.exists()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108637447524352L) + file.getName());
                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108688987131904L) + file.getAbsolutePath());
                } else {
                    r1.ᛶᛷᛷᛶ = file;
                    r1.ᛵᲇᛴᲇ.setVisibility(8);
                    r1.ᛸᛴᲈᛳ.setVisibility(8);
                    r1.ᲈᛴᛱᲇ.setVisibility(0);
                    r1.ᲇᛸᛵᛶ(file);
                }
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                File file2 = (File) obj2;
                ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107701144653824L) + iIntValue + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107791338967040L) + file2.getAbsolutePath());
                if (r1.ᲇᛵᲀᛷ == iIntValue && (mediaPlayer = r1.ᛱᛸᛷᛸ) != null && mediaPlayer.isPlaying()) {
                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107821403738112L));
                    r1.ᲁᛱᲇᛳ();
                    ᲈᛱᲇᛲ r12 = r1.ᛶᲈᛸ;
                    if (r12 != null) {
                        r12.ᛸᛳᛱᛷ(-1);
                    }
                } else {
                    r1.ᲁᛱᲇᛳ();
                    ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                    ᛵᛸᛶᛳ.ᛸᛴᲈᛳ();
                    try {
                        ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107842878574592L));
                        MediaPlayer mediaPlayer2 = new MediaPlayer();
                        r1.ᛱᛸᛷᛸ = mediaPlayer2;
                        r1.ᲇᛵᲀᛷ = iIntValue;
                        ᲈᛱᲇᛲ r4 = r1.ᛶᲈᛸ;
                        if (r4 != null) {
                            r4.ᛸᛳᛱᛷ(iIntValue);
                        }
                        mediaPlayer2.setOnPreparedListener(new ᛵᛷᛲᛸ(r1, (byte) 1));
                        mediaPlayer2.setOnCompletionListener(new ᛲᛴᛱ(r1, mediaPlayer2, b2));
                        mediaPlayer2.setOnErrorListener(new ᛷᲁᲁᲁ(r1, b2));
                        mediaPlayer2.setDataSource(file2.getAbsolutePath());
                        mediaPlayer2.prepareAsync();
                    } catch (Exception e) {
                        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107872943345664L) + e.getMessage();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
                        r1.ᲁᛱᲇᛳ();
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107903008116736L));
                    }
                }
                break;
            default:
                ((Integer) obj).getClass();
                ᛵᛶᛷᲁ r14 = (ᛵᛶᛷᲁ) obj2;
                boolean z = r14.ᲈᛵᲇᛶ;
                File file3 = r14.ᛶᛴᛵᲁ;
                ᲁᛸᛲᛶ r6 = this.ᛲᛲᛸᲈ;
                if (z) {
                    String absolutePath = file3.getAbsolutePath();
                    r6.ᛷᲈᛸᲀ(absolutePath);
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17047269937152L);
                    ᛷᛸᛵᛴ.ᲁᲁᲁᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[220], absolutePath);
                    EditText editText = r6.ᛷᲈᛸᲀ;
                    if (editText != null) {
                        editText.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107164273741824L));
                    }
                } else if (!r6.ᛷᲀᛸᛶ) {
                    long j = r6.ᛶᛲᲈᲈ + 1;
                    r6.ᛶᛲᲈᲈ = j;
                    if (r6.ᲇᲀᛴᛸ != null) {
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r6.ᛵᛸᛵᛴ, new ᛵᛲᛷᛴ(r6, j, file3, null, (byte) 2));
                    } else {
                        ᲈᛱᲇᛲ r15 = r6.ᛶᲈᛸ;
                        i = r15 != null ? r15.ᲁᲈᲁᛶ(file3) : -1;
                        if (i >= 0) {
                            ᲈᛱᲇᛲ r16 = r6.ᛶᲈᛸ;
                            if (r16 != null) {
                                r16.ᲀᛵᛵᲁ(i);
                            }
                            r6.ᛸᛳᛶᲁ();
                        }
                    }
                }
                break;
        }
        return r3;
        return r3;
    }
}
