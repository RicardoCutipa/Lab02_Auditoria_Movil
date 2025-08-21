package com.bytedance.sdk.component.bTk.NP.EW.EW.NP;

import com.bytedance.sdk.component.bTk.NP.EW.Zd.EW;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
/* loaded from: classes.dex */
public abstract class Zd<T extends com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> {
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW EW;
    private Queue<T> NP = new ConcurrentLinkedQueue();
    private String Zd;
    private Queue<String> lc;

    public Zd(com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew, Queue<String> queue, String str) {
        this.EW = ew;
        this.lc = queue;
        this.Zd = str;
    }

    public void EW(T t) {
        Queue<T> queue = this.NP;
        if (queue == null || t == null) {
            return;
        }
        queue.offer(t);
    }

    public synchronized boolean NP(int i, int i2) {
        int size = this.NP.size();
        int EW = this.EW.EW();
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW(this.Zd + " size:" + size + " cacheCount:" + EW + " message:" + i);
        if (i != 2 && i != 1) {
            if (size < EW) {
                return false;
            }
            return true;
        } else if (com.bytedance.sdk.component.bTk.NP.EW.lc.EW.lc()) {
            if (size <= 0) {
                return false;
            }
            return true;
        } else if (size < EW) {
            return false;
        } else {
            return true;
        }
    }

    public synchronized List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW(int i, int i2) {
        if (NP(i, i2)) {
            ArrayList arrayList = new ArrayList(this.EW.EW());
            do {
                T poll = this.NP.poll();
                if (poll == null) {
                    break;
                }
                arrayList.add(poll);
            } while (arrayList.size() != this.EW.NP());
            return arrayList;
        }
        return null;
    }

    public synchronized void EW(int i, List<T> list) {
        if (i != -1 && i != 200 && i != 509) {
            this.NP.addAll(list);
            return;
        }
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW(this.Zd + " memory size: " + this.NP.size());
    }
}
