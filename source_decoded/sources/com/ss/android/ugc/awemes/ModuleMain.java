package com.ss.android.ugc.awemes;

import android.os.Process;
import com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper;
import yyds.ᛱᛲᲈᛵ;
import yyds.ᛳᛳᲁᛲ;
import yyds.ᛴᲁᲀᛱ;
import yyds.ᛶᛵᲇᛳ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ModuleMain extends ModuleMainWrapper {
    @Override // com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper
    public native byte[] e(byte[] bArr);

    @Override // com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper
    public final void ᛶᛴᛵᲁ(ᛶᛵᲇᛳ r3) {
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᲈᛵᲇᛶ = this;
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ = getModuleApplicationInfo();
        ᛴᲁᲀᛱ.ᲇᛸᛵᛶ = r3;
        System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper
    public final void ᲈᛵᲇᛶ(ᛳᛳᲁᛲ r4) {
        if (r4.getPackageName().equals("com.miui.contentcatcher") || !r4.ᛶᛴᛵᲁ.isFirstPackage() || Process.isIsolated()) {
            return;
        }
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛶᛵᲇᛳ r0 = ᛴᲁᲀᛱ.ᲇᛸᛵᛶ;
        if (r0 == null) {
            r0 = null;
        }
        ᛴᲁᲀᛱ.ᛸᛳᛱᛷ = r0.getProcessName();
        ᛴᲁᲀᛱ.ᛲᛲᛸᲈ = getFrameworkName();
        ᛴᲁᲀᛱ.ᛴᛱᛲᛵ = r4;
        ᛴᲁᲀᛱ.ᛸᛲᛵᲁ = r4.getApplicationInfo();
        ᛴᲁᲀᛱ.ᲁᲈᲁᛶ = r4.getDefaultClassLoader();
        ᛱᛲᲈᛵ.ᛲᛲᛸᲈ.ᲇᛵᲀᛷ();
    }
}
