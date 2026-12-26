package yyds;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛷᛵᲀ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Context ᛶᛲᲁᲀ;
    public ᲇᛱᛳᛶ ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public byte ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲁᛷᛵᲀ(Context context, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᛶᛲᲁᲀ = context;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d4 A[Catch: Exception -> 0x0102, TryCatch #3 {Exception -> 0x0102, blocks: (B:8:0x0023, B:25:0x009b, B:30:0x00d4, B:33:0x00ed, B:12:0x0034, B:20:0x0069, B:22:0x0071, B:23:0x0084, B:15:0x003d, B:17:0x0048, B:18:0x005b), top: B:137:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ba A[Catch: Exception -> 0x01fa, TryCatch #1 {Exception -> 0x01fa, blocks: (B:43:0x013d, B:62:0x01b6, B:64:0x01ba, B:47:0x014e, B:57:0x0186, B:59:0x018e, B:60:0x0197, B:51:0x0158, B:53:0x0163, B:54:0x0176), top: B:135:0x0137 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x02b2 A[Catch: Exception -> 0x02f2, TryCatch #2 {Exception -> 0x02f2, blocks: (B:75:0x0235, B:94:0x02ae, B:96:0x02b2, B:79:0x0246, B:89:0x027e, B:91:0x0286, B:92:0x028f, B:83:0x0250, B:85:0x025b, B:86:0x026e), top: B:136:0x022f }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02ef  */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x01ba, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x02b2, please report this as an issue */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Object obj2;
        ᲇᛱᛳᛶ r0;
        Object obj3;
        ᲇᛱᛳᛶ r1;
        Object obj4;
        Object obj5;
        ᛵᛸᲀᲀ r2;
        Object obj6;
        ᲇᛱᛳᛶ r3;
        Object obj7;
        Object obj8;
        ᛵᛸᲀᲀ r4;
        Object obj9;
        ᲇᛱᛳᛶ r5;
        Object obj10;
        Object obj11;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        byte b = this.ᲀᛵᛵᲁ;
        Context context = this.ᛶᛲᲁᲀ;
        ᛱᲇᛶ r12 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                byte b2 = this.ᲁᲈᛳᛸ;
                Object obj12 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                try {
                    if (b2 != 0) {
                        if (b2 == 1) {
                            r0 = this.ᛷᲈᛸᲀ;
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        } else {
                            if (b2 != 2) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        }
                        obj2 = "备份成功 " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
                        return new ᲈᲈᲇᛲ(obj2);
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    r0 = ᲈᛴ.ᛶᛲᲁᲀ(context);
                    if (r0 == null) {
                        return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception("WebDav未配置")));
                    }
                    this.ᛷᲈᛸᲀ = r0;
                    this.ᲁᲈᛳᛸ = (byte) 1;
                    ᛳᛶᲈᲇ r6 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    Object obj13 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᲁᲁᛴᛵ(r0, "DouyinBackup", "/", null), this);
                    if (obj13 != r12) {
                        obj13 = obj12;
                    }
                    if (obj13 == r12) {
                        return r12;
                    }
                    ᲇᛱᛳᛶ r15 = r0;
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    byte[] bytes = ᲈᛴ.ᲁᲈᲁᛶ().toString().getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
                    if (bytes.length > 16777216) {
                        throw new IllegalArgumentException("配置备份超过 16MB，已停止上传".toString());
                    }
                    this.ᛷᲈᛸᲀ = null;
                    this.ᲁᲈᛳᛸ = (byte) 2;
                    r15.getClass();
                    ᛳᛶᲈᲇ r7 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    Object obj14 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᲈᲈᛳᛵ(r15, "/DouyinBackup", "config_backup.json", bytes, (ᛲᛲᛷ) null), this);
                    if (obj14 == r12) {
                        obj12 = obj14;
                    }
                    if (obj12 == r12) {
                        return r12;
                    }
                    obj2 = "备份成功 " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
                    return new ᲈᲈᲇᛲ(obj2);
                } catch (Exception e) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("WebDav备份失败", e);
                    obj2 = new ᛴᲇᛴᛶ(new Exception("备份失败: " + e.getMessage()));
                }
                break;
            case 1:
                byte b3 = this.ᲁᲈᛳᛸ;
                try {
                    if (b3 != 0) {
                        if (b3 == 1) {
                            r1 = this.ᛷᲈᛸᲀ;
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj4 = obj;
                        } else {
                            if (b3 != 2) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj5 = obj;
                        }
                        r2 = (ᛵᛸᲀᲀ) obj5;
                        if (r2 != null) {
                            ᛸᛴᲇ r8 = r2.ᲈᛵᲇᛶ;
                            obj3 = "最后备份: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format((Date) r8.ᛲᛲᛸᲈ) + "\n大小: " + (((Long) r8.ᲁᲈᲁᛶ).longValue() / 1024) + "KB";
                        } else {
                            obj3 = "暂无备份";
                        }
                        return new ᲈᲈᲇᛲ(obj3);
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    r1 = ᲈᛴ.ᛶᛲᲁᲀ(context);
                    if (r1 == null) {
                        return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception("WebDav未配置")));
                    }
                    this.ᛷᲈᛸᲀ = r1;
                    this.ᲁᲈᛳᛸ = (byte) 1;
                    obj4 = r1.ᛵᲇᛴᲇ("config_backup.json", "/DouyinBackup", false, this);
                    if (obj4 == r12) {
                        return r12;
                    }
                    ᲇᛱᛳᛶ r14 = r1;
                    if (!((Boolean) obj4).booleanValue()) {
                        return new ᲈᲈᲇᛲ("暂无备份");
                    }
                    this.ᛷᲈᛸᲀ = null;
                    this.ᲁᲈᛳᛸ = (byte) 2;
                    r14.getClass();
                    ᛳᛶᲈᲇ r9 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    obj5 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛷᛸᛳᲈ(r14, "/DouyinBackup", "config_backup.json", null, (byte) 1), this);
                    if (obj5 == r12) {
                        return r12;
                    }
                    r2 = (ᛵᛸᲀᲀ) obj5;
                    if (r2 != null) {
                        ᛸᛴᲇ r10 = r2.ᲈᛵᲇᛶ;
                        obj3 = "最后备份: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format((Date) r10.ᛲᛲᛸᲈ) + "\n大小: " + (((Long) r10.ᲁᲈᲁᛶ).longValue() / 1024) + "KB";
                    } else {
                        obj3 = "暂无备份";
                    }
                    return new ᲈᲈᲇᛲ(obj3);
                } catch (Exception e2) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("获取备份信息失败", e2);
                    obj3 = new ᛴᲇᛴᛶ(new Exception("获取备份信息失败: " + e2.getMessage()));
                }
                break;
            case 2:
                byte b4 = this.ᲁᲈᛳᛸ;
                try {
                    if (b4 != 0) {
                        if (b4 == 1) {
                            r3 = this.ᛷᲈᛸᲀ;
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj7 = obj;
                        } else {
                            if (b4 != 2) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj8 = obj;
                        }
                        r4 = (ᛵᛸᲀᲀ) obj8;
                        if (r4 != null) {
                            ᛸᛴᲇ r11 = r4.ᲈᛵᲇᛶ;
                            obj6 = "最后备份: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format((Date) r11.ᛲᛲᛸᲈ) + "\n大小: " + (((Long) r11.ᲁᲈᲁᛶ).longValue() / 1024) + "KB";
                        } else {
                            obj6 = "暂无插眼数据备份";
                        }
                        return new ᲈᲈᲇᛲ(obj6);
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    r3 = ᲈᛴ.ᛶᛲᲁᲀ(context);
                    if (r3 == null) {
                        return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception("WebDav未配置")));
                    }
                    this.ᛷᲈᛸᲀ = r3;
                    this.ᲁᲈᛳᛸ = (byte) 1;
                    obj7 = r3.ᛵᲇᛴᲇ("ward_data_backup.json", "/DouyinBackup", false, this);
                    if (obj7 == r12) {
                        return r12;
                    }
                    ᲇᛱᛳᛶ r16 = r3;
                    if (!((Boolean) obj7).booleanValue()) {
                        return new ᲈᲈᲇᛲ("暂无插眼数据备份");
                    }
                    this.ᛷᲈᛸᲀ = null;
                    this.ᲁᲈᛳᛸ = (byte) 2;
                    r16.getClass();
                    ᛳᛶᲈᲇ r13 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    obj8 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛷᛸᛳᲈ(r16, "/DouyinBackup", "ward_data_backup.json", null, (byte) 1), this);
                    if (obj8 == r12) {
                        return r12;
                    }
                    r4 = (ᛵᛸᲀᲀ) obj8;
                    if (r4 != null) {
                        ᛸᛴᲇ r17 = r4.ᲈᛵᲇᛶ;
                        obj6 = "最后备份: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format((Date) r17.ᛲᛲᛸᲈ) + "\n大小: " + (((Long) r17.ᲁᲈᲁᛶ).longValue() / 1024) + "KB";
                    } else {
                        obj6 = "暂无插眼数据备份";
                    }
                    return new ᲈᲈᲇᛲ(obj6);
                } catch (Exception e3) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("获取插眼数据备份信息失败", e3);
                    obj6 = new ᛴᲇᛴᛶ(new Exception("获取插眼数据备份信息失败: " + e3.getMessage()));
                }
                break;
            default:
                byte b5 = this.ᲁᲈᛳᛸ;
                try {
                    if (b5 != 0) {
                        if (b5 == 1) {
                            r5 = this.ᛷᲈᛸᲀ;
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj10 = obj;
                        } else {
                            if (b5 != 2) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj11 = obj;
                        }
                        JSONObject jSONObject = new JSONObject((String) obj11);
                        ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                        ᲁᲈᲈᛴ r18 = ᲈᛴ.ᛲᛴᲁᛷ(jSONObject);
                        String str2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(jSONObject.optLong("backupTime", 0L)));
                        arrayList = r18.ᛶᛴᛵᲁ;
                        if (arrayList.isEmpty()) {
                            arrayList2 = null;
                        } else {
                            arrayList2 = arrayList;
                        }
                        str = arrayList2 != null ? ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList2, "、", "\n已忽略损坏图标: ", null, new ᛳᛱᲈᛴ((byte) 29), 28) : null;
                        if (str == null) {
                            str = "";
                        }
                        obj9 = "恢复成功\n备份时间: " + str2 + str;
                        return new ᲈᲈᲇᛲ(obj9);
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    r5 = ᲈᛴ.ᛶᛲᲁᲀ(context);
                    if (r5 == null) {
                        return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception("WebDav未配置")));
                    }
                    this.ᛷᲈᛸᲀ = r5;
                    this.ᲁᲈᛳᛸ = (byte) 1;
                    obj10 = r5.ᛵᲇᛴᲇ("config_backup.json", "/DouyinBackup", false, this);
                    if (obj10 == r12) {
                        return r12;
                    }
                    if (!((Boolean) obj10).booleanValue()) {
                        return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception("未找到备份文件")));
                    }
                    ᲇᛱᛳᛶ r19 = r5;
                    ᲈᛴ r20 = ᲈᛴ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = null;
                    this.ᲁᲈᛳᛸ = (byte) 2;
                    obj11 = r20.ᲀᛵᛵᲁ(r19, "config_backup.json", "/DouyinBackup", 16777216L, "配置备份", this);
                    if (obj11 == r12) {
                        return r12;
                    }
                    JSONObject jSONObject2 = new JSONObject((String) obj11);
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    ᲁᲈᲈᛴ r110 = ᲈᛴ.ᛲᛴᲁᛷ(jSONObject2);
                    String str3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(jSONObject2.optLong("backupTime", 0L)));
                    arrayList = r110.ᛶᛴᛵᲁ;
                    if (arrayList.isEmpty()) {
                        arrayList2 = arrayList;
                    } else {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null) {
                    }
                    if (str == null) {
                        str = "";
                    }
                    obj9 = "恢复成功\n备份时间: " + str3 + str;
                    return new ᲈᲈᲇᛲ(obj9);
                } catch (Exception e4) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("WebDav恢复失败", e4);
                    obj9 = new ᛴᲇᛴᛶ(new Exception("恢复失败: " + e4.getMessage()));
                }
                break;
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((ᲁᛷᛵᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲁᛷᛵᲀ(this.ᛶᛲᲁᲀ, r3, (byte) 0);
            case 1:
                return new ᲁᛷᛵᲀ(this.ᛶᛲᲁᲀ, r3, (byte) 1);
            case 2:
                return new ᲁᛷᛵᲀ(this.ᛶᛲᲁᲀ, r3, (byte) 2);
            default:
                return new ᲁᛷᛵᲀ(this.ᛶᛲᲁᲀ, r3, (byte) 3);
        }
    }
}
