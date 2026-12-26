package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᲀᛸ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ String ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ String ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛸᛴᲇ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛸᛴᲀᛸ(ᛸᛴᲇ r1, String str, String str2, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r1;
        this.ᛶᛲᲁᲀ = str;
        this.ᲁᛱᲇᛳ = str2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        String str = this.ᲁᛱᲇᛳ;
        String str2 = this.ᛶᛲᲁᲀ;
        ᛸᛴᲇ r7 = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        byte b2 = 0;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                try {
                    if (!z) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        ᲈᲀᲇᛳ r15 = (ᲈᲀᲇᛳ) r7.ᛲᛲᛸᲈ;
                        this.ᛷᲈᛸᲀ = true;
                        r15.getClass();
                        obj = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r15.ᛶᛴᛵᲁ, this, new ᛷᛸᛵᲈ("\n        SELECT * FROM ward_items\n        WHERE authorUid = ?\n          AND awemeId != ?\n          AND (\n              type = 'video'\n              OR ((type IS NULL OR type = '') AND cid = '-1' AND awemeId != '-1')\n          )\n        ORDER BY saveTime DESC, createTime DESC\n        LIMIT 1\n        ", str2, str, b2), true, false);
                        if (obj == r8) {
                            return r8;
                        }
                    } else {
                        if (!z) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    return (ᛲᲁᛶᛱ) obj;
                } catch (Exception e) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("获取作者最近视频插眼失败", e);
                }
                break;
            default:
                boolean z2 = this.ᛷᲈᛸᲀ;
                try {
                    if (!z2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        ᲈᲀᲇᛳ r16 = (ᲈᲀᲇᛳ) r7.ᛲᛲᛸᲈ;
                        this.ᛷᲈᛸᲀ = true;
                        r16.getClass();
                        obj = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r16.ᛶᛴᛵᲁ, this, new ᛷᛸᛵᲈ("SELECT * FROM ward_items WHERE awemeId = ? AND cid = ? LIMIT 1", str2, str, (byte) 3), true, false);
                        if (obj == r8) {
                            return r8;
                        }
                    } else {
                        if (!z2) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    return (ᛲᲁᛶᛱ) obj;
                } catch (Exception e2) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("执行失败", e2);
                }
                break;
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
        return ((ᛸᛴᲀᛸ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r9) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛸᛴᲀᛸ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r9, (byte) 0);
            default:
                return new ᛸᛴᲀᛸ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r9, (byte) 1);
        }
    }
}
