package com.wandoujia.download.rpc;

import android.content.ContentValues;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.extractor.a;
import com.snaptube.util.ProductionEnv;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.twmacinta.util.MD5;
import com.twmacinta.util.MD5State;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.listener.NetworkStatusStub;
import com.wandoujia.download.model.DownloadUrlInfo;
import com.wandoujia.download.model.segments.DownloadBlockInfo;
import com.wandoujia.download.model.segments.DownloadConfigInfo;
import com.wandoujia.download.rpc.DownloadConstants;
import com.wandoujia.download.rpc.IBlockDownloadTask;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import net.pubnative.library.request.PubnativeAsset;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.ag4;
import o.cg0;
import o.d03;
import o.di2;
import o.fq1;
import o.gt1;
import o.hb9;
import o.it1;
import o.jg4;
import o.lg4;
import o.lm3;
import o.nv3;
import o.o18;
import o.po1;
import o.po7;
import o.py2;
import o.tc8;
import o.to5;
import o.tx1;
import o.ud5;
import o.vd7;
import o.vr1;
import o.vu;
import o.wb1;
import org.json.JSONException;
/* loaded from: classes4.dex */
public class f {
    public static final int[] v = {0, 300, 1000, 2000};
    public static final Executor w = new cg0(1);
    public static final Executor x = new cg0(1);
    public final com.wandoujia.download.rpc.h a;
    public int e;
    public final ExecutorService f;
    public final vu g;
    public final fq1 i;
    public final Context j;
    public final it1 k;
    public final jg4 l;
    public final NetworkStatusStub m;
    public final vd7 n;

    /* renamed from: o  reason: collision with root package name */
    public final com.wandoujia.download.rpc.b f504o;
    public Map q;
    public MD5 r;
    public final InterfaceC0482f u;
    public int b = 0;
    public final SparseIntArray c = new SparseIntArray(3);
    public final int[] d = {1, 2, 4, 8, 16};
    public final HashMap h = new HashMap();
    public final Map p = new HashMap();
    public long s = 0;
    public final lm3 t = new a();

    /* loaded from: classes4.dex */
    public class a implements lm3 {
        public long a;
        public long b;

        public a() {
        }

        @Override // o.lm3
        public void a(IBlockDownloadTask iBlockDownloadTask, int i, IBlockDownloadTask.BlockStatus blockStatus) {
            synchronized (f.this.a) {
                try {
                    if (f.this.a.d() != 299 && f.this.a.d() != 300) {
                        if (this.b == 0 && blockStatus == IBlockDownloadTask.BlockStatus.RUNNING && f.this.a.c() <= 0) {
                            this.b = SystemClock.elapsedRealtime();
                            if (f.this.a.M != null) {
                                this.a = f.this.a.M.d();
                            }
                        }
                        if (blockStatus.getParentStatus() == IBlockDownloadTask.BlockParentStatus.FAILED && f.this.R(i, blockStatus, iBlockDownloadTask.c())) {
                            return;
                        }
                        if (iBlockDownloadTask != null) {
                            Integer N = f.this.N(blockStatus, iBlockDownloadTask);
                            if (N != null && N.intValue() != f.this.a.d()) {
                                f.this.h0(i, N.intValue());
                                if (po7.e(f.this.a.d()) && f.this.a.g == DownloadConstants.ResourceType.MUSIC) {
                                    f fVar = f.this;
                                    fVar.K(i, true, fVar.a.y);
                                }
                            }
                        }
                    }
                } finally {
                }
            }
        }

        @Override // o.lm3
        public void b(int i, long j) {
            synchronized (f.this.a) {
                f.this.a.j += j;
                ContentValues contentValues = new ContentValues();
                contentValues.put(IntentUtil.DURATION, Long.valueOf(f.this.a.j));
                f.this.f504o.g(f.this.a.a, contentValues);
            }
        }

