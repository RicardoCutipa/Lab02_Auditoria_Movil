package com.bytedance.sdk.openadsdk.mediation.adapter.util;

import com.bytedance.sdk.openadsdk.mediation.YB.oIF;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.oA.EW;
import com.bytedance.sdk.openadsdk.mediation.oA.NP;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class PAGMObjectRefs {
    private static final ConcurrentHashMap<PAGMBaseAd, ObjectTimingTask> EW = new ConcurrentHashMap<>();
    private static long NP = 20000;

    /* loaded from: classes.dex */
    public static class ObjectTimingTask implements Runnable {
        private final PAGMBaseAd EW;

        public ObjectTimingTask(PAGMBaseAd pAGMBaseAd) {
            this.EW = pAGMBaseAd;
        }

        @Override // java.lang.Runnable
        public void run() {
            PAGMObjectRefs.remove(this.EW);
        }
    }

    private static void EW(long j) {
        if (j >= 2147483647L) {
            return;
        }
        NP = j;
    }

    public static void add(PAGMBaseAd pAGMBaseAd) {
        if (pAGMBaseAd != null) {
            ConcurrentHashMap<PAGMBaseAd, ObjectTimingTask> concurrentHashMap = EW;
            if (!concurrentHashMap.containsKey(pAGMBaseAd)) {
                ObjectTimingTask objectTimingTask = new ObjectTimingTask(pAGMBaseAd);
                concurrentHashMap.put(pAGMBaseAd, objectTimingTask);
                NP NP2 = EW.EW().NP();
                if (NP2 != null) {
                    EW(NP2.dms());
                }
                long j = NP;
                if (j > 0) {
                    oIF.EW(objectTimingTask, j);
                }
            }
        }
    }

    public static void remove(PAGMBaseAd pAGMBaseAd) {
        ObjectTimingTask remove;
        if (pAGMBaseAd == null || (remove = EW.remove(pAGMBaseAd)) == null) {
            return;
        }
        oIF.EW(remove);
    }
}
