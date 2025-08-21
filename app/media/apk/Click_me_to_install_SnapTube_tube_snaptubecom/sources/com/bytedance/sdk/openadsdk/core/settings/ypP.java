package com.bytedance.sdk.openadsdk.core.settings;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.settings.oA;
import com.bytedance.sdk.openadsdk.utils.MP;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public abstract class ypP implements oA {
    private EW AJB;
    private final String oIF;
    private final ConcurrentHashMap<String, Object> lc = new ConcurrentHashMap<>();
    private final Object Zd = new Object();
    private final Object oA = new Object();
    private final CountDownLatch bTk = new CountDownLatch(1);
    private Properties dZO = new Properties();
    private volatile boolean seu = false;

    /* loaded from: classes.dex */
    public interface EW {
        void EW();

        void NP();
    }

    public ypP(String str, EW ew) {
        this.oIF = str;
        this.AJB = ew;
        MP.EW(new com.bytedance.sdk.component.dZO.dZO("SetL_".concat(String.valueOf(str))) { // from class: com.bytedance.sdk.openadsdk.core.settings.ypP.1
            @Override // java.lang.Runnable
            public void run() {
                ypP.this.EW(false);
            }
        });
    }

    private File bTk() {
        return new File(PS.EW().getFilesDir(), this.oIF);
    }

    private void oA() {
        int i;
        if (!this.seu) {
            try {
                SystemClock.elapsedRealtime();
                if (MP.oA()) {
                    i = 4;
                } else {
                    i = 8;
                }
                this.bTk.await(i, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                com.bytedance.sdk.component.utils.ypP.EW("SdkSettings.Prop", "awaitLoadedLocked: ", e);
            }
        }
    }

    public void Zd() {
        EW ew = this.AJB;
        if (ew != null) {
            ew.NP();
        }
    }

    public void lc() {
        File bTk = bTk();
        if (bTk.exists()) {
            bTk.delete();
        }
    }

    public String EW(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        oA();
        return this.dZO.getProperty(str, str2);
    }

    public boolean NP() {
        return this.seu;
    }

    public int EW(String str, int i) {
        if (str != null && !str.isEmpty()) {
            oA();
            try {
                return Integer.parseInt(this.dZO.getProperty(str, String.valueOf(i)));
            } catch (NumberFormatException e) {
                com.bytedance.sdk.component.utils.ypP.EW("SdkSettings.Prop", "", e);
            }
        }
        return i;
    }

    public long EW(String str, long j) {
        if (str != null && !str.isEmpty()) {
            oA();
            try {
                return Long.parseLong(this.dZO.getProperty(str, String.valueOf(j)));
            } catch (NumberFormatException e) {
                com.bytedance.sdk.component.utils.ypP.EW("SdkSettings.Prop", "", e);
            }
        }
        return j;
    }

    public float EW(String str, float f) {
        if (str != null && !str.isEmpty()) {
            oA();
            try {
                return Float.parseFloat(this.dZO.getProperty(str, String.valueOf(f)));
            } catch (NumberFormatException e) {
                com.bytedance.sdk.component.utils.ypP.EW("SdkSettings.Prop", "", e);
            }
        }
        return f;
    }

    /* loaded from: classes.dex */
    public class NP implements oA.EW {
        private final Map<String, Object> NP = new HashMap();
        private final Object lc = new Object();

        public NP() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.oA.EW
        public void EW() {
            Object obj;
            Properties properties = new Properties();
            synchronized (this.lc) {
                try {
                    properties.putAll(ypP.this.dZO);
                    boolean z = false;
                    for (Map.Entry<String, Object> entry : this.NP.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != this && value != null) {
                            if (properties.containsKey(key) && (obj = properties.get(key)) != null && obj.equals(value)) {
                            }
                            properties.put(key, String.valueOf(value));
                            z = true;
                        }
                        if (properties.containsKey(key)) {
                            properties.remove(key);
                            z = true;
                        }
                    }
                    this.NP.clear();
                    if (z) {
                        ypP.this.EW(properties);
                        ypP.this.dZO = properties;
                        ypP.this.lc.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.oA.EW
        public oA.EW EW(String str, String str2) {
            synchronized (this.lc) {
                this.NP.put(str, str2);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.oA.EW
        public oA.EW EW(String str, int i) {
            synchronized (this.lc) {
                this.NP.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.oA.EW
        public oA.EW EW(String str, long j) {
            synchronized (this.lc) {
                this.NP.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.oA.EW
        public oA.EW EW(String str) {
            synchronized (this.lc) {
                this.NP.put(str, this);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.oA.EW
        public oA.EW EW(String str, float f) {
            synchronized (this.lc) {
                this.NP.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.oA.EW
        public oA.EW EW(String str, boolean z) {
            synchronized (this.lc) {
                this.NP.put(str, Boolean.valueOf(z));
            }
            return this;
        }
    }

    public boolean EW(String str, boolean z) {
        if (str != null && !str.isEmpty()) {
            oA();
            try {
                return Boolean.parseBoolean(this.dZO.getProperty(str, String.valueOf(z)));
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("SdkSettings.Prop", "", e);
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00fc A[Catch: all -> 0x000b, TryCatch #6 {all -> 0x000b, blocks: (B:4:0x0003, B:7:0x0009, B:11:0x000e, B:13:0x0019, B:22:0x0049, B:23:0x004e, B:63:0x00f8, B:65:0x00fc, B:67:0x0100, B:68:0x0103, B:69:0x010a, B:29:0x005f, B:30:0x0062, B:39:0x0075, B:40:0x0078, B:45:0x0086, B:47:0x0090, B:49:0x009a, B:51:0x00af, B:52:0x00bf, B:54:0x00c5, B:56:0x00d7, B:59:0x00df, B:61:0x00ea, B:62:0x00ed, B:27:0x0056, B:34:0x0067), top: B:75:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(boolean r9) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.ypP.EW(boolean):void");
    }

    public oA.EW EW() {
        return new NP();
    }

    public <T> T EW(String str, T t, oA.NP<T> np) {
        T NP2;
        if (str != null && !str.isEmpty()) {
            if (this.lc.containsKey(str)) {
                try {
                    return (T) this.lc.get(str);
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.EW("SdkSettings.Prop", "", e);
                    return t;
                }
            }
            oA();
            String property = this.dZO.getProperty(str, null);
            if (property != null && np != null && (NP2 = np.NP(property)) != null) {
                this.lc.put(str, NP2);
                return NP2;
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(Properties properties) {
        FileOutputStream fileOutputStream;
        synchronized (this.oA) {
            File bTk = bTk();
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(bTk);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                properties.store(fileOutputStream, (String) null);
                bTk.getAbsolutePath();
                com.bytedance.sdk.openadsdk.utils.AJB.EW(fileOutputStream);
            } catch (Exception e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                com.bytedance.sdk.component.utils.ypP.EW("SdkSettings.Prop", "saveToLocal: ", e);
                if (fileOutputStream2 != null) {
                    com.bytedance.sdk.openadsdk.utils.AJB.EW(fileOutputStream2);
                }
                dms.Ig();
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    com.bytedance.sdk.openadsdk.utils.AJB.EW(fileOutputStream2);
                }
                throw th;
            }
        }
        dms.Ig();
    }
}
