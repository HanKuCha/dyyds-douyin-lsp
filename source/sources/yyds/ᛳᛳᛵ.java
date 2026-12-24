package yyds;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛳᛵ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛲᛴᲁᛷ;
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public final /* synthetic */ int ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛳᛳᛵ(Object obj, int i, Object obj2, Object obj3, ᛲᛲᛷ r5, byte b) {
        super(2, r5);
        this.ᲀᛵᛵᲁ = b;
        this.ᛶᛲᲁᲀ = obj;
        this.ᲁᲈᛳᛸ = i;
        this.ᲁᛱᲇᛳ = obj2;
        this.ᛲᛴᲁᛷ = obj3;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        int i;
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r7 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = this.ᛲᛴᲁᛷ;
        Object obj3 = this.ᲁᛱᲇᛳ;
        int i2 = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        Object obj4 = this.ᛶᛲᲁᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᛵᲁᲇ r4 = (ᛳᛵᲁᲇ) obj4;
                File file = (File) obj3;
                ᲈᛱᲇᛲ r1 = (ᲈᛱᲇᛲ) obj2;
                boolean z = this.ᛷᲈᛸᲀ;
                if (!z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛳᛶᲈᲇ r0 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛷᲀᛸᛱ r2 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                    ᛷᲁᛷᛷ r10 = new ᛷᲁᛷᛷ(r1, file, null, (byte) 1);
                    this.ᛷᲈᛸᲀ = true;
                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r10, this) == r8) {
                        return r8;
                    }
                } else {
                    if (!z) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343967295606784L));
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                }
                if (r4.ᲇᛲᛲᛳ() != i2 || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᲈᛶᛱᛳ, file.getAbsolutePath()) || (i = r1.ᲁᲈᲁᛶ(file)) == -1) {
                    return r7;
                }
                r1.ᛸᛲᛵᲁ(i);
                return r7;
            default:
                Comment comment = (Comment) obj4;
                boolean z2 = this.ᛷᲈᛸᲀ;
                if (!z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    CommentImageStruct commentImageStruct = (CommentImageStruct) comment.imageList.get(i2);
                    ᛴᲁᲀᛱ r3 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1190028608278528L);
                    r3.getClass();
                    Object obj5 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(commentImageStruct, str), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1190075852918784L));
                    List list = obj5 instanceof List ? (List) obj5 : null;
                    String str2 = list != null ? (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list) : null;
                    ᛵᲀᛲᲀ.ᲀᛱᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1190114507624448L));
                    ᲇᲈᲀᛸ r5 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                    Integer num = (Integer) obj2;
                    this.ᛷᲈᛸᲀ = true;
                    if (ᲇᲈᲀᛸ.ᛸᛳᛱᛷ((Context) obj3, str2, null, comment, num, this, 52) == r8) {
                        return r8;
                    }
                } else {
                    if (!z2) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1190131687493632L));
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                }
                ᛵᲀᛲᲀ.ᛶᛵ();
                return r7;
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
        return ((ᛳᛳᛵ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r13) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛲᛴᲁᛷ;
        Object obj3 = this.ᲁᛱᲇᛳ;
        Object obj4 = this.ᛶᛲᲁᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛳᛳᛵ((ᛳᛵᲁᲇ) obj4, this.ᲁᲈᛳᛸ, (File) obj3, (ᲈᛱᲇᛲ) obj2, r13, (byte) 0);
            default:
                return new ᛳᛳᛵ((Comment) obj4, this.ᲁᲈᛳᛸ, (Context) obj3, (Integer) obj2, r13, (byte) 1);
        }
    }
}
