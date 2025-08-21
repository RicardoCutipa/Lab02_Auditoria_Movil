package com.bytedance.sdk.openadsdk.mediation.Zd.oA;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.rHn;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class dZO {
    public final Map<Integer, Boolean> EW = new HashMap();
    private final Map<Integer, AtomicInteger> NP = new HashMap();
    private final AtomicInteger lc = new AtomicInteger();
    private final AtomicBoolean Zd = new AtomicBoolean(false);
    private final AtomicInteger oA = new AtomicInteger();
    private final List<Integer> bTk = new ArrayList();
    private final AtomicInteger oIF = new AtomicInteger();
    private final List<String> dZO = new CopyOnWriteArrayList();
    private final List<String> seu = new CopyOnWriteArrayList();
    private final AtomicBoolean AJB = new AtomicBoolean(false);

    public void EW(boolean z) {
        this.Zd.set(z);
    }

    public void NP(int i) {
        this.oIF.set(i);
    }

    public int Zd() {
        int i;
        synchronized (this) {
            i = this.oA.get();
        }
        return i;
    }

    public int bTk() {
        int i;
        synchronized (this) {
            i = this.lc.get();
        }
        return i;
    }

    public boolean dZO() {
        return this.AJB.get();
    }

    public void lc() {
        synchronized (this) {
            try {
                if (this.oIF.get() != 0) {
                    this.oIF.decrementAndGet();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void oA() {
        this.oA.set(0);
        this.lc.set(0);
        this.EW.clear();
        this.NP.clear();
        this.Zd.set(false);
        this.dZO.clear();
        this.bTk.clear();
        this.AJB.set(false);
    }

    public boolean oIF() {
        if (bTk() == 0 && Zd() == 0) {
            return true;
        }
        return false;
    }

    public boolean EW() {
        return this.Zd.get();
    }

    public int NP() {
        return this.oIF.get();
    }

    public void EW(int i) {
        this.oA.set(i);
    }

    public void NP(boolean z) {
        this.AJB.set(z);
    }

    public void EW(String str) {
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    boolean contains = this.dZO.contains(str);
                    this.dZO.add(str);
                    if (contains) {
                        return;
                    }
                }
                if (this.oA.get() != 0) {
                    this.oA.decrementAndGet();
                } else {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, "decrementTotalWaterfall--waterfall Number-one---- No longer need to be reduced, otherwise it will become -1");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void NP(List<Integer> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        synchronized (this) {
            try {
                AtomicInteger atomicInteger = new AtomicInteger();
                for (Integer num : list) {
                    Boolean bool = this.EW.get(num);
                    if (bool != null && bool.booleanValue()) {
                    }
                    atomicInteger.incrementAndGet();
                }
                this.lc.set(atomicInteger.get());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean Zd(int i) {
        return this.EW.get(Integer.valueOf(i)) != null && Boolean.TRUE.equals(this.EW.get(Integer.valueOf(i)));
    }

    public int lc(int i) {
        AtomicInteger atomicInteger = this.NP.get(Integer.valueOf(i));
        if (atomicInteger != null) {
            return atomicInteger.get();
        }
        return -1;
    }

    public void oA(int i) {
        this.bTk.add(Integer.valueOf(i));
    }

    public void EW(int i, int i2) {
        this.NP.put(Integer.valueOf(i), new AtomicInteger(i2));
    }

    public void EW(int i, String str) {
        if (!TextUtils.isEmpty(str)) {
            boolean contains = this.seu.contains(str);
            this.seu.add(str);
            if (contains) {
                return;
            }
        }
        AtomicInteger atomicInteger = this.NP.get(Integer.valueOf(i));
        if (atomicInteger == null || atomicInteger.get() == 0) {
            return;
        }
        atomicInteger.decrementAndGet();
    }

    public void EW(List<Integer> list) {
        if (list != null) {
            this.lc.set(list.size());
            for (Integer num : list) {
                this.EW.put(num, Boolean.FALSE);
            }
        }
    }

    public void EW(int i, boolean z) {
        synchronized (this) {
            try {
                Boolean bool = this.EW.get(Integer.valueOf(i));
                if (bool != null && !bool.booleanValue()) {
                    this.EW.put(Integer.valueOf(i), Boolean.valueOf(z));
                    this.lc.decrementAndGet();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void EW(List<Jjt> list, List<Jjt> list2, List<Jjt> list3) {
        if (list == null || list.size() == 0) {
            return;
        }
        synchronized (this) {
            try {
                int size = list.size();
                if (list2 != null) {
                    size += list2.size();
                }
                if (list3 != null) {
                    size += list3.size();
                }
                for (Jjt jjt : list) {
                    if (jjt.MsH()) {
                        size--;
                    }
                    Iterator<String> it2 = this.dZO.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            String next = it2.next();
                            if (!TextUtils.isEmpty(next) && next.equals(jjt.Mw())) {
                                size--;
                                break;
                            }
                        }
                    }
                }
                if (!rHn.EW(list2)) {
                    for (Jjt jjt2 : list2) {
                        Iterator<String> it3 = this.dZO.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                String next2 = it3.next();
                                if (!TextUtils.isEmpty(next2) && jjt2 != null && next2.equals(jjt2.Mw())) {
                                    size--;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (!rHn.EW(list3)) {
                    for (Jjt jjt3 : list3) {
                        Iterator<String> it4 = this.dZO.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                String next3 = it4.next();
                                if (!TextUtils.isEmpty(next3) && jjt3 != null && next3.equals(jjt3.Mw())) {
                                    size--;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (size < 0) {
                    size = 0;
                }
                this.oA.set(size);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
