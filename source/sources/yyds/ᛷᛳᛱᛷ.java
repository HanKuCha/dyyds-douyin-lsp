package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public class ᛷᛳᛱᛷ {

    @ᛲᛱᲀᛲ("audio_content_type")
    public String ᛶᛴᛵᲁ;

    @ᛲᛱᲀᛲ("resource_url")
    public ᛷᛲᲇᛵ ᛸᛲᛵᲁ;

    @ᛲᛱᲀᛲ("md5")
    public String ᲇᛲᛲᛳ;

    @ᛲᛱᲀᛲ("voice_wave")
    public List<Float> ᲇᛸᛵᛶ;

    @ᛲᛱᲀᛲ("duration")
    public long ᲈᛵᲇᛶ;

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1427037788573696L));
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append('\'');
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1427175227527168L));
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᲈᛵᲇᛶ, -1427226767134720L);
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append('\'');
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1427261126873088L));
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1427291191644160L));
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append('}');
        return sb.toString();
    }
}
