package o;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.reflect.Method;
import java.util.HashMap;
/* loaded from: classes4.dex */
public class iq4 {
    public static String a(long j) {
        if (j < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            return String.valueOf(j) + "B";
        }
        long j2 = j / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        if (j2 < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            return String.valueOf(j2) + "KB";
        }
        long j3 = j2 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        if (j3 < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            long j4 = j3 * 100;
            return String.valueOf(j4 / 100) + "." + String.valueOf(j4 % 100) + "MB";
        }
        long j5 = (j3 * 100) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        return String.valueOf(j5 / 100) + "." + String.valueOf(j5 % 100) + "GB";
    }

    public static HashMap b(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return c(context);
        }
        return d(context);
    }

    public static HashMap c(Context context) {
        HashMap hashMap;
        String memoryStat;
        String memoryStat2;
        String memoryStat3;
        String memoryStat4;
        String memoryStat5;
        String memoryStat6;
        String memoryStat7;
        HashMap hashMap2 = new HashMap();
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            hashMap2.put("mem_totalPss", Integer.valueOf(memoryInfo.getTotalPss()));
            if (Build.VERSION.SDK_INT >= 23) {
                memoryStat = memoryInfo.getMemoryStat("summary.java-heap");
                hashMap2.put("mem_javaHeap", Integer.valueOf(Integer.parseInt(memoryStat)));
                memoryStat2 = memoryInfo.getMemoryStat("summary.native-heap");
                hashMap2.put("mem_nativeHeap", Integer.valueOf(Integer.parseInt(memoryStat2)));
                memoryStat3 = memoryInfo.getMemoryStat("summary.code");
                hashMap2.put("mem_code", Integer.valueOf(Integer.parseInt(memoryStat3)));
                memoryStat4 = memoryInfo.getMemoryStat("summary.stack");
                hashMap2.put("mem_stack", Integer.valueOf(Integer.parseInt(memoryStat4)));
                memoryStat5 = memoryInfo.getMemoryStat("summary.graphics");
                hashMap2.put("mem_graphics", Integer.valueOf(Integer.parseInt(memoryStat5)));
                memoryStat6 = memoryInfo.getMemoryStat("summary.private-other");
                hashMap2.put("mem_privateOther", Integer.valueOf(Integer.parseInt(memoryStat6)));
                memoryStat7 = memoryInfo.getMemoryStat("summary.system");
                hashMap2.put("mem_system", Integer.valueOf(Integer.parseInt(memoryStat7)));
                hashMap = hashMap2;
            } else {
                int intValue = ((Integer) qe6.a(Debug.MemoryInfo.class, "dalvikPrivateDirty", memoryInfo)).intValue();
                Integer num = (Integer) qe6.a(Debug.MemoryInfo.class, "nativePrivateDirty", memoryInfo);
                int intValue2 = num.intValue();
                int intValue3 = ((Integer) qe6.a(Debug.MemoryInfo.class, "otherPrivateDirty", memoryInfo)).intValue();
                int intValue4 = ((Integer) qe6.a(Debug.MemoryInfo.class, "dalvikPrivateClean", memoryInfo)).intValue();
                int intValue5 = ((Integer) qe6.a(Debug.MemoryInfo.class, "nativePrivateClean", memoryInfo)).intValue();
                int intValue6 = ((Integer) qe6.a(Debug.MemoryInfo.class, "otherPrivateClean", memoryInfo)).intValue();
                Class cls = Integer.TYPE;
                Method c = qe6.c(memoryInfo, "getOtherPrivateClean", cls);
                Method c2 = qe6.c(memoryInfo, "getOtherPrivateDirty", cls);
                int intValue7 = ((Integer) c2.invoke(memoryInfo, 12)).intValue() + intValue + ((Integer) c.invoke(memoryInfo, 12)).intValue();
                hashMap2.put("mem_javaHeap", Integer.valueOf(intValue7));
                hashMap2.put("mem_nativeHeap", num);
                int intValue8 = ((Integer) c.invoke(memoryInfo, 6)).intValue();
                int intValue9 = ((Integer) c2.invoke(memoryInfo, 6)).intValue();
                int intValue10 = ((Integer) c.invoke(memoryInfo, 7)).intValue();
                int intValue11 = ((Integer) c2.invoke(memoryInfo, 7)).intValue();
                int intValue12 = ((Integer) c.invoke(memoryInfo, 8)).intValue();
                int intValue13 = ((Integer) c2.invoke(memoryInfo, 8)).intValue();
                int intValue14 = ((Integer) c.invoke(memoryInfo, 9)).intValue();
                int intValue15 = ((Integer) c2.invoke(memoryInfo, 9)).intValue();
                int intValue16 = ((Integer) c.invoke(memoryInfo, 10)).intValue();
                try {
                    int intValue17 = ((Integer) c2.invoke(memoryInfo, 10)).intValue();
                    int intValue18 = intValue8 + intValue9 + intValue10 + intValue11 + intValue12 + intValue13 + intValue14 + intValue15 + intValue16 + intValue17 + ((Integer) c.invoke(memoryInfo, 11)).intValue() + ((Integer) c2.invoke(memoryInfo, 11)).intValue();
                    hashMap = hashMap2;
                    try {
                        hashMap.put("mem_code", Integer.valueOf(intValue18));
                        Integer num2 = (Integer) c2.invoke(memoryInfo, 1);
                        int intValue19 = num2.intValue();
                        hashMap.put("mem_stack", num2);
                        int intValue20 = ((Integer) c.invoke(memoryInfo, 4)).intValue();
                        int intValue21 = ((Integer) c2.invoke(memoryInfo, 4)).intValue();
                        int intValue22 = ((Integer) c.invoke(memoryInfo, 17)).intValue();
                        int intValue23 = intValue20 + intValue21 + intValue22 + ((Integer) c2.invoke(memoryInfo, 17)).intValue() + ((Integer) c.invoke(memoryInfo, 18)).intValue() + ((Integer) c2.invoke(memoryInfo, 18)).intValue();
                        hashMap.put("mem_graphics", Integer.valueOf(intValue23));
                        int i = intValue4 + intValue5 + intValue6;
                        int i2 = intValue + intValue2 + intValue3;
                        hashMap2 = "mem_privateOther";
                        hashMap.put(hashMap2, Integer.valueOf((i + i2) - ((((intValue7 + intValue2) + intValue18) + intValue19) + intValue23)));
                        hashMap.put("mem_system", Integer.valueOf((memoryInfo.getTotalPss() - i) - i2));
                    } catch (Throwable th) {
                        th = th;
                        hj4.b("Memory_TAG", " get proc running mem e = " + th.toString(), new Object[0]);
                        return hashMap;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    hashMap = hashMap2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            hashMap = hashMap2;
        }
        return hashMap;
    }

    public static HashMap d(Context context) {
        HashMap hashMap;
        String memoryStat;
        String memoryStat2;
        String memoryStat3;
        String memoryStat4;
        String memoryStat5;
        String memoryStat6;
        String memoryStat7;
        HashMap hashMap2 = new HashMap();
        try {
            Debug.MemoryInfo memoryInfo = ((ActivityManager) context.getSystemService("activity")).getProcessMemoryInfo(new int[]{Process.myPid()})[0];
            hashMap2.put("mem_totalPss", Integer.valueOf(memoryInfo.getTotalPss()));
            if (Build.VERSION.SDK_INT >= 23) {
                memoryStat = memoryInfo.getMemoryStat("summary.java-heap");
                hashMap2.put("mem_javaHeap", Integer.valueOf(Integer.parseInt(memoryStat)));
                memoryStat2 = memoryInfo.getMemoryStat("summary.native-heap");
                hashMap2.put("mem_nativeHeap", Integer.valueOf(Integer.parseInt(memoryStat2)));
                memoryStat3 = memoryInfo.getMemoryStat("summary.code");
                hashMap2.put("mem_code", Integer.valueOf(Integer.parseInt(memoryStat3)));
                memoryStat4 = memoryInfo.getMemoryStat("summary.stack");
                hashMap2.put("mem_stack", Integer.valueOf(Integer.parseInt(memoryStat4)));
                memoryStat5 = memoryInfo.getMemoryStat("summary.graphics");
                hashMap2.put("mem_graphics", Integer.valueOf(Integer.parseInt(memoryStat5)));
                memoryStat6 = memoryInfo.getMemoryStat("summary.private-other");
                hashMap2.put("mem_privateOther", Integer.valueOf(Integer.parseInt(memoryStat6)));
                memoryStat7 = memoryInfo.getMemoryStat("summary.system");
                hashMap2.put("mem_system", Integer.valueOf(Integer.parseInt(memoryStat7)));
                hashMap = hashMap2;
            } else {
                int intValue = ((Integer) qe6.a(Debug.MemoryInfo.class, "dalvikPrivateDirty", memoryInfo)).intValue();
                Integer num = (Integer) qe6.a(Debug.MemoryInfo.class, "nativePrivateDirty", memoryInfo);
                int intValue2 = num.intValue();
                int intValue3 = ((Integer) qe6.a(Debug.MemoryInfo.class, "otherPrivateDirty", memoryInfo)).intValue();
                int intValue4 = ((Integer) qe6.a(Debug.MemoryInfo.class, "dalvikPrivateClean", memoryInfo)).intValue();
                int intValue5 = ((Integer) qe6.a(Debug.MemoryInfo.class, "nativePrivateClean", memoryInfo)).intValue();
                int intValue6 = ((Integer) qe6.a(Debug.MemoryInfo.class, "otherPrivateClean", memoryInfo)).intValue();
                Class cls = Integer.TYPE;
                Method c = qe6.c(memoryInfo, "getOtherPrivateClean", cls);
                Method c2 = qe6.c(memoryInfo, "getOtherPrivateDirty", cls);
                int intValue7 = ((Integer) c2.invoke(memoryInfo, 12)).intValue() + intValue + ((Integer) c.invoke(memoryInfo, 12)).intValue();
                hashMap2.put("mem_javaHeap", Integer.valueOf(intValue7));
                hashMap2.put("mem_nativeHeap", num);
                int intValue8 = ((Integer) c.invoke(memoryInfo, 6)).intValue();
                int intValue9 = ((Integer) c2.invoke(memoryInfo, 6)).intValue();
                int intValue10 = ((Integer) c.invoke(memoryInfo, 7)).intValue();
                int intValue11 = ((Integer) c2.invoke(memoryInfo, 7)).intValue();
                int intValue12 = ((Integer) c.invoke(memoryInfo, 8)).intValue();
                int intValue13 = ((Integer) c2.invoke(memoryInfo, 8)).intValue();
                int intValue14 = ((Integer) c.invoke(memoryInfo, 9)).intValue();
                int intValue15 = ((Integer) c2.invoke(memoryInfo, 9)).intValue();
                int intValue16 = ((Integer) c.invoke(memoryInfo, 10)).intValue();
                try {
                    int intValue17 = ((Integer) c2.invoke(memoryInfo, 10)).intValue();
                    int intValue18 = intValue8 + intValue9 + intValue10 + intValue11 + intValue12 + intValue13 + intValue14 + intValue15 + intValue16 + intValue17 + ((Integer) c.invoke(memoryInfo, 11)).intValue() + ((Integer) c2.invoke(memoryInfo, 11)).intValue();
                    hashMap = hashMap2;
                    try {
                        hashMap.put("mem_code", Integer.valueOf(intValue18));
                        Integer num2 = (Integer) c2.invoke(memoryInfo, 1);
                        int intValue19 = num2.intValue();
                        hashMap.put("mem_stack", num2);
                        int intValue20 = ((Integer) c.invoke(memoryInfo, 4)).intValue();
                        int intValue21 = ((Integer) c2.invoke(memoryInfo, 4)).intValue();
                        int intValue22 = ((Integer) c.invoke(memoryInfo, 17)).intValue();
                        int intValue23 = intValue20 + intValue21 + intValue22 + ((Integer) c2.invoke(memoryInfo, 17)).intValue() + ((Integer) c.invoke(memoryInfo, 18)).intValue() + ((Integer) c2.invoke(memoryInfo, 18)).intValue();
                        hashMap.put("mem_graphics", Integer.valueOf(intValue23));
                        int i = intValue4 + intValue5 + intValue6;
                        int i2 = intValue + intValue2 + intValue3;
                        hashMap2 = "mem_privateOther";
                        hashMap.put(hashMap2, Integer.valueOf((i + i2) - ((((intValue7 + intValue2) + intValue18) + intValue19) + intValue23)));
                        hashMap.put("mem_system", Integer.valueOf((memoryInfo.getTotalPss() - i) - i2));
                    } catch (Throwable th) {
                        th = th;
                        hj4.b("Memory_TAG", " get proc running mem e = " + th.toString(), new Object[0]);
                        return hashMap;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    hashMap = hashMap2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            hashMap = hashMap2;
        }
        return hashMap;
    }
}
