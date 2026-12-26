package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛶᛲᲇ extends ᛳᛲᛴᲀ {
    public static final ᲈᛶᛲᲇ ᛲᛲᛸᲈ = new ᲈᛶᛲᲇ();

    @Override // yyds.ᛳᛲᛴᲀ
    public final void ᛴᛱᛲᛵ() {
        try {
            Class cls = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ("com.bytedance.retrofit2.CallServerInterceptor", null, 3);
            if (cls == null) {
                ᛳᛲᛴᲀ.ᲇᲀᛴᛸ("class not found: ".concat("com.bytedance.retrofit2.CallServerInterceptor"));
                ᛸᛳᛱ r1 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ("请求日志")) {
                    ᛸᛳᛱ.ᲈᛵᲇᛶ.add(new ᲇᲀᛶᛲ("请求日志", "请求日志"));
                    return;
                }
                return;
            }
            int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r2 = ᛱᛵᲀᛸ.ᲇᲀᛴᛸ(cls);
            ((ᛷᛵᲁᛶ) r2.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᲈᛶᛲᲇ r3 = ᛲᛲᛸᲈ;
            ᛱᛱᛷᛲ r4 = r2.ᛳᲈᲁᛲ();
            r4.ᛲᛲᛸᲈ(ᲀᛴᛷᛲ.ᛲᛲᛸᲈ);
            r4.ᲈᛵᲇᛶ = "intercept";
            r4.ᲁᲈᲁᛶ("com.bytedance.retrofit2.intercept.Interceptor$Chain");
            r4.ᲇᲀᛴᛸ = "com.bytedance.retrofit2.SsResponse";
            r3.ᲁᲈᛳᛸ((ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r4.ᛶᛴᛵᲁ()), new ᛳᛴᲁ((byte) 14));
            ᛸᛳᛱ r5 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        } catch (Exception e) {
            String str = ᲁᛴᛸᛱ.ᲇᲈᛱᛵ(new StringBuilder("resolve "), "com.bytedance.retrofit2.CallServerInterceptor", -1020892796162048L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
            ᲁᛸᛵᛴ.ᛵᛷᛶ("com.bytedance.retrofit2.CallServerInterceptor", "请求日志", ᛸᛳᛱ.ᲈᛵᲇᛶ);
        }
    }
}
