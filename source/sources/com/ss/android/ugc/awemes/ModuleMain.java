package com.ss.android.ugc.awemes;

import android.content.pm.ApplicationInfo;
import android.os.Process;
import com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper;
import yyds.ᛱᛲᲈᛵ;
import yyds.ᛳᛳᲁᛲ;
import yyds.ᛴᲁᲀᛱ;
import yyds.ᛶᛵᲇᛳ;
import yyds.ᲁᛱᛶᛷ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ModuleMain extends ModuleMainWrapper {
    @Override // com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper
    public native byte[] e(byte[] bArr);

    @Override // com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper
    public final void ᛶᛴᛵᲁ(ᛶᛵᲇᛳ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332638702374912L);
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881525402374144L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881555467145216L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880730833424384L);
        ᛴᲁᲀᛱ.ᲈᛵᲇᛶ = this;
        ApplicationInfo moduleApplicationInfo = getModuleApplicationInfo();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881632776556544L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880859682443264L);
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ = moduleApplicationInfo;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881091610677248L);
        ᛴᲁᲀᛱ.ᲇᛸᛵᛶ = r3;
        System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper
    public final void ᲈᛵᲇᛶ(ᛳᛳᲁᛲ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332664472178688L);
        if (r4.getPackageName().equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332690241982464L)) || !r4.ᛶᛴᛵᲁ.isFirstPackage() || Process.isIsolated()) {
            return;
        }
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛶᛵᲇᛳ r0 = ᛴᲁᲀᛱ.ᲇᛸᛵᛶ;
        if (r0 == null) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881014301265920L);
            r0 = null;
        }
        String processName = r0.getProcessName();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881491042635776L);
        ᛴᲁᲀᛱ.ᛸᛳᛱᛷ = processName;
        String frameworkName = getFrameworkName();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332793321197568L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881302064074752L);
        ᛴᲁᲀᛱ.ᛲᛲᛸᲈ = frameworkName;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881207574794240L);
        ᛴᲁᲀᛱ.ᛴᛱᛲᛵ = r4;
        ApplicationInfo applicationInfo = r4.getApplicationInfo();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880979941527552L);
        ᛴᲁᲀᛱ.ᛸᛲᛵᲁ = applicationInfo;
        ClassLoader defaultClassLoader = r4.getDefaultClassLoader();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881405143289856L);
        ᛴᲁᲀᛱ.ᲁᲈᲁᛶ = defaultClassLoader;
        ᛱᛲᲈᛵ.ᛲᛲᛸᲈ.ᲇᛵᲀᛷ();
    }
}
