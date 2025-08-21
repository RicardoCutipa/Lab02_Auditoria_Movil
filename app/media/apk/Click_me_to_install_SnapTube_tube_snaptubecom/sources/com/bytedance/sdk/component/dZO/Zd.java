package com.bytedance.sdk.component.dZO;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.ypP;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class Zd {
    private static AtomicInteger lc = new AtomicInteger(0);
    public static final String[] EW = {"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};
    public static final String[] NP = {"tt_pangle", "bd_tracker"};
    private static int Zd = 0;
    private static int oA = 0;

    /* loaded from: classes.dex */
    public static class EW {
        public int EW;
        public String NP;
        public String Zd;
        public String lc;

        public EW(String str, int i, String str2, String str3) {
            this.lc = str;
            this.EW = i;
            this.Zd = str2;
            this.NP = str3;
        }

        public void EW(int i) {
            this.EW = i;
        }

        public String toString() {
            return "ThreadModel{times=" + this.EW + ", name='" + this.NP + "', lastStackStack='" + this.lc + "'}";
        }

        public int EW() {
            return this.EW;
        }
    }

    public static void EW() {
        try {
            NP();
        } catch (Throwable unused) {
        }
    }

    private static void NP() {
        String str;
        lc seu = bTk.seu();
        if (seu == null) {
            return;
        }
        int i = 1;
        int addAndGet = lc.addAndGet(1);
        int i2 = bTk.lc;
        if (i2 >= 0 && addAndGet % i2 == 0 && Looper.getMainLooper() != Looper.myLooper()) {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            HashMap hashMap = new HashMap();
            if (allStackTraces == null) {
                return;
            }
            boolean EW2 = ypP.EW();
            int size = allStackTraces.size();
            if (size > oA) {
                oA = size;
            }
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = allStackTraces.entrySet().iterator();
            int i3 = 0;
            int i4 = 0;
            while (it2.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                i4 += i;
                Thread key = next.getKey();
                StackTraceElement[] value = next.getValue();
                StringBuilder sb = new StringBuilder("\n");
                if (EW2) {
                    sb.append("Thread Name is : " + key.getName());
                    sb.append("\n");
                }
                int length = value.length;
                String str2 = null;
                int i5 = 0;
                while (i5 < length) {
                    String stackTraceElement = value[i5].toString();
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = it2;
                    if (EW2) {
                        sb.append(stackTraceElement + "\n");
                    }
                    if (TextUtils.isEmpty(str2)) {
                        if (!EW(stackTraceElement, EW)) {
                            str = stackTraceElement;
                            if (!EW(key.getName(), NP)) {
                            }
                        } else {
                            str = stackTraceElement;
                        }
                        i3++;
                        str2 = str;
                    }
                    i5++;
                    it2 = it3;
                }
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it4 = it2;
                if (EW2) {
                    if (!TextUtils.isEmpty(str2)) {
                        String str3 = str2 + "&" + key.getName();
                        EW ew = (EW) hashMap.get(str3);
                        if (ew != null) {
                            ew.EW(ew.EW() + 1);
                        } else {
                            ew = new EW(str3, 1, sb.toString(), key.getName());
                        }
                        hashMap.put(str3, ew);
                    }
                    if (!TextUtils.isEmpty(sb.toString())) {
                        Log.e("PoolTaskStatistics", "Thread index = " + i4 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                        Log.w("PoolTaskStatistics", sb.toString());
                    }
                }
                it2 = it4;
                i = 1;
            }
            if (i3 > Zd) {
                Zd = i3;
            }
            if (EW2) {
                Log.e("PoolTaskStatistics", "SDK current threads=" + i3 + ", SDK Max threads=" + Zd + ", Application threads = " + size + ", Application max threads = " + oA);
                for (Map.Entry entry : hashMap.entrySet()) {
                    Log.i("PoolTaskStatistics", ((EW) entry.getValue()).toString());
                }
            }
            seu.EW(new com.bytedance.sdk.component.dZO.NP.EW(i3, Zd, size, oA));
        }
    }

    private static boolean EW(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
