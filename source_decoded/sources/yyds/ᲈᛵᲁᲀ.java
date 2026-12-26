package yyds;

import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲈᛵᲁᲀ implements DialogInterface.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᛵᲁᲀ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v14 java.lang.Object, still in use, count: 2, list:
          (r8v14 java.lang.Object) from 0x0036: PHI (r8 I:??) = (r8v7 java.lang.Object), (r8v14 java.lang.Object) binds: [B:10:0x0035, B:40:0x0036] A[DONT_GENERATE, DONT_INLINE]
          (r8v14 java.lang.Object) from 0x002c: CHECK_CAST (yyds.￡ﾛﾶ￡ﾲﾇ￡ﾲﾇ￡ﾲﾇ) (r8v14 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(android.content.DialogInterface r7, int r8) {
        /*
            r6 = this;
            byte r0 = r6.ᛴᛱᛲᛵ
            java.lang.Object r1 = r6.ᲁᲈᲁᛶ
            java.lang.Object r6 = r6.ᛲᛲᛸᲈ
            switch(r0) {
                case 0: goto L87;
                default: goto L9;
            }
        L9:
            yyds.ᛶᲇᲇᲇ r6 = (yyds.ᛶᲇᲇᲇ) r6
            yyds.ᲁᛳᲇ r1 = (yyds.ᲁᛳᲇ) r1
            yyds.ᛳᛷᛶᛱ r7 = yyds.ᛳᛷᛶᛱ.ᛶᛴᛵᲁ
            long r2 = r6.ᛶᛴᛵᲁ
            r7.getClass()
            java.util.List r6 = yyds.ᛳᛷᛶᛱ.ᲈᛵᲇᛶ()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r6)
            java.util.Iterator r6 = r7.iterator()
        L21:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L35
            java.lang.Object r8 = r6.next()
            r0 = r8
            yyds.ᛶᲇᲇᲇ r0 = (yyds.ᛶᲇᲇᲇ) r0
            long r4 = r0.ᛶᛴᛵᲁ
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L21
            goto L36
        L35:
            r8 = 0
        L36:
            yyds.ᛶᲇᲇᲇ r8 = (yyds.ᛶᲇᲇᲇ) r8
            if (r8 == 0) goto L7e
            r7.remove(r8)
            java.io.File r6 = new java.io.File     // Catch: java.lang.Exception -> L48
            java.lang.String r8 = r8.ᲇᛸᛵᛶ     // Catch: java.lang.Exception -> L48
            r6.<init>(r8)     // Catch: java.lang.Exception -> L48
            r6.delete()     // Catch: java.lang.Exception -> L48
            goto L7b
        L48:
            r6 = move-exception
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "删除历史音频文件失败: "
            r8.<init>(r0)
            java.lang.String r6 = r6.getMessage()
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            int r8 = r6.length()
            if (r8 == 0) goto L7b
            int r8 = r6.length()
            r0 = 0
        L66:
            if (r0 >= r8) goto L7b
            int r2 = r0 + 2000
            if (r2 <= r8) goto L6d
            r2 = r8
        L6d:
            java.lang.String r0 = r6.substring(r0, r2)
            yyds.ᛴᲁᲀᛱ r3 = yyds.ᛴᲁᲀᛱ.ᛶᛴᛵᲁ
            r3.getClass()
            yyds.ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(r0)
            r0 = r2
            goto L66
        L7b:
            yyds.ᛳᛷᛶᛱ.ᲇᛲᛲᛳ(r7)
        L7e:
            r1.ᛸᛲᛵᲁ()
            java.lang.String r6 = "已删除"
            yyds.ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(r6)
            return
        L87:
            yyds.ᛶᲀᛳᛲ r6 = (yyds.ᛶᲀᛳᛲ) r6
            yyds.ᲁᲀᛵᲇ r1 = (yyds.ᲁᲀᛵᲇ) r1
            if (r8 == 0) goto L96
            r0 = 1
            if (r8 == r0) goto L93
            yyds.ᲀᛴᛶᛴ r8 = yyds.ᲀᛴᛶᛴ.ᲁᲈᲁᛶ
            goto L98
        L93:
            yyds.ᲀᛴᛶᛴ r8 = yyds.ᲀᛴᛶᛴ.ᛲᛲᛸᲈ
            goto L98
        L96:
            yyds.ᲀᛴᛶᛴ r8 = yyds.ᲀᛴᛶᛴ.ᲁᲈᲁᛶ
        L98:
            r6.ᛴᛱᛲᛵ = r8
            android.widget.TextView r6 = r1.ᛶᛱᛳᛸ
            java.lang.String r8 = r8.ᛴᛱᛲᛵ
            r6.setText(r8)
            r7.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᲈᛵᲁᲀ.onClick(android.content.DialogInterface, int):void");
    }
}
