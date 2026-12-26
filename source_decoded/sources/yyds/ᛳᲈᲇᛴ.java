package yyds;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲈᲇᛴ extends SQLiteOpenHelper {
    public static final /* synthetic */ int ᲁᲈᛳᛸ = 0;
    public final ᛷᛲᛴᛵ ᛲᛲᛸᲈ;
    public final Context ᛴᛱᛲᛵ;
    public boolean ᛷᲈᛸᲀ;
    public boolean ᛸᛳᛱᛷ;
    public final ᛷᛵᛲᲀ ᲀᛵᛵᲁ;
    public final ᛳᲇᲈᛲ ᲁᲈᲁᛶ;

    public ᛳᲈᲇᛴ(Context context, String str, final ᛷᛲᛴᛵ r9, final ᛳᲇᲈᛲ r10) {
        super(context, str, null, r10.ᲈᛵᲇᛶ, new DatabaseErrorHandler(r10, r9) { // from class: yyds.ᛲᛸᛶᛸ
            public final /* synthetic */ ᛷᛲᛴᛵ ᛶᛴᛵᲁ;

            {
                this.ᛶᛴᛵᲁ = r9;
            }

            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = ᛳᲈᲇᛴ.ᲁᲈᛳᛸ;
                ᛷᛲᛴᛵ r2 = this.ᛶᛴᛵᲁ;
                ᛶᲁᲁᲁ r0 = (ᛶᲁᲁᲁ) r2.ᛲᛲᛸᲈ;
                if (r0 == null || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0.ᛴᛱᛲᛵ, sQLiteDatabase)) {
                    r0 = new ᛶᲁᲁᲁ(sQLiteDatabase);
                    r2.ᛲᛲᛸᲈ = r0;
                }
                SQLiteDatabase sQLiteDatabase2 = r0.ᛴᛱᛲᛵ;
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + r0 + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        ᛳᲇᲈᛲ.ᛴᛱᛲᛵ(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } catch (SQLiteException unused) {
                    }
                    try {
                        r0.close();
                    } catch (IOException unused2) {
                    }
                    if (attachedDbs != null) {
                        return;
                    }
                } finally {
                    if (attachedDbs != null) {
                        Iterator<T> it = attachedDbs.iterator();
                        while (it.hasNext()) {
                            ᛳᲇᲈᛲ.ᛴᛱᛲᛵ((String) ((Pair) it.next()).second);
                        }
                    } else {
                        String path2 = sQLiteDatabase2.getPath();
                        if (path2 != null) {
                            ᛳᲇᲈᛲ.ᛴᛱᛲᛵ(path2);
                        }
                    }
                }
            }
        });
        this.ᛴᛱᛲᛵ = context;
        this.ᛲᛲᛸᲈ = r9;
        this.ᲁᲈᲁᛶ = r10;
        this.ᲀᛵᛵᲁ = new ᛷᛵᛲᲀ(str == null ? UUID.randomUUID().toString() : str, context.getCacheDir(), false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        ᛷᛵᛲᲀ r0 = this.ᲀᛵᛵᲁ;
        try {
            r0.ᛶᛴᛵᲁ(r0.ᛶᛴᛵᲁ);
            super.close();
            this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ = null;
            this.ᛷᲈᛸᲀ = false;
        } finally {
            r0.ᲈᛵᲇᛶ();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        boolean z = this.ᛸᛳᛱᛷ;
        ᛳᲇᲈᛲ r2 = this.ᲁᲈᲁᛶ;
        if (!z && r2.ᲈᛵᲇᛶ != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            ᲇᛲᛲᛳ(sQLiteDatabase);
            r2.getClass();
        } catch (Throwable th) {
            throw new ᛱᛷᲀᲁ(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ(ᲇᛲᛲᛳ(sQLiteDatabase));
        } catch (Throwable th) {
            throw new ᛱᛷᲀᲁ(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.ᛸᛳᛱᛷ = true;
        try {
            this.ᲁᲈᲁᛶ.ᲀᛵᛵᲁ(ᲇᛲᛲᛳ(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new ᛱᛷᲀᲁ(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (!this.ᛸᛳᛱᛷ) {
            try {
                this.ᲁᲈᲁᛶ.ᛸᛳᛱᛷ(ᲇᛲᛲᛳ(sQLiteDatabase));
            } catch (Throwable th) {
                throw new ᛱᛷᲀᲁ(5, th);
            }
        }
        this.ᛷᲈᛸᲀ = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.ᛸᛳᛱᛷ = true;
        try {
            this.ᲁᲈᲁᛶ.ᲀᛵᛵᲁ(ᲇᛲᛲᛳ(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new ᛱᛷᲀᲁ(3, th);
        }
    }

    public final SQLiteDatabase ᛸᛲᛵᲁ(boolean z) throws Throwable {
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.ᛷᲈᛸᲀ;
        if (databaseName != null && !z2 && (parentFile = this.ᛴᛱᛲᛵ.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            return z ? getWritableDatabase() : getReadableDatabase();
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return z ? getWritableDatabase() : getReadableDatabase();
            } catch (Throwable th) {
                th = th;
                if (th instanceof ᛱᛷᲀᲁ) {
                    ᛱᛷᲀᲁ r3 = (ᛱᛷᲀᲁ) th;
                    int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r3.ᛴᛱᛲᛵ);
                    th = r3.ᛲᛲᛸᲈ;
                    if (i == 0 || i == 1 || i == 2 || i == 3) {
                        throw th;
                    }
                    if (i != 4) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return null;
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                throw th;
            }
        }
    }

    public final ᛶᲁᲁᲁ ᲇᛲᛲᛳ(SQLiteDatabase sQLiteDatabase) {
        ᛷᛲᛴᛵ r2 = this.ᛲᛲᛸᲈ;
        ᛶᲁᲁᲁ r0 = (ᛶᲁᲁᲁ) r2.ᛲᛲᛸᲈ;
        if (r0 != null && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0.ᛴᛱᛲᛵ, sQLiteDatabase)) {
            return r0;
        }
        ᛶᲁᲁᲁ r1 = new ᛶᲁᲁᲁ(sQLiteDatabase);
        r2.ᛲᛲᛸᲈ = r1;
        return r1;
    }

    public final ᛶᲁᲁᲁ ᲈᛵᲇᛶ(boolean z) {
        ᛶᲁᲁᲁ r3;
        ᛷᛵᛲᲀ r0 = this.ᲀᛵᛵᲁ;
        try {
            r0.ᛶᛴᛵᲁ((this.ᛷᲈᛸᲀ || getDatabaseName() == null) ? false : true);
            this.ᛸᛳᛱᛷ = false;
            SQLiteDatabase sQLiteDatabase = ᛸᛲᛵᲁ(z);
            if (this.ᛸᛳᛱᛷ) {
                close();
                r3 = ᲈᛵᲇᛶ(z);
            } else {
                r3 = ᲇᛲᛲᛳ(sQLiteDatabase);
            }
            return r3;
        } finally {
            r0.ᲈᛵᲇᛶ();
        }
    }
}
