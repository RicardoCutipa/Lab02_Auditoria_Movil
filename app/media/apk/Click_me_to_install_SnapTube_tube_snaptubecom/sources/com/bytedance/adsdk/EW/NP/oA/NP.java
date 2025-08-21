package com.bytedance.adsdk.EW.NP.oA;

import com.bytedance.adsdk.EW.NP.NP.EW.PS;
import com.bytedance.adsdk.EW.NP.NP.EW.UtC;
import com.bytedance.adsdk.EW.NP.NP.EW.Wd;
import com.bytedance.adsdk.EW.NP.NP.EW.YB;
import com.bytedance.adsdk.EW.NP.NP.EW.bTk;
import com.bytedance.adsdk.EW.NP.NP.EW.dZO;
import com.bytedance.adsdk.EW.NP.NP.EW.dms;
import com.bytedance.adsdk.EW.NP.NP.EW.du;
import com.bytedance.adsdk.EW.NP.NP.EW.oA;
import com.bytedance.adsdk.EW.NP.NP.EW.seu;
import com.bytedance.adsdk.EW.NP.NP.EW.ypP;
import com.bytedance.adsdk.EW.NP.Zd.Zd;
import com.bytedance.adsdk.EW.NP.Zd.lc;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes.dex */
public class NP {

    /* renamed from: com.bytedance.adsdk.EW.NP.oA.NP$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[lc.values().length];
            EW = iArr;
            try {
                iArr[lc.MINUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[lc.PLUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EW[lc.DIVISION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                EW[lc.MULTI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                EW[lc.MOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                EW[lc.EQ.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                EW[lc.NOT_EQ.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                EW[lc.GT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                EW[lc.LT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                EW[lc.GT_EQ.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                EW[lc.LT_EQ.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                EW[lc.DOUBLE_AMP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                EW[lc.DOUBLE_BAR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public static com.bytedance.adsdk.EW.NP.NP.EW EW(List<com.bytedance.adsdk.EW.NP.NP.EW> list, String str, int i) {
        lc(list, str, i);
        Deque<com.bytedance.adsdk.EW.NP.NP.EW> EW = EW(NP(list, str, i));
        if (EW.size() == 1) {
            return EW.getFirst();
        }
        throw new IllegalStateException();
    }

    private static Deque<com.bytedance.adsdk.EW.NP.NP.EW> NP(List<com.bytedance.adsdk.EW.NP.NP.EW> list, String str, int i) {
        LinkedList<com.bytedance.adsdk.EW.NP.NP.EW> linkedList = new LinkedList(list);
        int i2 = 5;
        while (i2 > 0) {
            LinkedList linkedList2 = new LinkedList();
            for (com.bytedance.adsdk.EW.NP.NP.EW ew : linkedList) {
                if (!linkedList2.isEmpty() && lc.EW(((com.bytedance.adsdk.EW.NP.NP.EW) linkedList2.peekLast()).EW()) && ((lc) ((com.bytedance.adsdk.EW.NP.NP.EW) linkedList2.peekLast()).EW()).NP() == i2) {
                    com.bytedance.adsdk.EW.NP.NP.EW ew2 = (com.bytedance.adsdk.EW.NP.NP.EW) linkedList2.pollLast();
                    com.bytedance.adsdk.EW.NP.NP.EW ew3 = (com.bytedance.adsdk.EW.NP.NP.EW) linkedList2.pollLast();
                    if (!lc.EW(ew3.EW()) && !lc.EW(ew.EW())) {
                        linkedList2.addLast(EW(ew3, ew2, ew));
                    } else {
                        throw new IllegalArgumentException(str.substring(0, i));
                    }
                } else {
                    linkedList2.addLast(ew);
                }
            }
            i2--;
            linkedList = linkedList2;
        }
        return linkedList;
    }

    private static void lc(List<com.bytedance.adsdk.EW.NP.NP.EW> list, String str, int i) {
        for (com.bytedance.adsdk.EW.NP.NP.EW ew : list) {
            if (Zd.EW(ew.EW())) {
                throw new IllegalArgumentException(str.substring(0, i));
            }
        }
    }

    private static Deque<com.bytedance.adsdk.EW.NP.NP.EW> EW(Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque) {
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.adsdk.EW.NP.NP.EW ew : deque) {
            if (!linkedList.isEmpty() && ((com.bytedance.adsdk.EW.NP.NP.EW) linkedList.peekLast()).EW() == lc.COLON) {
                linkedList.pollLast();
                com.bytedance.adsdk.EW.NP.NP.EW ew2 = (com.bytedance.adsdk.EW.NP.NP.EW) linkedList.pollLast();
                if (((com.bytedance.adsdk.EW.NP.NP.EW) linkedList.pollLast()).EW() == lc.QUESTION) {
                    du duVar = new du();
                    duVar.EW((com.bytedance.adsdk.EW.NP.NP.EW) linkedList.pollLast());
                    duVar.NP(ew2);
                    duVar.lc(ew);
                    linkedList.addLast(duVar);
                } else {
                    throw new IllegalStateException();
                }
            } else {
                linkedList.addLast(ew);
            }
        }
        return linkedList;
    }

    private static com.bytedance.adsdk.EW.NP.NP.EW EW(com.bytedance.adsdk.EW.NP.NP.EW ew, com.bytedance.adsdk.EW.NP.NP.EW ew2, com.bytedance.adsdk.EW.NP.NP.EW ew3) {
        PS yb;
        switch (AnonymousClass1.EW[((lc) ew2.EW()).ordinal()]) {
            case 1:
                yb = new YB();
                break;
            case 2:
                yb = new UtC();
                break;
            case 3:
                yb = new com.bytedance.adsdk.EW.NP.NP.EW.EW();
                break;
            case 4:
                yb = new dms();
                break;
            case 5:
                yb = new ypP();
                break;
            case 6:
                yb = new com.bytedance.adsdk.EW.NP.NP.EW.Zd();
                break;
            case 7:
                yb = new Wd();
                break;
            case 8:
                yb = new bTk();
                break;
            case 9:
                yb = new seu();
                break;
            case 10:
                yb = new oA();
                break;
            case 11:
                yb = new dZO();
                break;
            case 12:
                yb = new com.bytedance.adsdk.EW.NP.NP.EW.NP();
                break;
            case 13:
                yb = new com.bytedance.adsdk.EW.NP.NP.EW.lc();
                break;
            default:
                throw new UnsupportedOperationException(ew2.EW().toString());
        }
        yb.EW(ew);
        yb.NP(ew3);
        return yb;
    }

    public static boolean EW(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) {
            return !(obj instanceof Number) || ((Number) obj).floatValue() >= 0.0f;
        }
        return false;
    }
}
