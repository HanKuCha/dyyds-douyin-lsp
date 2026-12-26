package yyds;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲈᲁᛴ implements ᲇᛸᲀᛸ {
    public final Object ᛲᛲᛸᲈ;
    public volatile Object ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᲈᲁᛴ(Object obj) {
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // yyds.ᲇᛸᲀᛸ
    public final Object get() {
        if (this.ᛴᛱᛲᛵ == null) {
            synchronized (this) {
                if (this.ᛴᛱᛲᛵ == null) {
                    Object obj = ((ᲇᛸᲀᛸ) this.ᛲᛲᛸᲈ).get();
                    ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(obj, "Argument must not be null");
                    this.ᛴᛱᛲᛵ = obj;
                }
            }
        }
        return this.ᛴᛱᛲᛵ;
    }

    public final ᲈᛵᛶᲈ ᛶᛴᛵᲁ() {
        if (((ᲈᛵᛶᲈ) this.ᛴᛱᛲᛵ) == null) {
            synchronized (this) {
                if (((ᲈᛵᛶᲈ) this.ᛴᛱᛲᛵ) == null) {
                    File cacheDir = ((ᛳᛷᛵᛶ) ((ᛷᛲᛴᛵ) this.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ).ᛲᛲᛸᲈ.getCacheDir();
                    ᛶᛴᛲᲀ r2 = null;
                    File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                    if (file != null && (file.isDirectory() || file.mkdirs())) {
                        r2 = new ᛶᛴᛲᲀ(file);
                    }
                    this.ᛴᛱᛲᛵ = r2;
                }
                if (((ᲈᛵᛶᲈ) this.ᛴᛱᛲᛵ) == null) {
                    this.ᛴᛱᛲᛵ = new ᛶᲀᲇᛶ((byte) 26);
                }
            }
        }
        return (ᲈᛵᛶᲈ) this.ᛴᛱᛲᛵ;
    }
}
