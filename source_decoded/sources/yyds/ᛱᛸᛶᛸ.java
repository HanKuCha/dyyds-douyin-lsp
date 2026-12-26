package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᛶᛸ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ String ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ String ᲁᛱᲇᛳ;
    public final /* synthetic */ String ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛱᛸᛶᛸ(String str, String str2, String str3, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = str;
        this.ᛶᛲᲁᲀ = str2;
        this.ᲁᛱᲇᛳ = str3;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Object obj2;
        Object obj3;
        String string;
        byte b = this.ᲀᛵᛵᲁ;
        String str = this.ᲁᛱᲇᛳ;
        String str2 = this.ᛶᛲᲁᲀ;
        String str3 = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r5 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                if (!z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛵᲀᛲᲀ.ᲀᛱᛶ("测试连接中...");
                    ᲈᛴ r12 = ᲈᛴ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = true;
                    obj2 = r12.ᛵᛷᛶ(str3, str2, str, this);
                    if (obj2 == r5) {
                        return r5;
                    }
                } else {
                    if (!z) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj2 = ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
                }
                ᛵᲀᛲᲀ.ᛶᛵ();
                if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ((String) obj2);
                }
                Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th != null) {
                    String message = th.getMessage();
                    if (message == null) {
                        message = "连接失败";
                    }
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(message);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                boolean z2 = this.ᛷᲈᛸᲀ;
                try {
                    if (!z2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        ᲇᛱᛳᛶ r13 = new ᲇᛱᛳᛶ(str3, str2, str);
                        this.ᛷᲈᛸᲀ = true;
                        obj = r13.ᛶᲈᛸ(this);
                        if (obj == r5) {
                            return r5;
                        }
                    } else {
                        if (!z2) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    obj3 = "验证成功，目录可访问（" + ((List) obj).size() + " 项）";
                    break;
                } catch (ᛵᛷᛳᲇ e) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("WebDav连接测试失败", e);
                    int i = e.ᛴᛱᛲᛵ;
                    if (i == 401 || i == 403) {
                        string = "账号或密码错误，或当前账号无权访问该目录";
                    } else if (i != 404) {
                        StringBuilder sb = new StringBuilder("连接失败: HTTP ");
                        sb.append(i);
                        sb.append(' ');
                        String str4 = e.ᛲᛲᛸᲈ;
                        if (str4 == null) {
                            str4 = "";
                        }
                        sb.append(str4);
                        string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(sb.toString()).toString();
                    } else {
                        string = "服务器地址不存在，请确认 WebDAV 目录地址";
                    }
                    obj3 = new ᛴᲇᛴᛶ(new Exception(string));
                } catch (Exception e2) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("WebDav连接测试失败", e2);
                    obj3 = new ᛴᲇᛴᛶ(new Exception("连接失败: " + e2.getMessage()));
                }
                return new ᲈᲈᲇᛲ(obj3);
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
        return ((ᛱᛸᛶᛸ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r9) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛱᛸᛶᛸ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r9, (byte) 0);
            default:
                return new ᛱᛸᛶᛸ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r9, (byte) 1);
        }
    }
}
