package o;

import android.text.TextUtils;
import com.phoenix.slog.SnapTubeLogger;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ILog;
import com.phoenix.slog.record.log.YoutubeDataLog;
import com.snaptube.dataadapter.exceptions.YouTubeDataAdapterException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
/* loaded from: classes3.dex */
public class o99 extends u {
    public final YoutubeDataLog a;
    public String b;

    public o99(YoutubeDataLog youtubeDataLog) {
        this.a = youtubeDataLog;
    }

    private tl0 g() {
        tl0 tl0Var = new tl0("youtubeDataAdapter");
        tl0Var.d = this.b;
        tl0Var.c = "youtubeDataAdapter";
        tl0Var.b = this.a.b;
        return tl0Var;
    }

    private int h() {
        return (lo6.f(this.a.b) + 1) % 5;
    }

    private void k(Throwable th, FileOutputStream fileOutputStream) {
        if (th != null && YouTubeDataAdapterException.class.getSimpleName().equals(th.getClass().getSimpleName())) {
            String commonInfo = SnapTubeLoggerManager.Instance.getCommonInfo().toString();
            if (th instanceof YouTubeDataAdapterException) {
                ((YouTubeDataAdapterException) th).writeTraceItemsToStream(fileOutputStream, commonInfo);
                return;
            } else {
                th.getClass().getDeclaredMethod("writeTraceItemsToStream", OutputStream.class, String.class).invoke(th, fileOutputStream, commonInfo);
                return;
            }
        }
        throw new IllegalArgumentException("wrong exception", th);
    }

    @Override // o.u
    public void d() {
        this.b = i(h());
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(this.b));
            try {
                k(this.a.c, fileOutputStream2);
                jd3.b(fileOutputStream2);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                try {
                    SnapTubeLogger.e(th);
                } finally {
                    jd3.b(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // o.u
    public void e() {
        if (!TextUtils.isEmpty(this.b)) {
            int h = h();
            SnapTubeLoggerManager.Instance.insertCheckWrapper(g());
            lo6.l(this.a.b, h);
            lo6.m(this.a.b, h, this.b);
        }
    }

    @Override // o.u
    public void f() {
        if (!di2.v(j())) {
            di2.T(j());
        }
        c(this.a.b, h());
    }

    public String i(int i) {
        return j() + this.a.a + ".log";
    }

    public String j() {
        return ILog.d0 + this.a.b + "/";
    }
}
