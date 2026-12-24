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
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲇᛱᲁ extends ᛵᛴᛸᛴ {
    public final /* synthetic */ WardDatabase_Impl ᛸᛲᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᲇᛱᲁ(WardDatabase_Impl wardDatabase_Impl) {
        super(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1337543555026944L), 4, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1337685288947712L));
        this.ᛸᛲᛵᲁ = wardDatabase_Impl;
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final void ᛵᲇᛴᲇ(ᛶᲇᛳᲈ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340416888147968L);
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
            if (!r1.hasNext()) {
                return;
            }
            String str = (String) r1.next();
            if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "room_fts_content_sync_", false)) {
                ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r4, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final void ᛶᛴᛵᲁ(ᛶᲇᛳᲈ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1337827022868480L);
        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1337874267508736L));
        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1339287311749120L));
        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1339669563838464L));
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final void ᛸᛳᛶᲁ() {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340322398867456L);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x03f3  */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x03c8, please report this as an issue */
    @Override // yyds.ᛵᛴᛸᛴ
    public final ᛷᛲᲈᛲ ᛸᛴᲈᛳ(ᛶᲇᛳᲈ r30) {
        long j;
        Map map;
        ᲁᛷᛱᛷ r7;
        ᲁᛴᛶᛵ r0;
        int i;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340511377428480L);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340558622068736L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340571506970624L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340584391872512L), true, 1, null, 1));
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340605866708992L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340644521414656L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340683176120320L), true, 0, null, 1));
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340704650956800L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340734715727872L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340764780498944L), true, 0, null, 1));
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340786255335424L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340820615073792L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340854974812160L), true, 0, null, 1));
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340876449648640L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340893629517824L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340910809387008L), true, 0, null, 1));
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340932284223488L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340953759059968L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340975233896448L), true, 0, null, 1));
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340996708732928L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341043953373184L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341091198013440L), true, 0, null, 1));
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341125557751808L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341164212457472L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341202867163136L), true, 0, null, 1));
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341237226901504L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341284471541760L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341331716182016L), false, 0, null, 1));
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341353191018496L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341409025593344L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341464860168192L), false, 0, null, 1));
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341486335004672L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341529284677632L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341572234350592L), false, 0, null, 1));
        linkedHashMap.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341593709187072L), new ᛸᲁᛸᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341615184023552L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341636658860032L), false, 0, null, 1));
        ᲁᛴᛶᛵ r4 = new ᲁᛴᛶᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341658133696512L), linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341705378336768L);
        ᛷᛱᲁᛵ r2 = r30.ᲈᛵᲇᛶ("PRAGMA table_info(`" + str + "`)");
        try {
            String str2 = "name";
            if (r2.ᛴᛱᛲᛵ()) {
                int i2 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r2, "name");
                int i3 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r2, "type");
                int i4 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r2, "notnull");
                int i5 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r2, "pk");
                int i6 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r2, "dflt_value");
                j = 0;
                ᛴᲈᛱᛷ r8 = new ᛴᲈᛱᛷ();
                do {
                    String str3 = r2.ᛸᛲᛵᲁ(i2);
                    r8.put(str3, new ᛸᲁᛸᛴ(str3, r2.ᛸᛲᛵᲁ(i3), r2.getLong(i4) != 0, (int) r2.getLong(i5), r2.isNull(i6) ? null : r2.ᛸᛲᛵᲁ(i6), 2));
                } while (r2.ᛴᛱᛲᛵ());
                map = r8.ᲈᛵᲇᛶ();
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r2, null);
            } else {
                map = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r2, null);
                j = 0;
            }
            ᛷᛱᲁᛵ r3 = r30.ᲈᛵᲇᛶ("PRAGMA foreign_key_list(`" + str + "`)");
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
                        String str4 = str2;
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
                        str2 = str4;
                        i7 = i13;
                        i8 = i;
                        list = list3;
                    }
                }
                String str5 = str2;
                ᲁᛷᛱᛷ r6 = ᛷᛵᛷᛳ.ᛴᛱᛲᛵ(r15);
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r3, null);
                ᛷᛱᲁᛵ r5 = r30.ᲈᛵᲇᛶ("PRAGMA index_list(`" + str + "`)");
                try {
                    int i14 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r5, str5);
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
                        r0 = new ᲁᛴᛶᛵ(str, map, r6, r7);
                        if (!r4.equals(r0)) {
                            return new ᛷᛲᲈᛲ((String) null, true);
                        }
                        return new ᛷᛲᲈᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341752622977024L) + r4 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1342010321014784L) + r0, false);
                    }
                    ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r5, null);
                    r7 = null;
                    r0 = new ᲁᛴᛶᛵ(str, map, r6, r7);
                    if (!r4.equals(r0)) {
                        return new ᛷᛲᲈᛲ((String) null, true);
                    }
                    return new ᛷᛲᲈᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1341752622977024L) + r4 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1342010321014784L) + r0, false);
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
    public final void ᲁᛵᲀᛵ(ᛶᲇᛳᲈ r5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340369643507712L);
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
    public final void ᲇᛲᛲᛳ(ᛶᲇᛳᲈ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340129125339136L);
        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340176369979392L));
    }

    @Override // yyds.ᛵᛴᛸᛴ
    public final void ᲈᛶᛱᛳ() {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1340464132788224L);
    }
}
