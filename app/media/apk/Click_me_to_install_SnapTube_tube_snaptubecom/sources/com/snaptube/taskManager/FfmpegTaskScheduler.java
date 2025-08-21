package com.snaptube.taskManager;

import android.content.Context;
import com.dayuwuxian.em.api.proto.PluginInfo;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.plugin.PluginId;
import com.snaptube.plugin.PluginInstallationStatus;
import com.snaptube.plugin.PluginStatus;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import o.di2;
import o.f15;
import o.mc2;
import o.pu6;
import o.qc2;
import o.r68;
import o.tc2;
import o.vv7;
import o.w3;
import o.w30;
import o.z35;
/* loaded from: classes4.dex */
public class FfmpegTaskScheduler {
    public static final String h = "FfmpegTaskScheduler";
    public static volatile FfmpegTaskScheduler i;
    public static final AtomicInteger j = new AtomicInteger(0);
    public static volatile int k = -1;
    public final Context a = PhoenixApplication.y();
    public final AtomicLong b = new AtomicLong(1);
    public final Object c = new Object();
    public final LinkedHashMap d = new LinkedHashMap();
    public final LinkedHashMap e = new LinkedHashMap();
    public final w30 f = new qc2();
    public e g;

    /* loaded from: classes4.dex */
    public enum Status {
        PENDING,
        WAITING_FOR_CODEC_PLUGIN,
        RUNNING,
        SUCCESS,
        FAILED,
        CANCELED,
        WARNING,
        PAUSE
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes4.dex */
    public @interface TaskType {
        public static final int FFMPEG_TASK_COMBINE_IMAGES = 5;
        public static final int FFMPEG_TASK_COMBINE_TS = 6;
        public static final int FFMPEG_TASK_COMBIN_HD = 3;
        public static final int FFMPEG_TASK_EXTRACT_MP3 = 2;
        public static final int FFMPEG_TASK_M4A_MP3 = 4;
        public static final int FFMPEG_TASK_MUXES_WEBM = 1;
        public static final int FFMPEG_TASK_TRANS_MP3 = 0;
    }

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(PluginInstallationStatus pluginInstallationStatus) {
            PluginId b = pluginInstallationStatus.b();
            PluginId pluginId = PluginId.FFMPEG;
            if (b == pluginId) {
                int i = c.b[pluginInstallationStatus.c().ordinal()];
                if (i == 1 || i == 2 || i == 3) {
                    if (pluginId.isSupported()) {
                        FfmpegTaskScheduler.this.G();
                        return;
                    }
                    FfmpegTaskScheduler ffmpegTaskScheduler = FfmpegTaskScheduler.this;
                    ffmpegTaskScheduler.C("plugin status: " + pluginInstallationStatus.c() + " detail: " + pluginInstallationStatus.a());
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements mc2 {
        public final /* synthetic */ d a;
        public final /* synthetic */ long b;

        public b(d dVar, long j) {
            this.a = dVar;
            this.b = j;
        }

        @Override // o.mc2
        public void a(int i) {
            f fVar = this.a.h;
            if (fVar != null) {
                fVar.a(i);
            }
        }

        @Override // o.mc2
        public void b(String str, String str2) {
            String str3 = FfmpegTaskScheduler.h;
            ProductionEnv.d(str3, "onFinish( " + str2 + " )");
            FfmpegTaskScheduler.F();
            FfmpegTaskScheduler.this.B(this.b);
            if (this.a.h != null) {
                long currentTimeMillis = System.currentTimeMillis();
                d dVar = this.a;
                tc2.d(dVar.h.b(), str, currentTimeMillis - dVar.j, "ffmpeg_finish", str2, f());
            }
        }

        @Override // o.mc2
        public void c(String str, String str2) {
            String str3 = FfmpegTaskScheduler.h;
            ProductionEnv.d(str3, "onSuccess() " + str2);
            FfmpegTaskScheduler.F();
            if (this.a.h != null) {
                long currentTimeMillis = System.currentTimeMillis();
                d dVar = this.a;
                long j = currentTimeMillis - dVar.j;
                dVar.h.c(Status.SUCCESS, str2);
                tc2.d(this.a.h.b(), str, j, "ffmpeg_succ", str2, f());
            }
        }

        @Override // o.mc2
        public void d(String str, String str2) {
            String str3 = FfmpegTaskScheduler.h;
            ProductionEnv.d(str3, "onFailure() " + str2);
            FfmpegTaskScheduler.F();
            if (this.a.h != null) {
                long currentTimeMillis = System.currentTimeMillis();
                d dVar = this.a;
                long j = currentTimeMillis - dVar.j;
                String i = FfmpegTaskScheduler.this.i(dVar, str2);
                f fVar = this.a.h;
                Status status = Status.FAILED;
                fVar.c(status, "ffmpeg execute onFailure:" + i);
                tc2.d(this.a.h.b(), str, j, "ffmpeg_fail", i, f());
            }
        }

        @Override // o.mc2
        public void e(String str, String str2, w30.a aVar) {
            String str3 = FfmpegTaskScheduler.h;
            ProductionEnv.d(str3, "onStart( " + str2 + " )");
            FfmpegTaskScheduler.A();
            this.a.j = System.currentTimeMillis();
            f fVar = this.a.h;
            if (fVar != null) {
                tc2.c(fVar.b(), str, 0L, "ffmpeg_start", str2);
            }
            this.a.m = aVar;
        }

        public final long f() {
            d dVar = this.a;
            if (dVar != null && dVar.e != null) {
                File file = new File(this.a.e);
                if (file.exists()) {
                    return file.length();
                }
                return 0L;
            }
            return 0L;
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[PluginInstallationStatus.Status.values().length];
            b = iArr;
            try {
                iArr[PluginInstallationStatus.Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[PluginInstallationStatus.Status.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[PluginInstallationStatus.Status.CANCELED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[PluginInstallationStatus.Status.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[PluginInstallationStatus.Status.INSTALLING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[PluginStatus.values().length];
            a = iArr2;
            try {
                iArr2[PluginStatus.UNSUPPORTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[PluginStatus.NOT_INSTALLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[PluginStatus.NEED_UPGRADE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[PluginStatus.INSTALLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class d {
        public final long a;
        public final int b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;
        public final int g;
        public final f h;
        public boolean i;
        public long j;
        public int k;
        public long l;
        public w30.a m;

        /* loaded from: classes4.dex */
        public static final class a {
            public long a;
            public int b;
            public String c = "";
            public String d = "";
            public String e = "";
            public String f = "";
            public int g = 0;
            public f h = null;
            public boolean i = false;
            public long j = 0;

            public a(long j, int i) {
                this.a = j;
                this.b = i;
            }

            public a k(int i) {
                this.g = i;
                return this;
            }

            public d l() {
                return new d(this);
            }

            public a m(long j) {
                this.j = j;
                return this;
            }

            public a n(String str) {
                this.d = str;
                return this;
            }

            public a o(String str) {
                this.f = str;
                return this;
            }

            public a p(String str) {
                this.c = str;
                return this;
            }

            public a q(f fVar) {
                this.h = fVar;
                return this;
            }

            public a r(String str) {
                this.e = str;
                return this;
            }
        }

        public d(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
            this.l = aVar.j;
        }
    }

    /* loaded from: classes4.dex */
    public interface e {
        void a();
    }

    /* loaded from: classes4.dex */
    public interface f {
        void a(int i);

        TaskInfo b();

        void c(Status status, String str);
    }

    public FfmpegTaskScheduler() {
        int z = z();
        if (z >= Config.r2()) {
            tc2.b("webm_crash", "ffmpeg_crash_count", "webm crash count: " + z);
        }
        I();
    }

    public static void A() {
        synchronized (FfmpegTaskScheduler.class) {
            k++;
        }
        Config.H6(k);
    }

    public static void F() {
        synchronized (FfmpegTaskScheduler.class) {
            k = 0;
        }
        Config.H6(0);
    }

    public static long j(String str, long j2) {
        long y;
        String parent = new File(str).getParent();
        if (di2.Q(PhoenixApplication.y(), parent)) {
            y = vv7.o();
        } else {
            y = di2.y(parent);
        }
        if (y <= 0) {
            return 0L;
        }
        return (y - j2) - 20971520;
    }

    public static long k(String str, String str2) {
        return j(str2, new File(str).length());
    }

    public static long l(String str, String str2, String str3) {
        File[] listFiles;
        File parentFile = new File(str2).getParentFile();
        long j2 = 0;
        if (parentFile != null && parentFile.isDirectory() && (listFiles = parentFile.listFiles()) != null) {
            for (File file : listFiles) {
                j2 += file.length();
            }
        }
        return j(str3, j2);
    }

    public static long m(String str, String str2, String str3) {
        return j(str3, new File(str).length() + new File(str2).length());
    }

    public static FfmpegTaskScheduler y() {
        if (i == null) {
            synchronized (FfmpegTaskScheduler.class) {
                try {
                    if (i == null) {
                        i = new FfmpegTaskScheduler();
                    }
                } finally {
                }
            }
        }
        return i;
    }

    public static int z() {
        if (k == -1) {
            synchronized (FfmpegTaskScheduler.class) {
                try {
                    if (k == -1) {
                        k = Config.q2();
                    }
                } finally {
                }
            }
        }
        return k;
    }

    public final void B(long j2) {
        synchronized (this.c) {
            try {
                d dVar = (d) this.e.remove(Long.valueOf(j2));
                if (dVar != null) {
                    dVar.m = null;
                }
                G();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void C(String str) {
        String str2;
        synchronized (this.c) {
            try {
                for (Map.Entry entry : this.d.entrySet()) {
                    if (((d) entry.getValue()).h != null) {
                        f fVar = ((d) entry.getValue()).h;
                        Status status = Status.FAILED;
                        StringBuilder sb = new StringBuilder();
                        if (str != null) {
                            str2 = str;
                        } else {
                            str2 = "";
                        }
                        sb.append(str2);
                        sb.append(" install plugin failed");
                        fVar.c(status, sb.toString());
                    }
                }
                this.d.clear();
                G();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void D() {
        synchronized (this.c) {
            try {
                for (Map.Entry entry : this.d.entrySet()) {
                    if (((d) entry.getValue()).h != null) {
                        ((d) entry.getValue()).h.c(Status.WAITING_FOR_CODEC_PLUGIN, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void E() {
        f15.a();
        o();
    }

    public final void G() {
        TaskInfo taskInfo;
        String str;
        long j2;
        if (!PluginId.FFMPEG.isSupported()) {
            return;
        }
        synchronized (this.c) {
            try {
                if (this.e.size() < this.f.h() && this.d.size() > 0) {
                    Long l = (Long) this.d.keySet().iterator().next();
                    d dVar = (d) this.d.remove(l);
                    f fVar = dVar.h;
                    String str2 = null;
                    if (fVar != null) {
                        taskInfo = fVar.b();
                    } else {
                        taskInfo = null;
                    }
                    if (taskInfo != null) {
                        if (Config.X3()) {
                            int i2 = dVar.b;
                            if (i2 == 1) {
                                j2 = m(dVar.c, dVar.d, dVar.e);
                                str = "jni_webm";
                            } else if (i2 == 0) {
                                j2 = k(dVar.f, dVar.e);
                                str = "jni_mp3";
                            } else if (i2 == 2) {
                                j2 = k(dVar.f, dVar.e);
                                str = "process_extract_mp3";
                            } else if (i2 == 3) {
                                j2 = m(dVar.c, dVar.d, dVar.e);
                                str = "process_combine_hd";
                            } else if (i2 == 4) {
                                j2 = k(dVar.f, dVar.e);
                                str = "process_m4a_mp3";
                            } else if (i2 == 5) {
                                j2 = l(dVar.f, dVar.d, dVar.e);
                                str = "process_combine_images";
                            } else {
                                if (i2 == 6) {
                                    str2 = "process_combine_ts";
                                }
                                str = str2;
                                j2 = 0;
                            }
                            if (j2 < 0 && !TextUtils.isEmpty(str)) {
                                tc2.c(taskInfo, str, 0L, "ffmpeg_no_enough_space", "need space " + Math.abs(j2));
                                dVar.h.c(Status.WARNING, "");
                                G();
                                return;
                            }
                        }
                        H(dVar, l.longValue());
                    }
                }
            } finally {
            }
        }
    }

    public final void H(d dVar, long j2) {
        this.e.put(Long.valueOf(j2), dVar);
        dVar.h.c(Status.RUNNING, null);
        int i2 = dVar.b;
        if (i2 == 1) {
            this.f.f(dVar.c, dVar.d, dVar.e, p(dVar, j2));
        } else if (i2 == 0) {
            this.f.g(dVar.f, dVar.e, dVar.g, p(dVar, j2));
        } else if (i2 == 3) {
            this.f.a(dVar.c, dVar.d, dVar.e, p(dVar, j2));
        } else if (i2 == 4) {
            this.f.e(dVar.f, dVar.e, dVar.g, p(dVar, j2));
        } else if (i2 == 5) {
            this.f.b(dVar.f, dVar.d, dVar.e, dVar.l, p(dVar, j2));
        } else if (i2 == 6) {
            this.f.c(dVar.f, dVar.e, p(dVar, j2));
        } else {
            this.f.d(dVar.f, dVar.e, p(dVar, j2));
        }
    }

    public final void I() {
        PhoenixApplication.H().y().a().x0(pu6.a()).r0(new a());
    }

    public void h(e eVar) {
        this.g = eVar;
    }

    public final String i(d dVar, String str) {
        long y;
        long length;
        String str2;
        int i2 = dVar.b;
        if (i2 != 0 && i2 != 4) {
            if (i2 != 1 && i2 != 3) {
                y = di2.y(dVar.f);
                length = new File(dVar.f).length();
            } else {
                y = di2.y(dVar.d);
                length = new File(dVar.d).length() + new File(dVar.c).length();
            }
        } else {
            y = di2.y(dVar.f);
            length = new File(dVar.f).length();
        }
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(" available space：");
        sb.append(y);
        sb.append(" need space: ");
        sb.append(length);
        sb.append(" isFull: ");
        if (y <= length) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        sb.append(str2);
        sb.append(";");
        r68.b(sb, new File(dVar.f), new File(dVar.e));
        return sb.toString();
    }

    public void n(long j2) {
        f fVar;
        synchronized (this.c) {
            try {
                d dVar = (d) this.e.remove(Long.valueOf(j2));
                String str = "";
                if (dVar != null) {
                    dVar.i = true;
                    str = String.valueOf(dVar.k);
                    w30.a aVar = dVar.m;
                    if (aVar != null) {
                        aVar.a();
                    }
                    G();
                } else {
                    dVar = (d) this.d.remove(Long.valueOf(j2));
                }
                if (dVar != null && (fVar = dVar.h) != null) {
                    fVar.c(Status.CANCELED, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void o() {
        try {
            com.snaptube.plugin.a H = PhoenixApplication.H();
            PluginId pluginId = PluginId.FFMPEG;
            int i2 = c.a[H.z(pluginId).ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                if (!H.n(this.a)) {
                    if (z35.G(this.a) && H.t()) {
                        H.n(this.a);
                    } else if (z35.A(this.a) && Config.W3()) {
                        H.P(this.a);
                    }
                }
                D();
                if (H.z(pluginId) == PluginStatus.UNSUPPORTED) {
                    PluginInfo v = H.v(pluginId);
                    StringBuilder sb = new StringBuilder();
                    sb.append("unsupported");
                    if (v != null) {
                        sb.append("pluginInfo Supported " + v.supported);
                    } else {
                        sb.append("pluginInfo == null");
                    }
                    C(sb.toString());
                }
            }
        } finally {
        }
    }

    public final mc2 p(d dVar, long j2) {
        return new b(dVar, j2);
    }

    public long q(String str, String str2, int i2, f fVar) {
        e eVar = this.g;
        if (eVar != null) {
            eVar.a();
        }
        long incrementAndGet = this.b.incrementAndGet();
        synchronized (this.c) {
            try {
                this.d.put(Long.valueOf(incrementAndGet), new d.a(incrementAndGet, 0).o(str).r(str2).k(i2).q(fVar).l());
                if (fVar != null) {
                    fVar.c(Status.PENDING, null);
                }
                o();
                G();
            } catch (Throwable th) {
                throw th;
            }
        }
        return incrementAndGet;
    }

    public long r(String str, String str2, f fVar) {
        long incrementAndGet = this.b.incrementAndGet();
        synchronized (this.c) {
            try {
                this.d.put(Long.valueOf(incrementAndGet), new d.a(incrementAndGet, 2).o(str).r(str2).q(fVar).l());
                if (fVar != null) {
                    fVar.c(Status.PENDING, null);
                }
                o();
                G();
            } catch (Throwable th) {
                throw th;
            }
        }
        return incrementAndGet;
    }

    public long s(String str, String str2, String str3, f fVar) {
        long incrementAndGet = this.b.incrementAndGet();
        synchronized (this.c) {
            try {
                this.d.put(Long.valueOf(incrementAndGet), new d.a(incrementAndGet, 1).p(str).n(str2).r(str3).q(fVar).l());
                if (fVar != null) {
                    fVar.c(Status.PENDING, null);
                }
                o();
                G();
            } catch (Throwable th) {
                throw th;
            }
        }
        return incrementAndGet;
    }

    public long t(String str, String str2, String str3, f fVar) {
        long incrementAndGet = this.b.incrementAndGet();
        synchronized (this.c) {
            try {
                this.d.put(Long.valueOf(incrementAndGet), new d.a(incrementAndGet, 3).p(str).n(str2).r(str3).q(fVar).l());
                if (fVar != null) {
                    fVar.c(Status.PENDING, null);
                }
                o();
                G();
            } catch (Throwable th) {
                throw th;
            }
        }
        return incrementAndGet;
    }

    public long u(String str, String str2, String str3, long j2, f fVar) {
        long incrementAndGet = this.b.incrementAndGet();
        synchronized (this.c) {
            try {
                this.d.put(Long.valueOf(incrementAndGet), new d.a(incrementAndGet, 5).o(str).n(str2).m(j2).r(str3).q(fVar).l());
                if (fVar != null) {
                    fVar.c(Status.PENDING, null);
                }
                o();
                G();
            } catch (Throwable th) {
                throw th;
            }
        }
        return incrementAndGet;
    }

    public long v(String str, String str2, f fVar) {
        long incrementAndGet = this.b.incrementAndGet();
        synchronized (this.c) {
            try {
                this.d.put(Long.valueOf(incrementAndGet), new d.a(incrementAndGet, 6).o(str).r(str2).q(fVar).l());
                if (fVar != null) {
                    fVar.c(Status.PENDING, null);
                }
                o();
                G();
            } catch (Throwable th) {
                throw th;
            }
        }
        return incrementAndGet;
    }

    public long w(String str, String str2, int i2, f fVar) {
        long incrementAndGet = this.b.incrementAndGet();
        synchronized (this.c) {
            try {
                this.d.put(Long.valueOf(incrementAndGet), new d.a(incrementAndGet, 4).o(str).r(str2).k(i2).q(fVar).l());
                if (fVar != null) {
                    fVar.c(Status.PENDING, null);
                }
                o();
                G();
            } catch (Throwable th) {
                throw th;
            }
        }
        return incrementAndGet;
    }

    public int x() {
        int size;
        if (Config.t3()) {
            return 0;
        }
        synchronized (this.c) {
            size = this.d.size() + this.e.size();
        }
        return size;
    }
}
