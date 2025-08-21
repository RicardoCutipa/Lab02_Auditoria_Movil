package o;

import android.text.TextUtils;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes3.dex */
public class sl0 implements mo6 {
    public String a;
    public String b;
    public boolean c;

    public sl0(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    @Override // o.mo6
    public void a() {
        b();
    }

    public final void b() {
        c35 c;
        tl0 d = d();
        if (d != null) {
            if ((this.c || io6.c(d)) && (c = c(this.b, d)) != null) {
                c.a();
            }
        }
    }

    public final c35 c(String str, tl0 tl0Var) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1305289599:
                if (str.equals("extract")) {
                    c = 0;
                    break;
                }
                break;
            case -1097341422:
                if (str.equals("logcat")) {
                    c = 1;
                    break;
                }
                break;
            case -1067070249:
                if (str.equals("fb_play")) {
                    c = 2;
                    break;
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    c = 3;
                    break;
                }
                break;
            case 165310754:
                if (str.equals("youtubeDataAdapter")) {
                    c = 4;
                    break;
                }
                break;
            case 834437291:
                if (str.equals("fb_download")) {
                    c = 5;
                    break;
                }
                break;
            case 1446515710:
                if (str.equals("fb_extract")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new il0(tl0Var, this.c);
            case 1:
                return new nl0(tl0Var, this.c);
            case 2:
                return new ll0(tl0Var, this.c);
            case 3:
                return new pl0(tl0Var, this.c);
            case 4:
                return new ul0(tl0Var, this.c);
            case 5:
                return new jl0(tl0Var, this.c);
            case 6:
                return new kl0(tl0Var, this.c);
            default:
                ProductionEnv.throwExceptForDebugging(new IllegalStateException("error check wrapper tag"));
                return null;
        }
    }

    public final tl0 d() {
        tl0 checkWrapperByTag;
        String str = this.b;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1305289599:
                if (str.equals("extract")) {
                    c = 0;
                    break;
                }
                break;
            case -1097341422:
                if (str.equals("logcat")) {
                    c = 1;
                    break;
                }
                break;
            case -1067070249:
                if (str.equals("fb_play")) {
                    c = 2;
                    break;
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    c = 3;
                    break;
                }
                break;
            case 165310754:
                if (str.equals("youtubeDataAdapter")) {
                    c = 4;
                    break;
                }
                break;
            case 834437291:
                if (str.equals("fb_download")) {
                    c = 5;
                    break;
                }
                break;
            case 1446515710:
                if (str.equals("fb_extract")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (TextUtils.isEmpty(this.a)) {
                    return SnapTubeLoggerManager.Instance.getValidCheckWrapper();
                }
                String h = og8.h(this.a, "unknown");
                String g = lo6.g(h, lo6.f(h));
                if (!TextUtils.isEmpty(g)) {
                    checkWrapperByTag = SnapTubeLoggerManager.Instance.getCheckWrapper(g);
                } else {
                    checkWrapperByTag = SnapTubeLoggerManager.Instance.getCheckWrapperByTag(h);
                }
                return checkWrapperByTag;
            case 1:
                return SnapTubeLoggerManager.Instance.getCheckWrapperByTag(this.b);
            case 2:
            case 5:
                if (TextUtils.isEmpty(this.a)) {
                    return null;
                }
                String str2 = this.a;
                if (!di2.v(str2)) {
                    return null;
                }
                return SnapTubeLoggerManager.Instance.getCheckWrapper(str2);
            case 3:
            case 4:
                String str3 = this.a;
                return SnapTubeLoggerManager.Instance.getCheckWrapper(lo6.g(str3, lo6.f(str3)));
            case 6:
                if (TextUtils.isEmpty(this.a)) {
                    return null;
                }
                String str4 = no6.b(this.a) + no6.d(this.a);
                if (!di2.v(str4)) {
                    return null;
                }
                return SnapTubeLoggerManager.Instance.getCheckWrapper(str4);
            default:
                ProductionEnv.throwExceptForDebugging(new IllegalStateException("error check wrapper tag"));
                return null;
        }
    }
}
