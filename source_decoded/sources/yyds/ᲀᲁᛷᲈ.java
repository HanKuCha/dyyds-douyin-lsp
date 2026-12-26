package yyds;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲁᛷᲈ {
    public static final /* synthetic */ AtomicIntegerFieldUpdater ᲈᛵᲇᛶ = AtomicIntegerFieldUpdater.newUpdater(ᲀᲁᛷᲈ.class, "notCompletedCount$volatile");
    private volatile /* synthetic */ int notCompletedCount$volatile;
    public final ᛵᛶᛱᲀ[] ᛶᛴᛵᲁ;

    public ᲀᲁᛷᲈ(ᛵᛶᛱᲀ[] r1) {
        this.ᛶᛴᛵᲁ = r1;
        this.notCompletedCount$volatile = r1.length;
    }
}
