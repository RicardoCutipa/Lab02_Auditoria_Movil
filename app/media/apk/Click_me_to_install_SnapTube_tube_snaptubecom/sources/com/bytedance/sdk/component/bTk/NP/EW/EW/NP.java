package com.bytedance.sdk.component.bTk.NP.EW.EW;

import android.text.TextUtils;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
/* loaded from: classes.dex */
public class NP extends EW {
    private final Zd EW;
    private final lc NP;
    private final Queue<String> lc;

    public NP() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.lc = concurrentLinkedQueue;
        this.EW = new bTk(concurrentLinkedQueue);
        this.NP = new lc();
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public synchronized void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew, int i) {
        Zd zd;
        if (i != 5) {
            try {
                if (dZO.oIF().Mw().EW(dZO.oIF().bTk()) && (zd = this.EW) != null && ew != null) {
                    zd.EW(ew, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        lc lcVar = this.NP;
        if (lcVar != null && ew != null) {
            lcVar.EW(ew, i);
        }
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public synchronized void EW(int i, List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list) {
        try {
            for (com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew : list) {
                this.lc.remove(ew.lc());
            }
            Zd zd = this.EW;
            if (zd != null) {
                zd.EW(i, list);
            }
            lc lcVar = this.NP;
            if (lcVar != null) {
                lcVar.EW(i, list);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object] */
    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public synchronized List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW(int i, int i2, List<String> list) {
        List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> NP;
        try {
            List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW = this.EW.EW(i, i2, list);
            if (EW != null && EW.size() != 0) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("memory get " + EW.size());
                if ((i == 1 || i == 2) && (NP = this.NP.NP(EW.get(0), EW.size())) != null && NP.size() != 0) {
                    com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("db get " + NP.size());
                    HashMap hashMap = new HashMap();
                    for (com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew : NP) {
                        hashMap.put(ew.lc(), ew);
                    }
                    ArrayList arrayList = new ArrayList(this.lc);
                    for (com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew2 : NP) {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (TextUtils.equals(ew2.lc(), (String) it2.next())) {
                                    com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW(" duplicate delete ");
                                    hashMap.remove(ew2.lc());
                                    break;
                                }
                            }
                        }
                    }
                    for (com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew3 : EW) {
                        hashMap.put(ew3.lc(), ew3);
                    }
                    EW.clear();
                    for (String str : hashMap.keySet()) {
                        EW.add(hashMap.get(str));
                    }
                    NP.clear();
                }
            } else {
                ArrayList<String> arrayList2 = new ArrayList(this.lc);
                if (list != null && !list.isEmpty()) {
                    arrayList2.addAll(list);
                }
                List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW2 = this.NP.EW(i, i2, arrayList2);
                if (EW2 != null && EW2.size() != 0) {
                    HashMap hashMap2 = new HashMap();
                    for (com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew4 : EW2) {
                        hashMap2.put(ew4.lc(), ew4);
                    }
                    com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("allSendingQueue:" + arrayList2.size());
                    if (arrayList2.size() != 0) {
                        for (String str2 : arrayList2) {
                            if (hashMap2.get(str2) != null) {
                                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("db duplicate delete");
                                hashMap2.remove(str2);
                            }
                        }
                    }
                    EW2.clear();
                    for (String str3 : hashMap2.keySet()) {
                        EW2.add(hashMap2.get(str3));
                    }
                }
                EW = EW2;
            }
            if (EW != null && !EW.isEmpty()) {
                for (com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew5 : EW) {
                    this.lc.offer(ew5.lc());
                }
                return EW;
            }
            return new ArrayList();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public synchronized boolean EW(int i, boolean z) {
        if (this.EW.EW(i, z)) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc("memory meet");
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.DF(), 1);
            return true;
        } else if ((i == 1 || i == 2) && this.NP.EW(i, z)) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc("db meet");
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.MP(), 1);
            return true;
        } else {
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public void EW(int i, long j) {
        this.NP.EW(i, j);
        this.EW.EW(i, j);
    }
}
