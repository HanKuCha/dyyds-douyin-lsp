package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛱᛵᲀ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public static boolean ᲇᛲᛲᛳ(ᲇᛶᛶᲇ r1, ᛸᛶᲁᛲ r2) {
        r2.getClass();
        if (!(r2 instanceof ᛲᲁᲁᛵ)) {
            return false;
        }
        Pattern pattern = r1.ᛲᛲᛸᲈ;
        Iterator it = ((ᛲᲁᲁᛵ) r2).ᛴᛱᛲᛵ.iterator();
        while (it.hasNext()) {
            if (pattern.matcher(ᲈᛵᲇᛶ((ᛸᛶᲁᛲ) it.next())).matches()) {
                return true;
            }
        }
        return false;
    }

    public static String ᲈᛵᲇᛶ(ᛸᛶᲁᛲ r1) {
        r1.getClass();
        if ((r1 instanceof ᛵᛳᲇᛸ) || (r1 instanceof ᲀᛷᛱᛸ)) {
            return r1.ᲁᲈᲁᛶ().ᛴᛱᛲᛵ;
        }
        return r1 instanceof ᛶᲈᛶᛶ ? ((ᛶᲈᛶᛶ) r1).ᛴᛱᛲᛵ.toString() : "";
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:105:0x0200  */
    /* JADX WARN: Code duplicated, block: B:107:0x0207  */
    /* JADX WARN: Code duplicated, block: B:110:0x0216  */
    /* JADX WARN: Code duplicated, block: B:112:0x021a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0221  */
    /* JADX WARN: Code duplicated, block: B:125:0x024e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0252  */
    /* JADX WARN: Code duplicated, block: B:129:0x0259  */
    /* JADX WARN: Code duplicated, block: B:132:0x0268  */
    /* JADX WARN: Code duplicated, block: B:134:0x026c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0273  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:159:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:162:0x02de  */
    /* JADX WARN: Code duplicated, block: B:164:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:166:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:177:0x0316  */
    /* JADX WARN: Code duplicated, block: B:179:0x031a  */
    /* JADX WARN: Code duplicated, block: B:181:0x0321  */
    /* JADX WARN: Code duplicated, block: B:184:0x0330  */
    /* JADX WARN: Code duplicated, block: B:186:0x0334  */
    /* JADX WARN: Code duplicated, block: B:188:0x033b  */
    /* JADX WARN: Code duplicated, block: B:313:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:? A[RETURN, SYNTHETIC] */
    public final boolean ᛶᛴᛵᲁ(ᛸᛶᲁᛲ r4, ᛸᛶᲁᛲ r5, ᲈᛱᛶ r6) {
        ᛲᲁᲁᛵ r3;
        ᛲᲁᲁᛵ r7;
        ᛲᲁᲁᛵ r8;
        ᛲᲁᲁᛵ r9;
        ᛲᲁᲁᛵ r10;
        boolean z;
        ᛲᲁᲁᛵ r11;
        ᛲᲁᲁᛵ r12;
        byte b = this.ᛶᛴᛵᲁ;
        ᛵᛲᲇᲁ r0 = ᛵᛲᲇᲁ.ᛸᛳᛱᛷ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛲᲁᲁᛵ r13 = r5.ᛸᛳᛱᛷ();
                r4.getClass();
                if (r4 instanceof ᛷᛵᲈᲀ) {
                    ᛸᛶᲁᛲ r14 = ((ᛷᛵᲈᲀ) r4).ᛷᲈᛸᲀ();
                    r14.getClass();
                    if (!(r14 instanceof ᛲᲁᲁᛵ)) {
                        return true;
                    }
                    ᛲᲁᲁᛵ r15 = (ᛲᲁᲁᛵ) r14;
                    Iterator it = r13.ᛴᛱᛲᛵ.iterator();
                    while (it.hasNext()) {
                        if (!r15.ᛴᛱᛲᛵ.contains((ᛸᛶᲁᛲ) it.next())) {
                        }
                    }
                    return true;
                }
                return false;
            case 1:
                r5.getClass();
                if (r5 instanceof ᛷᛵᲈᲀ) {
                    ᛸᛶᲁᛲ r16 = ((ᛷᛵᲈᲀ) r5).ᛷᲈᛸᲀ();
                    r16.getClass();
                    if (!(r16 instanceof ᛲᛱᛷᛵ)) {
                        r3 = r16.ᛸᛳᛱᛷ();
                    }
                    return false;
                }
                r3 = r5.ᛸᛳᛱᛷ();
                r4.getClass();
                if (r4 instanceof ᛷᛵᲈᲀ) {
                    ᛸᛶᲁᛲ r17 = ((ᛷᛵᲈᲀ) r4).ᛷᲈᛸᲀ();
                    r17.getClass();
                    if (!(r17 instanceof ᛲᛱᛷᛵ)) {
                        r7 = r17.ᛸᛳᛱᛷ();
                    }
                    return false;
                }
                r7 = r4.ᛸᛳᛱᛷ();
                for (ᛸᛶᲁᛲ r18 : r7.ᛴᛱᛲᛵ) {
                    Iterator it2 = r3.ᛴᛱᛲᛵ.iterator();
                    while (it2.hasNext()) {
                        if (r18.equals((ᛸᛶᲁᛲ) it2.next())) {
                            return true;
                        }
                    }
                }
                return false;
            case 2:
                r4.getClass();
                if (r4 instanceof ᛵᛳᲇᛸ) {
                    r5.getClass();
                    if (r5 instanceof ᛵᛳᲇᛸ) {
                        return ((ᛵᛳᲇᛸ) r4).ᛴᛱᛲᛵ.contains(((ᛵᛳᲇᛸ) r5).ᛴᛱᛲᛵ);
                    }
                }
                if (!(r4 instanceof ᛷᛵᲈᲀ)) {
                    return false;
                }
                ᛸᛶᲁᛲ r19 = ((ᛷᛵᲈᲀ) r4).ᛷᲈᛸᲀ();
                r19.getClass();
                if (r19 instanceof ᛲᛱᛷᛵ) {
                    return false;
                }
                return r19.ᛸᛳᛱᛷ().ᛴᛱᛲᛵ.contains(r5);
            case 3:
                r4.getClass();
                if (r4 instanceof ᛵᛳᲇᛸ) {
                    if (((ᛵᛳᲇᛸ) r4).ᛴᛱᛲᛵ.isEmpty() == r5.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ.booleanValue()) {
                        return true;
                    }
                } else if (r4 instanceof ᛷᛵᲈᲀ) {
                    ᛷᛵᲈᲀ r20 = (ᛷᛵᲈᲀ) r4;
                    if (((r20.ᲁᲈᛳᛸ() instanceof List) || (r20.ᲁᲈᛳᛸ() instanceof Map) ? ((Collection) r20.ᲁᲈᛳᛸ()).size() == 0 : !((r20.ᲁᲈᛳᛸ() instanceof String) && ((String) r20.ᲁᲈᛳᛸ()).length() != 0)) == r5.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ.booleanValue()) {
                        return true;
                    }
                }
                return false;
            case 4:
                r4.getClass();
                if (r4 instanceof ᛷᛵᲈᲀ) {
                    r5.getClass();
                    if (r5 instanceof ᛷᛵᲈᲀ) {
                        ᛷᛵᲈᲀ r21 = (ᛷᛵᲈᲀ) r4;
                        ᛷᛵᲈᲀ r22 = (ᛷᛵᲈᲀ) r5;
                        if (r21 == r22) {
                            return true;
                        }
                        Object obj = r21.ᛴᛱᛲᛵ;
                        if (obj != null) {
                            if (obj.equals(r22.ᲁᲈᛳᛸ())) {
                                return true;
                            }
                        } else if (r22.ᛴᛱᛲᛵ == null) {
                            return true;
                        }
                        return false;
                    }
                }
                return r4.equals(r5);
            case 5:
                r4.getClass();
                if (!(r4 instanceof ᛶᲈᛶᛶ)) {
                    r5.getClass();
                    if (!(r5 instanceof ᛶᲈᛶᛶ)) {
                        throw new ᲀᛸᛳᲀ("Failed to evaluate exists expression");
                    }
                }
                return r4.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ.booleanValue() == r5.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ.booleanValue();
            case 6:
                r4.getClass();
                if (r4 instanceof ᲀᛷᛱᛸ) {
                    r5.getClass();
                    if (r5 instanceof ᲀᛷᛱᛸ) {
                        if (((ᲀᛷᛱᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᲀᛷᛱᛸ) r5).ᛴᛱᛲᛵ) >= 0) {
                            return true;
                        }
                    } else if (r4 instanceof ᛵᛳᲇᛸ) {
                        r5.getClass();
                        if (r5 instanceof ᛵᛳᲇᛸ) {
                            if (((ᛵᛳᲇᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᛵᛳᲇᛸ) r5).ᛴᛱᛲᛵ) >= 0) {
                                return true;
                            }
                        } else if (r4 instanceof ᛸᲁᛶᲇ) {
                            r5.getClass();
                            if ((r5 instanceof ᛸᲁᛶᲇ) && ((ᛸᲁᛶᲇ) r4).ᛴᛱᛲᛵ.compareTo(((ᛸᲁᛶᲇ) r5).ᛴᛱᛲᛵ) >= 0) {
                                return true;
                            }
                        }
                    } else if (r4 instanceof ᛸᲁᛶᲇ) {
                        r5.getClass();
                        if (r5 instanceof ᛸᲁᛶᲇ) {
                            return true;
                        }
                    }
                } else if (r4 instanceof ᛵᛳᲇᛸ) {
                    r5.getClass();
                    if (r5 instanceof ᛵᛳᲇᛸ) {
                        if (((ᛵᛳᲇᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᛵᛳᲇᛸ) r5).ᛴᛱᛲᛵ) >= 0) {
                            return true;
                        }
                    } else if (r4 instanceof ᛸᲁᛶᲇ) {
                        r5.getClass();
                        if (r5 instanceof ᛸᲁᛶᲇ) {
                            return true;
                        }
                    }
                } else if (r4 instanceof ᛸᲁᛶᲇ) {
                    r5.getClass();
                    if (r5 instanceof ᛸᲁᛶᲇ) {
                        return true;
                    }
                }
                return false;
            case 7:
                r4.getClass();
                if (r4 instanceof ᲀᛷᛱᛸ) {
                    r5.getClass();
                    if (r5 instanceof ᲀᛷᛱᛸ) {
                        if (((ᲀᛷᛱᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᲀᛷᛱᛸ) r5).ᛴᛱᛲᛵ) > 0) {
                            return true;
                        }
                    } else if (r4 instanceof ᛵᛳᲇᛸ) {
                        r5.getClass();
                        if (r5 instanceof ᛵᛳᲇᛸ) {
                            if (((ᛵᛳᲇᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᛵᛳᲇᛸ) r5).ᛴᛱᛲᛵ) > 0) {
                                return true;
                            }
                        } else if (r4 instanceof ᛸᲁᛶᲇ) {
                            r5.getClass();
                            if ((r5 instanceof ᛸᲁᛶᲇ) && ((ᛸᲁᛶᲇ) r4).ᛴᛱᛲᛵ.compareTo(((ᛸᲁᛶᲇ) r5).ᛴᛱᛲᛵ) > 0) {
                                return true;
                            }
                        }
                    } else if (r4 instanceof ᛸᲁᛶᲇ) {
                        r5.getClass();
                        if (r5 instanceof ᛸᲁᛶᲇ) {
                            return true;
                        }
                    }
                } else if (r4 instanceof ᛵᛳᲇᛸ) {
                    r5.getClass();
                    if (r5 instanceof ᛵᛳᲇᛸ) {
                        if (((ᛵᛳᲇᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᛵᛳᲇᛸ) r5).ᛴᛱᛲᛵ) > 0) {
                            return true;
                        }
                    } else if (r4 instanceof ᛸᲁᛶᲇ) {
                        r5.getClass();
                        if (r5 instanceof ᛸᲁᛶᲇ) {
                            return true;
                        }
                    }
                } else if (r4 instanceof ᛸᲁᛶᲇ) {
                    r5.getClass();
                    if (r5 instanceof ᛸᲁᛶᲇ) {
                        return true;
                    }
                }
                return false;
            case 8:
                r5.getClass();
                if (r5 instanceof ᛷᛵᲈᲀ) {
                    ᛸᛶᲁᛲ r23 = ((ᛷᛵᲈᲀ) r5).ᛷᲈᛸᲀ();
                    r23.getClass();
                    if (r23 instanceof ᛲᛱᛷᛵ) {
                        return false;
                    }
                    r8 = r23.ᛸᛳᛱᛷ();
                } else {
                    r8 = r5.ᛸᛳᛱᛷ();
                }
                return r8.ᛴᛱᛲᛵ.contains(r4);
            case 9:
                r4.getClass();
                if (r4 instanceof ᲀᛷᛱᛸ) {
                    r5.getClass();
                    if (r5 instanceof ᲀᛷᛱᛸ) {
                        if (((ᲀᛷᛱᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᲀᛷᛱᛸ) r5).ᛴᛱᛲᛵ) <= 0) {
                            return true;
                        }
                    } else if (r4 instanceof ᛵᛳᲇᛸ) {
                        r5.getClass();
                        if (r5 instanceof ᛵᛳᲇᛸ) {
                            if (((ᛵᛳᲇᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᛵᛳᲇᛸ) r5).ᛴᛱᛲᛵ) <= 0) {
                                return true;
                            }
                        } else if (r4 instanceof ᛸᲁᛶᲇ) {
                            r5.getClass();
                            if ((r5 instanceof ᛸᲁᛶᲇ) && ((ᛸᲁᛶᲇ) r4).ᛴᛱᛲᛵ.compareTo(((ᛸᲁᛶᲇ) r5).ᛴᛱᛲᛵ) <= 0) {
                                return true;
                            }
                        }
                    } else if (r4 instanceof ᛸᲁᛶᲇ) {
                        r5.getClass();
                        if (r5 instanceof ᛸᲁᛶᲇ) {
                            return true;
                        }
                    }
                } else if (r4 instanceof ᛵᛳᲇᛸ) {
                    r5.getClass();
                    if (r5 instanceof ᛵᛳᲇᛸ) {
                        if (((ᛵᛳᲇᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᛵᛳᲇᛸ) r5).ᛴᛱᛲᛵ) <= 0) {
                            return true;
                        }
                    } else if (r4 instanceof ᛸᲁᛶᲇ) {
                        r5.getClass();
                        if (r5 instanceof ᛸᲁᛶᲇ) {
                            return true;
                        }
                    }
                } else if (r4 instanceof ᛸᲁᛶᲇ) {
                    r5.getClass();
                    if (r5 instanceof ᛸᲁᛶᲇ) {
                        return true;
                    }
                }
                return false;
            case 10:
                r4.getClass();
                if (r4 instanceof ᲀᛷᛱᛸ) {
                    r5.getClass();
                    if (r5 instanceof ᲀᛷᛱᛸ) {
                        if (((ᲀᛷᛱᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᲀᛷᛱᛸ) r5).ᛴᛱᛲᛵ) < 0) {
                            return true;
                        }
                    } else if (r4 instanceof ᛵᛳᲇᛸ) {
                        r5.getClass();
                        if (r5 instanceof ᛵᛳᲇᛸ) {
                            if (((ᛵᛳᲇᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᛵᛳᲇᛸ) r5).ᛴᛱᛲᛵ) < 0) {
                                return true;
                            }
                        } else if (r4 instanceof ᛸᲁᛶᲇ) {
                            r5.getClass();
                            if ((r5 instanceof ᛸᲁᛶᲇ) && ((ᛸᲁᛶᲇ) r4).ᛴᛱᛲᛵ.compareTo(((ᛸᲁᛶᲇ) r5).ᛴᛱᛲᛵ) < 0) {
                                return true;
                            }
                        }
                    } else if (r4 instanceof ᛸᲁᛶᲇ) {
                        r5.getClass();
                        if (r5 instanceof ᛸᲁᛶᲇ) {
                            return true;
                        }
                    }
                } else if (r4 instanceof ᛵᛳᲇᛸ) {
                    r5.getClass();
                    if (r5 instanceof ᛵᛳᲇᛸ) {
                        if (((ᛵᛳᲇᛸ) r4).ᛴᛱᛲᛵ.compareTo(((ᛵᛳᲇᛸ) r5).ᛴᛱᛲᛵ) < 0) {
                            return true;
                        }
                    } else if (r4 instanceof ᛸᲁᛶᲇ) {
                        r5.getClass();
                        if (r5 instanceof ᛸᲁᛶᲇ) {
                            return true;
                        }
                    }
                } else if (r4 instanceof ᛸᲁᛶᲇ) {
                    r5.getClass();
                    if (r5 instanceof ᛸᲁᛶᲇ) {
                        return true;
                    }
                }
                return false;
            case 11:
                r5.getClass();
                if (r5 instanceof ᛷᛵᲈᲀ) {
                    ᛸᛶᲁᛲ r24 = ((ᛷᛵᲈᲀ) r5).ᛷᲈᛸᲀ();
                    r24.getClass();
                    if (!(r24 instanceof ᛲᛱᛷᛵ)) {
                        r9 = r24.ᛸᛳᛱᛷ();
                    }
                    return false;
                }
                r9 = r5.ᛸᛳᛱᛷ();
                r4.getClass();
                if (r4 instanceof ᛷᛵᲈᲀ) {
                    ᛸᛶᲁᛲ r25 = ((ᛷᛵᲈᲀ) r4).ᛷᲈᛸᲀ();
                    r25.getClass();
                    if (!(r25 instanceof ᛲᛱᛷᛵ)) {
                        r10 = r25.ᛸᛳᛱᛷ();
                    }
                    return false;
                }
                r10 = r4.ᛸᛳᛱᛷ();
                for (ᛸᛶᲁᛲ r26 : r10.ᛴᛱᛲᛵ) {
                    Iterator it3 = r9.ᛴᛱᛲᛵ.iterator();
                    while (it3.hasNext()) {
                        if (r26.equals((ᛸᛶᲁᛲ) it3.next())) {
                            return false;
                        }
                    }
                }
                return true;
            case 12:
                z = ((ᲈᛱᛵᲀ) ᲀᲈᲀᛴ.ᛶᛴᛵᲁ.get(r0)).ᛶᛴᛵᲁ(r4, r5, r6);
                break;
            case 13:
                z = ((ᲈᛱᛵᲀ) ᲀᲈᲀᛴ.ᛶᛴᛵᲁ.get(ᛵᛲᲇᲁ.ᛵᛷᛶ)).ᛶᛴᛵᲁ(r4, r5, r6);
                break;
            case 14:
                r5.getClass();
                throw new ᲁᛸᲇᛶ("Expected predicate node");
            case 15:
                r4.getClass();
                boolean z2 = r4 instanceof ᲇᛶᛶᲇ;
                r5.getClass();
                if (!((r5 instanceof ᲇᛶᛶᲇ) ^ z2)) {
                    return false;
                }
                if (z2) {
                    if ((r5 instanceof ᛲᲁᲁᛵ) || ((r5 instanceof ᛷᛵᲈᲀ) && (((ᛷᛵᲈᲀ) r5).ᲁᲈᛳᛸ() instanceof List))) {
                        return ᲇᛲᛲᛳ((ᲇᛶᛶᲇ) r4, r5.ᲇᛲᛲᛳ().ᛷᲈᛸᲀ());
                    }
                    return ((ᲇᛶᛶᲇ) r4).ᛲᛲᛸᲈ.matcher(ᲈᛵᲇᛶ(r5)).matches();
                }
                if ((r4 instanceof ᛲᲁᲁᛵ) || ((r4 instanceof ᛷᛵᲈᲀ) && (((ᛷᛵᲈᲀ) r4).ᲁᲈᛳᛸ() instanceof List))) {
                    return ᲇᛲᛲᛳ(r5.ᛲᛲᛸᲈ(), r4.ᲇᛲᛲᛳ().ᛷᲈᛸᲀ());
                }
                return r5.ᛲᛲᛸᲈ().ᛲᛲᛸᲈ.matcher(ᲈᛵᲇᛶ(r4)).matches();
            case 16:
                r5.getClass();
                if (r5 instanceof ᲀᛷᛱᛸ) {
                    int iIntValue = ((ᲀᛷᛱᛸ) r5).ᛴᛱᛲᛵ.intValue();
                    r4.getClass();
                    if (r4 instanceof ᛵᛳᲇᛸ) {
                        if (((ᛵᛳᲇᛸ) r4).ᛴᛱᛲᛵ.length() == iIntValue) {
                            return true;
                        }
                    } else if (r4 instanceof ᛷᛵᲈᲀ) {
                        ᛷᛵᲈᲀ r27 = (ᛷᛵᲈᲀ) r4;
                        if ((r27.ᲁᲈᛳᛸ() instanceof List ? ((List) r27.ᲁᲈᛳᛸ()).size() : -1) == iIntValue) {
                            return true;
                        }
                    }
                }
                return false;
            case 17:
                r5.getClass();
                if (r5 instanceof ᛷᛵᲈᲀ) {
                    ᛸᛶᲁᛲ r28 = ((ᛷᛵᲈᲀ) r5).ᛷᲈᛸᲀ();
                    r28.getClass();
                    if (!(r28 instanceof ᛲᛱᛷᛵ)) {
                        r11 = r28.ᛸᛳᛱᛷ();
                    }
                    return false;
                }
                r11 = r5.ᛸᛳᛱᛷ();
                r4.getClass();
                if (r4 instanceof ᛷᛵᲈᲀ) {
                    ᛸᛶᲁᛲ r29 = ((ᛷᛵᲈᲀ) r4).ᛷᲈᛸᲀ();
                    r29.getClass();
                    if (!(r29 instanceof ᛲᛱᛷᛵ)) {
                        r12 = r29.ᛸᛳᛱᛷ();
                    }
                    return false;
                }
                r12 = r4.ᛸᛳᛱᛷ();
                Iterator it4 = r12.ᛴᛱᛲᛵ.iterator();
                while (it4.hasNext()) {
                    if (!r11.ᛴᛱᛲᛵ.contains((ᛸᛶᲁᛲ) it4.next())) {
                        return false;
                    }
                }
                return true;
            case 18:
                return r5.ᲈᛵᲇᛶ().ᛴᛱᛲᛵ == r4.ᲀᛵᛵᲁ(r6);
            case 19:
                if (r4.getClass().equals(r5.getClass())) {
                    return ((ᲈᛱᛵᲀ) ᲀᲈᲀᛴ.ᛶᛴᛵᲁ.get(r0)).ᛶᛴᛵᲁ(r4, r5, r6);
                }
                return false;
            default:
                z = ((ᲈᛱᛵᲀ) ᲀᲈᲀᛴ.ᛶᛴᛵᲁ.get(ᛵᛲᲇᲁ.ᲀᛵᛵᲁ)).ᛶᛴᛵᲁ(r4, r5, r6);
                break;
        }
        return !z;
    }
}