        @Override // o.lm3
        public void c(int i, long j, byte[] bArr, int i2, com.wandoujia.mtdownload.c cVar, long j2) {
            long j3;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (f.this.a) {
                try {
                    if (f.this.a.d() != 192) {
                        ProductionEnv.w(NativeAdPresenter.DOWNLOAD, "Receiver progress change, but task status is " + f.this.a.d());
                        return;
                    }
                    f.this.a.M = cVar;
                    if (f.this.a.x == null) {
                        f.this.a.r = j;
                        if (f.this.r != null) {
                            lg4.f(f.this.r, bArr, 0, i2);
                        }
                    } else {
                        f.this.a.x.updateBlockInfo(i, j);
                        long j4 = 0;
                        for (DownloadBlockInfo downloadBlockInfo : f.this.a.x.getBlocks()) {
                            j4 += downloadBlockInfo.getCurrentSize();
                        }
                        f.this.a.r = j4;
                    }
                    if (this.b == 0) {
                        this.b = elapsedRealtime;
                        this.a = j;
                    }
                    if (elapsedRealtime - this.b >= f.v[f.this.b] || f.this.a.r == f.this.a.f) {
                        long j5 = j - this.a;
                        if (j2 > 0) {
                            j5 *= j2;
                        }
                        long j6 = elapsedRealtime - this.b;
                        int i3 = (j5 > 0L ? 1 : (j5 == 0L ? 0 : -1));
                        if (i3 > 0) {
                            f.this.e = 0;
                        }
                        if (j6 > 0 && i3 > 0) {
                            j3 = (j5 * 1000) / j6;
                        } else {
                            j3 = 0;
                        }
                        this.a = j;
                        this.b = elapsedRealtime;
                        f.this.a.e(j3);
                    }
                    vr1.b().e(f.this.a);
                    py2.a().b(i2);
                    long currentTimeMillis = System.currentTimeMillis();
                    if ((f.this.s > 0 && currentTimeMillis - f.this.s > AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS) || f.this.a.r == f.this.a.f) {
                        ContentValues contentValues = new ContentValues();
                        if (f.this.a.x == null) {
                            if (f.this.r != null) {
                                contentValues.put("md5_state", d03.h(f.this.a.H));
                            }
                        } else {
                            contentValues.put("segment_config", f.this.a.x.toJson());
                        }
                        contentValues.put("current_bytes", Long.valueOf(f.this.a.r));
                        contentValues.put("speed", Long.valueOf(f.this.a.c()));
                        contentValues.put("is_download_with_multi_thread", Integer.valueOf(f.this.a.L ? 1 : 0));
                        if (f.this.a.M != null) {
                            try {
                                contentValues.put("downloaded_sections", f.this.a.M.k());
                            } catch (JSONException unused) {
                            }
                        }
                        f.this.f504o.g(f.this.a.a, contentValues);
                        f.this.s = currentTimeMillis;
                    } else if (f.this.s == 0) {
                        f.this.s = currentTimeMillis;
                    }
                    if (f.this.b < f.v.length - 1) {
                        f.this.b++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // o.lm3
        public void d() {
            i("");
        }

        @Override // o.lm3
        public void e() {
            i(PhoenixApplication.y().getResources().getString(R.string.download_confirming_file_total_size));
        }

        @Override // o.lm3
        public String f(int i, String str) {
            String b;
            synchronized (f.this.a) {
                f.this.a.m = str;
                ContentValues contentValues = new ContentValues();
                contentValues.put("_data", f.this.a.m);
                f.this.f504o.g(f.this.a.a, contentValues);
                b = f.this.a.b();
            }
            return b;
        }

        @Override // o.lm3
        public void g(int i, long j) {
            synchronized (f.this.a) {
                try {
                    if (f.this.a.f == 0 && !f.this.V()) {
                        f.this.a.f = j;
                        if (f.this.n != null) {
                            f.this.n.a(f.this.a.clone());
                        }
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(DownloadModel.TOTAL_BYTES, Long.valueOf(f.this.a.f));
                        if (f.this.a.x != null && f.this.a.x.getBlocks().size() == 1 && f.this.a.x.getBlocks().get(0).getEndPos() <= 0) {
                            f.this.a.x.getBlocks().get(0).setEndPos(j - 1);
                            contentValues.put("segment_config", f.this.a.x.toJson());
                        }
                        f.this.f504o.g(f.this.a.a, contentValues);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i("");
        }

        @Override // o.lm3
        public void h(int i) {
            i(PhoenixApplication.y().getResources().getString(R.string.download_creating_file, Integer.valueOf(i)));
        }

        public final void i(String str) {
            synchronized (f.this.a) {
                f.this.a.e = str;
                ContentValues contentValues = new ContentValues();
                contentValues.put(PubnativeAsset.DESCRIPTION, f.this.a.e);
                f.this.f504o.g(f.this.a.a, contentValues);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            di2.s(f.this.a.b());
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[NetworkStatusStub.NetworkStatus.values().length];
            d = iArr;
            try {
                iArr[NetworkStatusStub.NetworkStatus.NETWORK_NO_CONNECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[NetworkStatusStub.NetworkStatus.NETWORK_MOBILE_CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[NetworkStatusStub.NetworkStatus.NETWORK_USB_CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[NetworkStatusStub.NetworkStatus.NETWORK_WIFI_CONNECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[IBlockDownloadTask.BlockStatus.values().length];
            c = iArr2;
            try {
                iArr2[IBlockDownloadTask.BlockStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.QUEUED_FOR_WIFI_OR_USB.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.CRC_VERIFY_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.TOO_MANY_REDIRECTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.RESOLVE_REDIRECT_URL_FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.EXCEED_MAX_RETRY_TIMES.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.DOWNLOAD_SIZE_UNKNOWN.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.DOWNLOADED_BYTES_OVERFLOW.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.FILE_NOT_FOUND.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.STORAGE_NOT_READY.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.INSUFFICIENT_STORAGE.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.FILE_ERROR.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.URL_NULL_ERROR.ordinal()] = 15;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.QUEUED_FOR_MEDIA.ordinal()] = 16;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.CONNECTION_TIMEOUT.ordinal()] = 17;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.INTERNET_NO_ACCESS.ordinal()] = 18;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.UMP_ERROR.ordinal()] = 19;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.HTTP_ERROR.ordinal()] = 20;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                c[IBlockDownloadTask.BlockStatus.UNKNOWN_ERROR.ordinal()] = 21;
            } catch (NoSuchFieldError unused25) {
            }
            int[] iArr3 = new int[DownloadConstants.VerifyType.values().length];
            b = iArr3;
            try {
                iArr3[DownloadConstants.VerifyType.MD5.ordinal()] = 1;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                b[DownloadConstants.VerifyType.PF5.ordinal()] = 2;
            } catch (NoSuchFieldError unused27) {
            }
            int[] iArr4 = new int[DownloadConstants.ResourceType.values().length];
            a = iArr4;
            try {
                iArr4[DownloadConstants.ResourceType.VIDEO_YOUTUBE.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                a[DownloadConstants.ResourceType.MUSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d implements InterfaceC0482f {
        @Override // com.wandoujia.download.rpc.f.InterfaceC0482f
        public boolean a(String str) {
            f.this.I(new com.wandoujia.download.rpc.g(f.this.a));
            return true;
        }

        @Override // com.wandoujia.download.rpc.f.InterfaceC0482f
        public boolean b(int i, IBlockDownloadTask.BlockStatus blockStatus, int i2) {
            if (f.this.A(i2) && !TextUtils.isEmpty(f.this.a.k)) {
                f fVar = f.this;
                int i3 = fVar.e + 1;
                fVar.e = i3;
                if (i3 > f.this.P()) {
                    return false;
                }
                f.this.f.execute(new g());
                return true;
            } else if (!f.T(blockStatus) && !f.this.S(i)) {
                f.this.c0(i);
                return true;
            } else {
                return false;
            }
        }

        @Override // com.wandoujia.download.rpc.f.InterfaceC0482f
        public void start() {
            a(null);
        }

        public d() {
        }
    }

    /* loaded from: classes4.dex */
    public final class e extends TimerTask {
        public final int a;

        public e(int i) {
            this.a = i;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            synchronized (f.this.a) {
                int d = f.this.a.d();
                if (d != 299 && d != 300 && d != 193 && d != 196 && d != 197) {
                    f.this.E(this.a);
                }
            }
        }
    }

    /* renamed from: com.wandoujia.download.rpc.f$f  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0482f {
        boolean a(String str);

        boolean b(int i, IBlockDownloadTask.BlockStatus blockStatus, int i2);

        void start();
    }

    /* loaded from: classes4.dex */
    public class g implements Runnable {
        public final boolean a(String str, Format format) {
            if (format != null && TextUtils.equals(str, format.getTag())) {
                f.this.a.b = format.getDownloadUrl();
                return true;
            }
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String k = ((nv3) d03.b(f.this.a.i, nv3.class)).v(SnaptubeAdModel.KEY_FORMAT).k();
                VideoInfo u = PhoenixApplication.N().u(new a.C0405a(f.this.a.k, "download_retry").c(true).b("RETRY_FROM_FORBIDDEN").a());
                if (u != null) {
                    for (Format format : u.getFormats()) {
                        try {
                            Format m77clone = format.m77clone();
                            f.this.F(m77clone);
                            f.this.G(m77clone);
                            if (a(k, m77clone)) {
                                break;
                            }
                        } catch (CloneNotSupportedException unused) {
                        }
                    }
                }
                f.this.I(new com.wandoujia.download.rpc.g(f.this.a));
            } catch (Exception unused2) {
                f.this.I(new com.wandoujia.download.rpc.g(f.this.a));
            }
        }

        public g() {
        }
    }

    /* loaded from: classes4.dex */
    public class h implements InterfaceC0482f {

        /* loaded from: classes4.dex */
        public class a implements Callable {
            public a() {
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public Void call() {
                f.this.f.execute(new g());
                return null;
            }
        }

        @Override // com.wandoujia.download.rpc.f.InterfaceC0482f
        public boolean a(String str) {
            f.this.I(new com.wandoujia.download.rpc.g(f.this.a));
            return true;
        }

        @Override // com.wandoujia.download.rpc.f.InterfaceC0482f
        public boolean b(int i, IBlockDownloadTask.BlockStatus blockStatus, int i2) {
            if (f.this.A(i2) && !TextUtils.isEmpty(f.this.a.k)) {
                f fVar = f.this;
                int i3 = fVar.e + 1;
                fVar.e = i3;
                if (i3 > f.this.P()) {
                    return false;
                }
                rx.c.K(new a()).q(5L, TimeUnit.SECONDS).u0(ud5.a());
                return true;
            } else if (!f.T(blockStatus) && !f.this.S(i)) {
                f.this.c0(i);
                return true;
            } else {
                return false;
            }
        }

        @Override // com.wandoujia.download.rpc.f.InterfaceC0482f
        public void start() {
            a(null);
        }

        public h() {
        }
    }

    public f(Context context, com.wandoujia.download.rpc.h hVar, fq1 fq1Var, ExecutorService executorService, vu vuVar, it1 it1Var, jg4 jg4Var, com.wandoujia.download.rpc.b bVar, NetworkStatusStub networkStatusStub, vd7 vd7Var) {
        this.j = context;
        this.a = hVar;
        this.i = fq1Var;
        this.f = executorService;
        this.g = vuVar;
        this.k = it1Var;
        this.l = jg4Var;
        this.f504o = bVar;
        this.m = networkStatusStub;
        this.n = vd7Var;
        if (X()) {
            if (hVar.H == null) {
                hVar.H = new MD5State();
            }
            this.r = new MD5(context, hVar.H);
        } else {
            this.r = null;
        }
        if (c.a[hVar.g.ordinal()] != 1) {
            this.u = new d();
        } else {
            this.u = new h();
        }
    }

    public static void D(String str) {
        try {
            Class<?> cls = Class.forName("android.os.FileUtils");
            Class<?> cls2 = Integer.TYPE;
            cls.getMethod("setPermissions", String.class, cls2, cls2, cls2).invoke(cls, str, 420, -1, -1);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static boolean T(IBlockDownloadTask.BlockStatus blockStatus) {
        if (blockStatus != IBlockDownloadTask.BlockStatus.CRC_VERIFY_ERROR && blockStatus != IBlockDownloadTask.BlockStatus.TOO_MANY_REDIRECTS && blockStatus != IBlockDownloadTask.BlockStatus.EXCEED_MAX_RETRY_TIMES && blockStatus != IBlockDownloadTask.BlockStatus.DOWNLOAD_SIZE_UNKNOWN && blockStatus != IBlockDownloadTask.BlockStatus.HTTP_ERROR && blockStatus != IBlockDownloadTask.BlockStatus.URL_NULL_ERROR && blockStatus != IBlockDownloadTask.BlockStatus.INTERNET_NO_ACCESS && blockStatus != IBlockDownloadTask.BlockStatus.UNKNOWN_ERROR) {
            return false;
        }
        return true;
    }

    public static boolean U(String str) {
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            return true;
        }
        return false;
    }

    public final boolean A(int i) {
        return i == 403 || (i >= 600 && i <= 699);
    }

    public boolean B() {
        synchronized (this.a) {
            try {
                if (this.a.d() != 299 && this.a.d() != 300) {
                    f0();
                    if (!this.f504o.f(this.a.a)) {
                        return false;
                    }
                    this.i.a(this.a.a);
                    if (!po7.c(this.a.d())) {
                        this.a.f(299);
                        vr1.b().f(this.a);
                    }
                    this.a.f(300);
                    vr1.b().f(this.a);
                    if (!TextUtils.isEmpty(this.a.b())) {
                        o18.h(new b());
                        return true;
                    }
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    public final void C(int i) {
        TimerTask timerTask;
        synchronized (this.h) {
            timerTask = (TimerTask) this.h.remove(Integer.valueOf(i));
        }
        if (timerTask != null) {
            timerTask.cancel();
        }
    }

    public final boolean E(int i) {
        DownloadConfigInfo downloadConfigInfo = this.a.x;
        if (downloadConfigInfo == null) {
            return I(new com.wandoujia.download.rpc.g(this.a));
        }
        return H(downloadConfigInfo, i);
    }

    public final boolean F(Format format) {
        YoutubeCodec originCodec;
        if (format == null || !YoutubeCodec.isYoutubeHDTag(format.getTag()) || (originCodec = YoutubeCodec.getOriginCodec(format.getTag())) == null) {
            return false;
        }
        hb9.a(originCodec, format);
        return true;
    }

    public final boolean G(Format format) {
        YoutubeCodec originCodec;
        if (format == null || !YoutubeCodec.isYoutubeWebMTag(format.getTag()) || (originCodec = YoutubeCodec.getOriginCodec(format.getTag())) == null) {
            return false;
        }
        hb9.a(originCodec, format);
        return true;
    }

    public final boolean H(DownloadConfigInfo downloadConfigInfo, int i) {
        long j;
        if (downloadConfigInfo.getBackupUrls() == null || downloadConfigInfo.getBackupUrls().isEmpty() || downloadConfigInfo.getBlocks() == null || downloadConfigInfo.getBlocks().isEmpty()) {
            return false;
        }
        synchronized (this.a) {
            try {
                if (this.a.d() != 299 && this.a.d() != 300) {
                    DownloadBlockInfo downloadBlockInfo = downloadConfigInfo.getBlocks().get(i);
                    if (!gt1.b(downloadBlockInfo)) {
                        String a2 = tx1.a(this.a.x.getBackupUrls().get(downloadBlockInfo.getUsedUrlIndex()));
                        long j2 = this.a.t;
                        if (j2 > 0) {
                            j = j2 / downloadConfigInfo.getSegSize();
                        } else {
                            j = -1;
                        }
                        I(new com.wandoujia.download.rpc.g(this.a, a2, i, downloadBlockInfo.getStartPos(), downloadBlockInfo.getEndPos(), downloadBlockInfo.getCurrentSize(), downloadConfigInfo.getSegInfos(), downloadConfigInfo.getSegSize(), j, downloadConfigInfo.getBlocks().size()));
                    }
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.wandoujia.download.rpc.SingleThreadBlockDownloadTask] */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.wandoujia.download.rpc.n] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.wandoujia.download.rpc.a] */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.wandoujia.download.rpc.i] */
    public final boolean I(com.wandoujia.download.rpc.g gVar) {
        boolean z;
        com.wandoujia.mtdownload.c cVar;
        j jVar;
        synchronized (this.a) {
            try {
                if (this.a.d() != 299 && this.a.d() != 300) {
                    if (ag4.l(gVar.b)) {
                        ?? iVar = new i(this.j, gVar);
                        this.a.L = g0(gVar);
                        jVar = iVar;
                    } else if (wb1.c(gVar.b)) {
                        ?? aVar = new com.wandoujia.download.rpc.a(this.j, gVar);
                        this.a.L = g0(gVar);
                        jVar = aVar;
                    } else if (tc8.d(gVar.b)) {
                        ?? nVar = new n(this.j, gVar, this.f);
                        com.wandoujia.download.rpc.h hVar = this.a;
                        if (hVar.r > 0 && (cVar = hVar.M) != null) {
                            nVar.j(cVar);
                        }
                        this.a.L = false;
                        jVar = nVar;
                    } else if (!g0(gVar)) {
                        ?? singleThreadBlockDownloadTask = new SingleThreadBlockDownloadTask(this.j, gVar, this.m, this.f);
                        this.a.L = false;
                        jVar = singleThreadBlockDownloadTask;
                    } else {
                        Context context = this.j;
                        NetworkStatusStub networkStatusStub = this.m;
                        vu vuVar = this.g;
                        long O = O(gVar);
                        if (W() && Config.b7()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        j jVar2 = new j(context, networkStatusStub, vuVar, O, z);
                        com.wandoujia.download.rpc.h hVar2 = this.a;
                        hVar2.L = true;
                        jVar = jVar2;
                        if (hVar2.r > 0) {
                            jVar2.E(hVar2.f, hVar2.M);
                            jVar = jVar2;
                        }
                    }
                    if (this.q == null) {
                        this.q = new HashMap();
                    }
                    if (!TextUtils.isEmpty(gVar.i)) {
                        this.q.put("User-Agent", Arrays.asList(gVar.i));
                    }
                    if (!this.q.containsKey(HttpHeader.KEY_COOKIE)) {
                        String M = M(gVar.b);
                        if (!TextUtils.isEmpty(M)) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(M);
                            this.q.put(HttpHeader.KEY_COOKIE, arrayList);
                        }
                    }
                    jVar.f(this.q);
                    this.p.put(Integer.valueOf(gVar.f), jVar);
                    jVar.d(gVar, this.t);
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    public final void J(DownloadConfigInfo downloadConfigInfo) {
        List<DownloadUrlInfo> backupUrls = downloadConfigInfo.getBackupUrls();
        if (backupUrls != null && !backupUrls.isEmpty()) {
            List<DownloadBlockInfo> blocks = downloadConfigInfo.getBlocks();
            synchronized (this.a) {
                if (this.a.d() != 299 && this.a.d() != 300) {
                    synchronized (this.f) {
                        for (DownloadBlockInfo downloadBlockInfo : blocks) {
                            H(downloadConfigInfo, downloadBlockInfo.getBlockId());
                        }
                    }
                }
            }
        }
    }

    public final void K(int i, boolean z, long j) {
        DownloadBlockInfo downloadBlockInfo;
        DownloadConfigInfo downloadConfigInfo = this.a.x;
        if (downloadConfigInfo != null && downloadConfigInfo.getBlocks() != null && (downloadBlockInfo = this.a.x.getBlocks().get(i)) != null) {
            Context context = this.j;
            com.wandoujia.download.rpc.h hVar = this.a;
            po1.a(context, hVar.w[0], hVar.x.getBackupUrls().get(downloadBlockInfo.getUsedUrlIndex()).getUrl(), z, j);
        }
    }

    public final ContentValues L() {
        ContentValues contentValues = new ContentValues();
        com.wandoujia.download.rpc.h hVar = this.a;
        hVar.r = 0L;
        if (!TextUtils.isEmpty(hVar.z)) {
            com.wandoujia.download.rpc.h hVar2 = this.a;
            hVar2.z = hVar2.z.replace(".", "_");
        }
        if (!TextUtils.isEmpty(this.a.z) && !this.a.z.endsWith("/")) {
            StringBuilder sb = new StringBuilder();
            com.wandoujia.download.rpc.h hVar3 = this.a;
            sb.append(hVar3.z);
            sb.append("/");
            hVar3.z = sb.toString();
            File file = new File(this.a.z);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        di2.s(this.a.m);
        this.a.f(PsExtractor.PRIVATE_STREAM_1);
        if (X()) {
            this.a.H = new MD5State();
            this.r = new MD5(this.j, this.a.H);
        }
        contentValues.put("current_bytes", Long.valueOf(this.a.r));
        contentValues.put("md5_state", d03.h(this.a.H));
        contentValues.put("status", Integer.valueOf(this.a.d()));
        contentValues.put("_data", this.a.m);
        contentValues.put("filename", this.a.z);
        DownloadConfigInfo downloadConfigInfo = this.a.x;
        if (downloadConfigInfo != null) {
            for (DownloadBlockInfo downloadBlockInfo : downloadConfigInfo.getBlocks()) {
                this.a.x.updateBlockInfo(downloadBlockInfo.getBlockId(), 0L);
            }
            contentValues.put("segment_config", this.a.x.toJson());
        }
        return contentValues;
    }

    public final String M(String str) {
        CookieSyncManager.createInstance(GlobalConfig.getAppContext()).startSync();
        return CookieManager.getInstance().getCookie(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Integer N(IBlockDownloadTask.BlockStatus blockStatus, IBlockDownloadTask iBlockDownloadTask) {
        IBlockDownloadTask.BlockStatus blockStatus2 = IBlockDownloadTask.BlockStatus.SUCCESS;
        synchronized (this.p) {
            try {
                for (Map.Entry entry : this.p.entrySet()) {
                    if (((Integer) entry.getKey()).intValue() != iBlockDownloadTask.l() && blockStatus2.getPriority() < ((IBlockDownloadTask) entry.getValue()).getStatus().getPriority()) {
                        blockStatus2 = ((IBlockDownloadTask) entry.getValue()).getStatus();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (blockStatus.getPriority() < blockStatus2.getPriority()) {
            return null;
        }
        switch (c.c[blockStatus.ordinal()]) {
            case 1:
                return 200;
            case 2:
                return 191;
            case 3:
                return Integer.valueOf((int) PsExtractor.AUDIO_STREAM);
            case 4:
                return 196;
            case 5:
                return 474;
            case 6:
                return 497;
            case 7:
                return 479;
            case 8:
                return 481;
            case 9:
                return 480;
            case 10:
                return 482;
            case 11:
                return 476;
            case 12:
                return 499;
            case 13:
                return 498;
            case 14:
                return 492;
            case 15:
                return 473;
            case 16:
                return 197;
            case 17:
                return 3001;
            case 18:
                return Integer.valueOf((int) AuthApiStatusCodes.AUTH_API_SERVER_ERROR);
            case 19:
                return Integer.valueOf(iBlockDownloadTask.c());
            case 20:
                if (iBlockDownloadTask.c() >= 400 && iBlockDownloadTask.c() <= 424) {
                    return Integer.valueOf(iBlockDownloadTask.c());
                }
                if (iBlockDownloadTask.c() >= 500) {
                    return Integer.valueOf((int) PglCryptUtils.LOAD_SO_FAILED);
                }
                if (iBlockDownloadTask.c() == 429) {
                    return 429;
                }
                break;
        }
        return 491;
    }

    public final long O(com.wandoujia.download.rpc.g gVar) {
        String str;
        int videoDownloadMaxPieceSize;
        com.wandoujia.download.rpc.h hVar = this.a;
        if (hVar != null && (str = hVar.k) != null) {
            if (gVar.n == DownloadConstants.ResourceType.MUSIC && gt1.c(str, GlobalConfig.getAudioSupportMaxPieceSizeRegex())) {
                videoDownloadMaxPieceSize = GlobalConfig.getAudioDownloadMaxPieceSize();
            } else {
                DownloadConstants.ResourceType resourceType = gVar.n;
                if ((resourceType == DownloadConstants.ResourceType.VIDEO_YOUTUBE || resourceType == DownloadConstants.ResourceType.VIDEO) && gt1.c(this.a.k, GlobalConfig.getVideoSupportMaxPieceSizeRegex())) {
                    videoDownloadMaxPieceSize = GlobalConfig.getVideoDownloadMaxPieceSize();
                }
            }
            return videoDownloadMaxPieceSize;
        }
        return 0L;
    }

    public final int P() {
        com.wandoujia.download.rpc.h hVar = this.a;
        if (hVar == null || !hVar.L) {
            return 3;
        }
        return GlobalConfig.getMultiThreadTaskMaxDownloadRetryTimes();
    }

    public final int Q(com.wandoujia.download.rpc.h hVar) {
        if (tc8.d(hVar.b)) {
            if (new File(hVar.m).length() <= 0) {
                return 486;
            }
            return 200;
        } else if (!ag4.k(hVar.m) && !ag4.l(hVar.b) && !wb1.c(hVar.b)) {
            if (!TextUtils.isEmpty(hVar.m) && TextUtils.isEmpty(hVar.n) && hVar.f != 0 && new File(hVar.m).length() != hVar.f) {
                return 486;
            }
            if (hVar.u != null && !TextUtils.isEmpty(hVar.v) && TextUtils.isEmpty(hVar.n)) {
                int i = c.b[hVar.u.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        try {
                            String b2 = to5.b(this.j, hVar.m);
                            if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(hVar.v)) {
                                if (!hVar.v.equals(b2)) {
                                    return 1001;
                                }
                            }
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                } else {
                    String str = hVar.s;
                    if (str != null && !hVar.v.equals(str)) {
                        return 1000;
                    }
                }
            }
            it1 it1Var = this.k;
            if (it1Var == null || it1Var.a(hVar)) {
                return 200;
            }
            return 485;
        } else if (new File(hVar.m).length() <= 0) {
            return 486;
        } else {
            return 200;
        }
    }

    public final boolean R(int i, IBlockDownloadTask.BlockStatus blockStatus, int i2) {
        if (blockStatus != IBlockDownloadTask.BlockStatus.STORAGE_NOT_READY && blockStatus != IBlockDownloadTask.BlockStatus.INSUFFICIENT_STORAGE && blockStatus != IBlockDownloadTask.BlockStatus.FILE_ERROR && blockStatus != IBlockDownloadTask.BlockStatus.FILE_NOT_FOUND) {
            return this.u.b(i, blockStatus, i2);
        }
        return false;
    }

    public final boolean S(int i) {
        boolean z;
        synchronized (this.c) {
            z = false;
            int i2 = this.c.get(i, 0) + 1;
            this.c.put(i, i2);
            if (i2 > P()) {
                z = true;
            }
        }
        return z;
    }

    public final boolean V() {
        DownloadConfigInfo downloadConfigInfo = this.a.x;
        if (downloadConfigInfo != null && downloadConfigInfo.getBlocks().size() > 1) {
            return true;
        }
        return false;
    }

    public final boolean W() {
        String str;
        com.wandoujia.download.rpc.h hVar = this.a;
        if (hVar != null && (str = hVar.k) != null) {
            return hb9.B(str);
        }
        return false;
    }

    public final boolean X() {
        jg4 jg4Var = this.l;
        if ((jg4Var != null && jg4Var.a(this.a)) || this.a.u == DownloadConstants.VerifyType.MD5) {
            return true;
        }
        return false;
    }

    public boolean Y(DownloadConstants.PauseReason pauseReason) {
        synchronized (this.a) {
            try {
                if (this.a.d() != 189 && this.a.d() != 191 && this.a.d() != 192) {
                    return false;
                }
                f0();
                this.a.f(pauseReason.getStatus());
                ContentValues contentValues = new ContentValues();
                DownloadConfigInfo downloadConfigInfo = this.a.x;
                if (downloadConfigInfo != null) {
                    contentValues.put("segment_config", downloadConfigInfo.toJson());
                }
                contentValues.put("status", Integer.valueOf(pauseReason.getStatus()));
                contentValues.put("current_bytes", Long.valueOf(this.a.r));
                contentValues.put("md5_state", d03.h(this.a.H));
                if (!this.f504o.g(this.a.a, contentValues)) {
                    return false;
                }
                this.i.a(this.a.a);
                vr1.b().f(this.a);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean Z() {
        return this.f504o.g(this.a.a, L());
    }

    public boolean a0() {
        synchronized (this.a) {
            if (!U(this.a.b())) {
                Z();
                e0();
                return true;
            }
            try {
                DownloadConfigInfo downloadConfigInfo = this.a.x;
                if (downloadConfigInfo == null) {
                    I(new com.wandoujia.download.rpc.g(this.a));
                } else {
                    J(downloadConfigInfo);
                }
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    public boolean b0(String str) {
        synchronized (this.a) {
            try {
                if (this.a.d() != 299 && this.a.d() != 300 && this.a.d() != 192 && this.a.d() != 189 && this.a.d() != 191) {
                    if (!TextUtils.isEmpty(str) && !str.equals(this.a.b)) {
                        ContentValues contentValues = new ContentValues();
                        com.wandoujia.download.rpc.h hVar = this.a;
                        hVar.f = 0L;
                        hVar.b = str;
                        if (!TextUtils.isEmpty(hVar.n)) {
                            com.wandoujia.download.rpc.h hVar2 = this.a;
                            if (hVar2.n.endsWith(hVar2.b)) {
                                this.a.f506o++;
                                return false;
                            }
                            com.wandoujia.download.rpc.h hVar3 = this.a;
                            hVar3.n = TextUtils.join(RequestTimeModel.DELIMITER, new String[]{hVar3.n, hVar3.b});
                            this.a.f506o = 1;
                        } else {
                            com.wandoujia.download.rpc.h hVar4 = this.a;
                            hVar4.n = hVar4.b;
                            hVar4.f506o = 1;
                        }
                        contentValues.put(DownloadModel.TOTAL_BYTES, Long.valueOf(this.a.f));
                        contentValues.put("uri", this.a.b);
                        contentValues.put("retried_urls", this.a.n);
                        contentValues.put("last_url_retried_times", Integer.valueOf(this.a.f506o));
                        this.f504o.g(this.a.a, contentValues);
                        Z();
                    } else if (po7.d(this.a.d()) && !U(this.a.b())) {
                        Z();
                    } else if (po7.e(this.a.d()) && !U(this.a.m)) {
                        Z();
                    }
                    return this.u.a(str);
                }
                return false;
            } finally {
            }
        }
    }

    public final void c0(int i) {
        C(i);
        int i2 = this.c.get(i, 0);
        Timer timer = new Timer();
        e eVar = new e(i);
        timer.schedule(eVar, this.d[i2 - 1] * 500);
        synchronized (this.h) {
            this.h.put(Integer.valueOf(i), eVar);
        }
    }

    public void d0(Map map) {
        this.q = map;
    }

    public void e0() {
        if (this.a.d() != 189) {
            return;
        }
        this.u.start();
    }

    public final void f0() {
        LinkedList<IBlockDownloadTask> linkedList = new LinkedList();
        synchronized (this.p) {
            linkedList.addAll(this.p.values());
            this.p.clear();
        }
        for (IBlockDownloadTask iBlockDownloadTask : linkedList) {
            iBlockDownloadTask.stop();
            C(iBlockDownloadTask.l());
        }
    }

    public final boolean g0(com.wandoujia.download.rpc.g gVar) {
        String str;
        DownloadConstants.ResourceType resourceType = gVar.n;
        if (resourceType == DownloadConstants.ResourceType.VIDEO_YOUTUBE) {
            return true;
        }
        com.wandoujia.download.rpc.h hVar = this.a;
        if (hVar != null && (str = hVar.k) != null) {
            if (resourceType == DownloadConstants.ResourceType.MUSIC && gt1.c(str, Config.o())) {
                return true;
            }
            if (gVar.n == DownloadConstants.ResourceType.VIDEO && gt1.c(this.a.k, Config.n2())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h0(int r7, int r8) {
        /*
            r6 = this;
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            r1 = 192(0xc0, float:2.69E-43)
            r2 = 191(0xbf, float:2.68E-43)
            r3 = 189(0xbd, float:2.65E-43)
            if (r8 == r3) goto L5e
            r4 = 200(0xc8, float:2.8E-43)
            if (r8 == r4) goto L2b
            if (r8 == r2) goto L5e
            if (r8 == r1) goto L1e
            r6.f0()
            com.wandoujia.download.rpc.h r7 = r6.a
            r7.f(r8)
            goto L63
        L1e:
            r6.C(r7)
            r4 = 0
            r6.s = r4
            com.wandoujia.download.rpc.h r7 = r6.a
            r7.f(r8)
            goto L63
        L2b:
            com.wandoujia.download.rpc.h r7 = r6.a
            java.lang.String r7 = r7.b()
            com.wandoujia.download.rpc.h r8 = r6.a
            java.lang.String r8 = r8.m
            o.di2.W(r7, r8)
            com.wandoujia.download.rpc.h r7 = r6.a
            java.lang.String r7 = r7.m
            D(r7)
            com.twmacinta.util.MD5 r7 = r6.r
            if (r7 == 0) goto L54
            com.wandoujia.download.rpc.h r8 = r6.a
            java.lang.String r7 = o.lg4.b(r7)
            r8.s = r7
            com.wandoujia.download.rpc.h r7 = r6.a
            java.lang.String r7 = r7.s
            java.lang.String r8 = "md5_checksum"
            r0.put(r8, r7)
        L54:
            com.wandoujia.download.rpc.h r7 = r6.a
            int r8 = r6.Q(r7)
            r7.f(r8)
            goto L63
        L5e:
            com.wandoujia.download.rpc.h r7 = r6.a
            r7.f(r8)
        L63:
            com.wandoujia.download.rpc.h r7 = r6.a
            int r7 = r7.d()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "status"
            r0.put(r8, r7)
            com.wandoujia.download.rpc.h r7 = r6.a
            com.wandoujia.download.model.segments.DownloadConfigInfo r7 = r7.x
            if (r7 == 0) goto L81
            java.lang.String r8 = "segment_config"
            java.lang.String r7 = r7.toJson()
            r0.put(r8, r7)
        L81:
            com.wandoujia.download.rpc.h r7 = r6.a
            boolean r7 = r7.L
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "is_download_with_multi_thread"
            r0.put(r8, r7)
            com.wandoujia.download.rpc.h r7 = r6.a
            com.wandoujia.mtdownload.c r7 = r7.M
            if (r7 == 0) goto L9f
            java.lang.String r8 = "downloaded_sections"
            java.lang.String r7 = r7.k()     // Catch: org.json.JSONException -> L9e
            r0.put(r8, r7)     // Catch: org.json.JSONException -> L9e
            goto L9f
        L9e:
        L9f:
            com.wandoujia.download.rpc.b r7 = r6.f504o
            com.wandoujia.download.rpc.h r8 = r6.a
            long r4 = r8.a
            r7.g(r4, r0)
            com.wandoujia.download.rpc.h r7 = r6.a
            int r7 = r7.d()
            if (r7 == r3) goto Lc9
            com.wandoujia.download.rpc.h r7 = r6.a
            int r7 = r7.d()
            if (r7 == r2) goto Lc9
            com.wandoujia.download.rpc.h r7 = r6.a
            int r7 = r7.d()
            if (r7 == r1) goto Lc9
            o.fq1 r7 = r6.i
            com.wandoujia.download.rpc.h r8 = r6.a
            long r0 = r8.a
            r7.a(r0)
        Lc9:
            o.vr1 r7 = o.vr1.b()
            com.wandoujia.download.rpc.h r8 = r6.a
            r7.f(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wandoujia.download.rpc.f.h0(int, int):void");
    }
}
