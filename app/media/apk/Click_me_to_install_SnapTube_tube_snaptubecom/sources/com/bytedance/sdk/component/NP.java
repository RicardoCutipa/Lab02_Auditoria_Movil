package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public class NP {
    private static boolean EW = false;
    @GuardedBy("TTPropHelper.class")
    private static ArrayMap<String, File> YB;
    private static EW dms;
    private static ArrayMap<File, NP> ypP;
    private final File AJB;
    private final Object NP;
    @GuardedBy("mLoadLock")
    private Properties Zd;
    @GuardedBy("mLoadLock")
    private int bTk;
    @GuardedBy("mWriteLock")
    private long dZO;
    private final Object lc;
    private volatile boolean oA;
    @GuardedBy("this")
    private long oIF;
    private final File seu;

    /* loaded from: classes.dex */
    public interface EW {
        ExecutorService getExecutorService();
    }

    /* renamed from: com.bytedance.sdk.component.NP$NP  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0103NP {
        final long EW;
        final Properties NP;
        @GuardedBy("mWritingToDiskLock")
        volatile boolean Zd;
        final CountDownLatch lc;
        boolean oA;

        public void EW(boolean z, boolean z2) {
            this.oA = z;
            this.Zd = z2;
            this.lc.countDown();
        }

        private C0103NP(long j, Properties properties) {
            this.lc = new CountDownLatch(1);
            this.Zd = false;
            this.oA = false;
            this.EW = j;
            this.NP = properties;
        }
    }

    private NP(File file) {
        Object obj = new Object();
        this.NP = obj;
        this.lc = new Object();
        this.Zd = new Properties();
        this.oA = false;
        this.bTk = 0;
        this.seu = file;
        this.AJB = EW(file);
        synchronized (obj) {
            this.oA = false;
        }
        EW ew = dms;
        if (ew != null && ew.getExecutorService() != null) {
            dms.getExecutorService().execute(new Runnable() { // from class: com.bytedance.sdk.component.NP.2
                @Override // java.lang.Runnable
                public void run() {
                    NP.this.EW();
                }
            });
        } else {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.NP.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    NP.this.EW();
                }
            }.start();
        }
    }

    public static /* synthetic */ long bTk(NP np) {
        long j = np.oIF;
        np.oIF = 1 + j;
        return j;
    }

    public static /* synthetic */ int oA(NP np) {
        int i = np.bTk;
        np.bTk = i + 1;
        return i;
    }

    public static /* synthetic */ int seu(NP np) {
        int i = np.bTk;
        np.bTk = i - 1;
        return i;
    }

    private void Zd() {
        while (!this.oA) {
            try {
                this.NP.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public lc NP() {
        return new lc();
    }

    /* loaded from: classes.dex */
    public class lc implements SharedPreferences.Editor {
        private final Object NP = new Object();
        @GuardedBy("mEditorLock")
        private final Map<String, Object> lc = new HashMap();
        @GuardedBy("mEditorLock")
        private boolean Zd = false;

        public lc() {
        }

        private C0103NP NP() {
            Properties properties;
            long j;
            Object obj;
            boolean z;
            synchronized (NP.this.NP) {
                try {
                    if (NP.this.bTk > 0) {
                        Properties properties2 = new Properties();
                        properties2.putAll(NP.this.Zd);
                        NP.this.Zd = properties2;
                    }
                    properties = NP.this.Zd;
                    NP.oA(NP.this);
                    synchronized (this.NP) {
                        boolean z2 = false;
                        if (this.Zd) {
                            if (!properties.isEmpty()) {
                                properties.clear();
                                z = true;
                            } else {
                                z = false;
                            }
                            this.Zd = false;
                            z2 = z;
                        }
                        for (Map.Entry<String, Object> entry : this.lc.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value != this && value != null) {
                                if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                                    properties.put(key, String.valueOf(value));
                                    z2 = true;
                                }
                            }
                            if (properties.containsKey(key)) {
                                properties.remove(key);
                                z2 = true;
                            }
                        }
                        this.lc.clear();
                        if (z2) {
                            NP.bTk(NP.this);
                        }
                        j = NP.this.oIF;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new C0103NP(j, properties);
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: EW */
        public lc putStringSet(String str, Set<String> set) {
            synchronized (this.NP) {
                this.lc.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            NP.this.EW(NP(), false);
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            long j;
            if (NP.EW) {
                j = System.currentTimeMillis();
            } else {
                j = 0;
            }
            C0103NP NP = NP();
            NP.this.EW(NP, true);
            try {
                NP.lc.await();
                if (NP.EW) {
                    Log.d("TTPropHelper", NP.this.seu.getName() + ":" + NP.EW + " committed after " + (System.currentTimeMillis() - j) + " ms");
                }
                return NP.Zd;
            } catch (InterruptedException unused) {
                if (NP.EW) {
                    Log.d("TTPropHelper", NP.this.seu.getName() + ":" + NP.EW + " committed after " + (System.currentTimeMillis() - j) + " ms");
                    return false;
                }
                return false;
            } catch (Throwable th) {
                if (NP.EW) {
                    Log.d("TTPropHelper", NP.this.seu.getName() + ":" + NP.EW + " committed after " + (System.currentTimeMillis() - j) + " ms");
                }
                throw th;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: EW */
        public lc putInt(String str, int i) {
            synchronized (this.NP) {
                this.lc.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: EW */
        public lc putLong(String str, long j) {
            synchronized (this.NP) {
                this.lc.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: EW */
        public lc putFloat(String str, float f) {
            synchronized (this.NP) {
                this.lc.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: EW */
        public lc putString(String str, String str2) {
            synchronized (this.NP) {
                this.lc.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: EW */
        public lc putBoolean(String str, boolean z) {
            synchronized (this.NP) {
                this.lc.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: EW */
        public lc remove(String str) {
            synchronized (this.NP) {
                this.lc.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: EW */
        public lc clear() {
            synchronized (this.NP) {
                this.Zd = true;
            }
            return this;
        }
    }

    public static void EW(@NotNull EW ew) {
        dms = ew;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:64:0x00fc
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.GuardedBy("mWriteLock")
    public void NP(com.bytedance.sdk.component.NP.C0103NP r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.NP.NP(com.bytedance.sdk.component.NP$NP, boolean):void");
    }

    @RequiresApi(api = 19)
    public static NP EW(@NotNull Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (NP.class) {
            try {
                if (YB == null) {
                    YB = new ArrayMap<>();
                }
                File file = YB.get(str);
                if (file == null) {
                    file = new File(context.getFilesDir(), str);
                    YB.put(str, file);
                }
                if (ypP == null) {
                    ypP = new ArrayMap<>();
                }
                NP np = ypP.get(file);
                if (np == null) {
                    NP np2 = new NP(file);
                    ypP.put(file, np2);
                    return np2;
                }
                return np;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static File EW(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a1 -> B:62:0x00bb). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW() {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.NP.EW():void");
    }

    public String EW(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.NP) {
            Zd();
            property = this.Zd.getProperty(str, str2);
        }
        return property;
    }

    public int EW(String str, int i) {
        int parseInt;
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        synchronized (this.NP) {
            try {
                try {
                    Zd();
                    parseInt = Integer.parseInt(this.Zd.getProperty(str, String.valueOf(i)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseInt;
    }

    public long EW(String str, long j) {
        long parseLong;
        if (TextUtils.isEmpty(str)) {
            return j;
        }
        synchronized (this.NP) {
            try {
                try {
                    Zd();
                    parseLong = Long.parseLong(this.Zd.getProperty(str, String.valueOf(j)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return j;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseLong;
    }

    public float EW(String str, float f) {
        float parseFloat;
        if (TextUtils.isEmpty(str)) {
            return f;
        }
        synchronized (this.NP) {
            try {
                try {
                    Zd();
                    parseFloat = Float.parseFloat(this.Zd.getProperty(str, String.valueOf(f)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseFloat;
    }

    public boolean EW(String str, boolean z) {
        boolean parseBoolean;
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        synchronized (this.NP) {
            try {
                try {
                    Zd();
                    parseBoolean = Boolean.parseBoolean(this.Zd.getProperty(str, String.valueOf(z)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseBoolean;
    }

    public boolean EW(String str) {
        boolean containsKey;
        synchronized (this.NP) {
            try {
                try {
                    Zd();
                    containsKey = this.Zd.containsKey(str);
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return containsKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final C0103NP c0103np, final boolean z) {
        boolean z2;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.NP.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (NP.this.lc) {
                    try {
                        NP.this.NP(c0103np, z);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                synchronized (NP.this.NP) {
                    NP.seu(NP.this);
                }
            }
        };
        if (z) {
            synchronized (this.NP) {
                z2 = this.bTk == 1;
            }
            if (z2) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.lc.EW(runnable, true ^ z);
    }
}
