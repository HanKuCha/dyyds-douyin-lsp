package yyds;

import com.ss.android.ugc.awemes.WardDatabase_Impl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲇᛱᲁ extends ᛵᛴᛸᛴ {
    public final /* synthetic */ WardDatabase_Impl ᛸᛲᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᲇᛱᲁ(WardDatabase_Impl wardDatabase_Impl) {
        super("dd0fad977bea8ac50da139c829fa32d8", 4, "fe271e8733a42dea8f986eb5988fecd4");
        this.ᛸᛲᛵᲁ = wardDatabase_Impl;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x02d3  */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x02b6, please report this as an issue */
    @Override // yyds.ᛵᛴᛸᛴ
    public final ᛷᛲᲈᛲ ᛸᛴᲈᛳ(ᛶᲇᛳᲈ r30) {
        long j;
        Map map;
        ᲁᛷᛱᛷ r7;
        ᲁᛴᛶᛵ r0;
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Name.MARK, new ᛸᲁᛸᛴ(Name.MARK, "TEXT", true, 1, null, 1));
        linkedHashMap.put("category", new ᛸᲁᛸᛴ("category", "TEXT", true, 0, null, 1));
        linkedHashMap.put("remark", new ᛸᲁᛸᛴ("remark", "TEXT", true, 0, null, 1));
        linkedHashMap.put("awemeId", new ᛸᲁᛸᛴ("awemeId", "TEXT", true, 0, null, 1));
        linkedHashMap.put("cid", new ᛸᲁᛸᛴ("cid", "TEXT", true, 0, null, 1));
        linkedHashMap.put("text", new ᛸᲁᛸᛴ("text", "TEXT", true, 0, null, 1));
        linkedHashMap.put("createTime", new ᛸᲁᛸᛴ("createTime", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("saveTime", new ᛸᲁᛸᛴ("saveTime", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("authorName", new ᛸᲁᛸᛴ("authorName", "TEXT", false, 0, null, 1));
        linkedHashMap.put("authorAvatar", new ᛸᲁᛸᛴ("authorAvatar", "TEXT", false, 0, null, 1));
        linkedHashMap.put("authorUid", new ᛸᲁᛸᛴ("authorUid", "TEXT", false, 0, null, 1));
        linkedHashMap.put("type", new ᛸᲁᛸᛴ("type", "TEXT", false, 0, null, 1));
        ᲁᛴᛶᛵ r4 = new ᲁᛴᛶᛵ("ward_items", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        ᛷᛱᲁᛵ r2 = r30.ᲈᛵᲇᛶ("PRAGMA table_info(`ward_items`)");
        try {
            String str = "name";
            if (r2.ᛴᛱᛲᛵ()) {
                int i2 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r2, "name");
                int i3 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r2, "type");
                int i4 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r2, "notnull");
                int i5 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r2, "pk");
                int i6 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r2, "dflt_value");
                j = 0;
                ᛴᲈᛱᛷ r8 = new ᛴᲈᛱᛷ();
                do {
                    String str2 = r2.ᛸᛲᛵᲁ(i2);
                    r8.put(str2, new ᛸᲁᛸᛴ(str2, r2.ᛸᛲᛵᲁ(i3), r2.getLong(i4) != 0, (int) r2.getLong(i5), r2.isNull(i6) ? null : r2.ᛸᛲᛵᲁ(i6), 2));
                } while (r2.ᛴᛱᛲᛵ());
                map = r8.ᲈᛵᲇᛶ();
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r2, null);
            } else {
                map = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r2, null);
                j = 0;
            }
            ᛷᛱᲁᛵ r3 = r30.ᲈᛵᲇᛶ("PRAGMA foreign_key_list(`ward_items`)");
            try {
                int i7 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r3, Name.MARK);
                int i8 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r3, "seq");
                int i9 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r3, "table");
                int i10 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r3, "on_delete");
                int i11 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r3, "on_update");
                List list = ᛸᛴᛷᛷ.ᲈᛶᛱᛳ(r3);
                r3.ᲇᛸᛵᛶ();
                ᲁᛷᛱᛷ r15 = new ᲁᛷᛱᛷ();
                while (r3.ᛴᛱᛲᛵ()) {
                    if (r3.getLong(i8) == j) {
                        String str3 = str;
                        int i12 = (int) r3.getLong(i7);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i13 = i7;
                        ArrayList<ᲀᛳᛶᛲ> arrayList3 = new ArrayList();
                        Iterator it = list.iterator();
                        while (true) {
                            i = i8;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            List list2 = list;
                            if (((ᲀᛳᛶᛲ) next).ᛴᛱᛲᛵ == i12) {
                                arrayList3.add(next);
                            }
                            i8 = i;
                            list = list2;
                        }
                        List list3 = list;
                        for (ᲀᛳᛶᛲ r9 : arrayList3) {
                            arrayList.add(r9.ᲁᲈᲁᛶ);
                            arrayList2.add(r9.ᛸᛳᛱᛷ);
                        }
                        r15.add(new ᛱᛲᛶᲈ(r3.ᛸᛲᛵᲁ(i9), r3.ᛸᛲᛵᲁ(i10), r3.ᛸᛲᛵᲁ(i11), arrayList, arrayList2));
                        str = str3;
                        i7 = i13;
                        i8 = i;
                        list = list3;
                    }
                }
                String str4 = str;
                ᲁᛷᛱᛷ r6 = ᛷᛵᛷᛳ.ᛴᛱᛲᛵ(r15);
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r3, null);
                ᛷᛱᲁᛵ r5 = r30.ᲈᛵᲇᛶ("PRAGMA index_list(`ward_items`)");
                try {
                    int i14 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r5, str4);
                    int i15 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r5, "origin");
                    int i16 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r5, "unique");
                    if (i14 != -1 && i15 != -1 && i16 != -1) {
                        ᲁᛷᛱᛷ r10 = new ᲁᛷᛱᛷ();
                        while (true) {
                            if (!r5.ᛴᛱᛲᛵ()) {
                                ᲁᛷᛱᛷ r1 = ᛷᛵᛷᛳ.ᛴᛱᛲᛵ(r10);
                                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r5, null);
                                r7 = r1;
                                break;
                            }
                            if ("c".equals(r5.ᛸᛲᛵᲁ(i15))) {
                                ᛸᲈᛲᲁ r11 = ᛸᛴᛷᛷ.ᛵᲇᛴᲇ(r30, r5.ᛸᛲᛵᲁ(i14), r5.getLong(i16) == 1);
                                if (r11 == null) {
                                    ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r5, null);
                                } else {
                                    r10.add(r11);
                                }
                            }
                        }
                        r0 = new ᲁᛴᛶᛵ("ward_items", map, r6, r7);
                        if (!r4.equals(r0)) {
                            return new ᛷᛲᲈᛲ((String) null, true);
                        }
                        return new ᛷᛲᲈᛲ("ward_items(com.ss.android.ugc.awemes.WardItem).\n Expected:\n" + r4 + "\n Found:\n" + r0, false);
                    }
                    ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r5, null);
                    r7 = null;
                    r0 = new ᲁᛴᛶᛵ("ward_items", map, r6, r7);
                    if (!r4.equals(r0)) {
                        return new ᛷᛲᲈᛲ((String) null, true);
                    }
                    return new ᛷᛲᲈᛲ("ward_items(com.ss.android.ugc.awemes.WardItem).\n Expected:\n" + r4 + "\n Found:\n" + r0, false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r5, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r3, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r2, th5);
                throw th6;
            }
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final void ᛵᲇᛴᲇ(ᛶᲇᛳᲈ r4) {
        ᛸᛴᛵᲈ r3 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
        ᛷᛱᲁᛵ r0 = r4.ᲈᛵᲇᛶ("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (r0.ᛴᛱᛲᛵ()) {
            try {
                r3.add(r0.ᛸᛲᛵᲁ(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r0, th);
                    throw th2;
                }
            }
        }
        ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r0, null);
        ListIterator listIterator = ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r3).listIterator(0);
        while (true) {
            ᲇᛵᲈᛸ r1 = (ᲇᛵᲈᛸ) listIterator;
            if (r1.hasNext()) {
                String str = (String) r1.next();
                if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "room_fts_content_sync_", false)) {
                    ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r4, "DROP TRIGGER IF EXISTS ".concat(str));
                }
            } else {
                return;
            }
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final void ᛸᛳᛶᲁ() {
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final void ᲁᛵᲀᛵ(ᛶᲇᛳᲈ r5) {
        WardDatabase_Impl wardDatabase_Impl = this.ᛸᛲᛵᲁ;
        int i = WardDatabase_Impl.ᛵᛷᛶ;
        ᛷᛲᛲᛵ r4 = wardDatabase_Impl.ᛴᛱᛲᛵ;
        if (r4 == null) {
            r4 = null;
        }
        ᛸᲀᲁᛳ r1 = r4.ᲈᛵᲇᛶ;
        r1.getClass();
        ᛷᛱᲁᛵ r2 = r5.ᲈᛵᲇᛶ("PRAGMA query_only");
        try {
            r2.ᛴᛱᛲᛵ();
            boolean z = r2.ᲇᛲᛲᛳ();
            ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r2, null);
            if (!z) {
                ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r5, "PRAGMA temp_store = MEMORY");
                ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r5, "PRAGMA recursive_triggers = 1");
                ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r5, "DROP TABLE IF EXISTS room_table_modification_log");
                if (r1.ᛶᛴᛵᲁ) {
                    ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r5, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r5, ᲇᛱᛴᛱ.ᛶᛲᲈᲈ("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                }
                ᛲᛳᲁᲈ r6 = (ᛲᛳᲁᲈ) r1.ᛲᛲᛸᲈ;
                ReentrantLock reentrantLock = r6.ᛶᛴᛵᲁ;
                reentrantLock.lock();
                try {
                    r6.ᛸᛲᛵᲁ = true;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            synchronized (r4.ᛲᛲᛸᲈ) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r2, th2);
                throw th3;
            }
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final void ᲈᛶᛱᛳ() {
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final void ᛶᛴᛵᲁ(ᛶᲇᛳᲈ r3) {
        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r3, "CREATE TABLE IF NOT EXISTS `ward_items` (`id` TEXT NOT NULL, `category` TEXT NOT NULL, `remark` TEXT NOT NULL, `awemeId` TEXT NOT NULL, `cid` TEXT NOT NULL, `text` TEXT NOT NULL, `createTime` INTEGER NOT NULL, `saveTime` INTEGER NOT NULL, `authorName` TEXT, `authorAvatar` TEXT, `authorUid` TEXT, `type` TEXT, PRIMARY KEY(`id`))");
        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r3, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r3, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'dd0fad977bea8ac50da139c829fa32d8')");
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final void ᲇᛲᛲᛳ(ᛶᲇᛳᲈ r3) {
        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r3, "DROP TABLE IF EXISTS `ward_items`");
    }
}
