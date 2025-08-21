package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import java.util.Iterator;
import java.util.LinkedList;
/* loaded from: classes.dex */
public class lc {
    @GuardedBy("sLock")
    private static volatile Handler NP;
    private static final Object EW = new Object();
    @GuardedBy("sLock")
    private static final LinkedList<Runnable> lc = new LinkedList<>();
    private static Object Zd = new Object();

    /* loaded from: classes.dex */
    public static class EW extends Handler {
        public EW(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    lc.lc();
                } catch (OutOfMemoryError unused) {
                }
            }
        }
    }

    private static Handler NP() {
        Handler handler;
        if (NP == null) {
            synchronized (EW) {
                try {
                    if (NP == null) {
                        HandlerThread handlerThread = new HandlerThread("queued-work-looper", -2);
                        handlerThread.start();
                        NP = new EW(handlerThread.getLooper());
                    }
                    handler = NP;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return handler;
        }
        return NP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lc() {
        LinkedList linkedList;
        synchronized (Zd) {
            try {
                synchronized (EW) {
                    LinkedList<Runnable> linkedList2 = lc;
                    linkedList = (LinkedList) linkedList2.clone();
                    linkedList2.clear();
                    NP().removeMessages(1);
                }
                if (linkedList.size() > 0) {
                    Iterator it2 = linkedList.iterator();
                    while (it2.hasNext()) {
                        ((Runnable) it2.next()).run();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void EW(Runnable runnable, boolean z) {
        try {
            Handler NP2 = NP();
            synchronized (EW) {
                lc.add(runnable);
                if (z) {
                    NP2.sendEmptyMessageDelayed(1, 100L);
                } else {
                    NP2.sendEmptyMessage(1);
                }
            }
        } catch (OutOfMemoryError unused) {
        }
    }
}
