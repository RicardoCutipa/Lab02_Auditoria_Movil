package com.wandoujia.download.rpc;

import android.content.Context;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mobiuspace.youtube.ump.UmpException;
import com.mobiuspace.youtube.ump.proto.FormatId;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.AdActivity;
import com.wandoujia.download.rpc.IBlockDownloadTask;
import com.wandoujia.download.rpc.l;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.text.StringsKt__IndentKt;
import o.ab0;
import o.cr3;
import o.di2;
import o.lc5;
import o.lm3;
import o.pc8;
import o.sc8;
import o.tc8;
import o.wq7;
/* loaded from: classes4.dex */
public final class n implements IBlockDownloadTask, l.c {
    public final Context a;
    public final g b;
    public final ExecutorService c;
    public lm3 d;
    public IBlockDownloadTask.BlockStatus e;
    public long f;
    public l g;
    public UmpException h;
    public final String i;
    public final String j;
    public final long k;
    public long l;
    public volatile boolean m;

    public n(Context context, g gVar, ExecutorService executorService) {
        cr3.f(context, "context");
        cr3.f(gVar, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(executorService, "executor");
        this.a = context;
        this.b = gVar;
        this.c = executorService;
        this.e = IBlockDownloadTask.BlockStatus.PENDING;
        String str = gVar.c;
        cr3.e(str, "request.filePath");
        this.i = str;
        String str2 = gVar.c;
        cr3.e(str2, "request.filePath");
        this.j = wq7.G(str2, "video", MimeTypes.BASE_TYPE_AUDIO, false, 4, null);
        this.k = gVar.h + 1;
        this.m = true;
    }

    private final void i(IBlockDownloadTask.BlockStatus blockStatus) {
        this.e = blockStatus;
        lm3 lm3Var = this.d;
        lm3 lm3Var2 = null;
        if (lm3Var == null) {
            cr3.w("innerBlockDownloadListener");
            lm3Var = null;
        }
        lm3Var.a(this, this.b.f, blockStatus);
        long uptimeMillis = SystemClock.uptimeMillis();
        lm3 lm3Var3 = this.d;
        if (lm3Var3 == null) {
            cr3.w("innerBlockDownloadListener");
        } else {
            lm3Var2 = lm3Var3;
        }
        lm3Var2.b(this.b.f, uptimeMillis - this.f);
        this.f = uptimeMillis;
    }

    @Override // com.wandoujia.download.rpc.l.c
    public void a(boolean z) {
        if (z) {
            if (this.m) {
                String str = this.j;
                di2.W(str, wq7.G(str, ".download", "", false, 4, null));
            }
            i(IBlockDownloadTask.BlockStatus.SUCCESS);
            return;
        }
        g();
        b(new UmpException(-9, "verify file size fail"));
    }

    @Override // com.wandoujia.download.rpc.l.c
    public void b(UmpException umpException) {
        String str;
        this.h = umpException;
        i(h(umpException));
        if (umpException != null) {
            g gVar = this.b;
            Integer valueOf = Integer.valueOf(umpException.getErrorCode());
            l lVar = this.g;
            if (lVar != null) {
                str = lVar.l();
            } else {
                str = null;
            }
            ab0.b(gVar, umpException, valueOf, str);
        }
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public int c() {
        UmpException umpException = this.h;
        if (umpException != null && umpException.getErrorCode() == -100) {
            return Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE;
        }
        return 602;
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void d(g gVar, lm3 lm3Var) {
        String str;
        String str2;
        String str3;
        FormatId formatId;
        FormatId formatId2;
        boolean z;
        cr3.f(gVar, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(lm3Var, "blockListener");
        this.d = lm3Var;
        pc8 a = sc8.a(gVar.t);
        if (a != null) {
            str = a.c();
        } else {
            str = null;
        }
        if (a != null) {
            str2 = a.a();
        } else {
            str2 = null;
        }
        if (a != null) {
            str3 = a.b();
        } else {
            str3 = null;
        }
        tc8.h(StringsKt__IndentKt.f("\n      *********************** umpParams **********************\n      playbackConfig: " + str + "\n      itag: " + str2 + "\n      lastModified: " + str3 + "\n    "));
        if (a == null) {
            b(new UmpException(-8, "umpParams is invalid"));
            return;
        }
        YoutubeCodec queryCodec = YoutubeCodec.queryCodec(a.a());
        if (queryCodec == null) {
            b(new UmpException(-100, "codec is unSupported " + a.a()));
            return;
        }
        i(IBlockDownloadTask.BlockStatus.PENDING);
        FormatId build = new FormatId.Builder().itag(Integer.valueOf(lc5.c(a.a()))).last_modified(Long.valueOf(lc5.e(a.b()))).build();
        if (queryCodec.isAudio()) {
            formatId2 = null;
            formatId = build;
        } else {
            formatId = null;
            formatId2 = build;
        }
        if (formatId2 != null) {
            z = true;
        } else {
            z = false;
        }
        this.m = z;
        l lVar = new l(tc8.a(gVar.b), this.i, this.j, a.c(), formatId2, formatId, tc8.b(gVar.b), this.l, queryCodec.getUmpQuality(), this.c);
        lVar.u(this);
        lVar.v();
        this.g = lVar;
    }

    @Override // com.wandoujia.download.rpc.l.c
    public void e(long j, long j2, long j3, long j4) {
        long j5;
        if (j2 > 0) {
            j5 = j2;
        } else {
            j5 = this.k;
        }
        lm3 lm3Var = this.d;
        if (lm3Var == null) {
            cr3.w("innerBlockDownloadListener");
            lm3Var = null;
        }
        lm3Var.c(this.b.f, j, null, (int) j5, new com.wandoujia.mtdownload.c(j3, j4), 0L);
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void f(Map map) {
    }

    public final void g() {
        di2.s(this.j);
        di2.s(this.i);
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public IBlockDownloadTask.BlockStatus getStatus() {
        return this.e;
    }

    public final IBlockDownloadTask.BlockStatus h(UmpException umpException) {
        if (umpException == null) {
            return IBlockDownloadTask.BlockStatus.UNKNOWN_ERROR;
        }
        int errorCode = umpException.getErrorCode();
        if (errorCode != -9) {
            if (errorCode != -8 && errorCode != -5) {
                if (errorCode != -4 && errorCode != -3) {
                    if (errorCode != -2 && errorCode != -1) {
                        return IBlockDownloadTask.BlockStatus.UNKNOWN_ERROR;
                    }
                } else {
                    return IBlockDownloadTask.BlockStatus.HTTP_ERROR;
                }
            }
            return IBlockDownloadTask.BlockStatus.UMP_ERROR;
        }
        return IBlockDownloadTask.BlockStatus.FILE_ERROR;
    }

    public final void j(com.wandoujia.mtdownload.c cVar) {
        cr3.f(cVar, "downloadedSection");
        this.l = cVar.j();
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public int l() {
        return this.b.f;
    }

    @Override // com.wandoujia.download.rpc.l.c
    public void onStart() {
        i(IBlockDownloadTask.BlockStatus.RUNNING);
        lm3 lm3Var = this.d;
        if (lm3Var == null) {
            cr3.w("innerBlockDownloadListener");
            lm3Var = null;
        }
        lm3Var.g(this.b.f, this.k * 2);
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void stop() {
        l lVar = this.g;
        if (lVar != null) {
            lVar.w();
        }
    }
}
