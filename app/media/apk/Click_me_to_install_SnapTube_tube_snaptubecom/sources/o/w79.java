package o;

import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.YouTubePlugin;
import com.snaptube.dataadapter.plugin.login.IYTWebViewSignInPlugin;
/* loaded from: classes3.dex */
public class w79 extends z79 implements se3 {
    public w79(Object obj) {
        super(obj);
        load(z79.c);
    }

    public static w79 l(IYTWebViewSignInPlugin iYTWebViewSignInPlugin) {
        return new w79(iYTWebViewSignInPlugin);
    }

    @Override // o.z79, o.se3
    public boolean load(String str) {
        super.load(str);
        this.b = m(str);
        return true;
    }

    public final Object m(String str) {
        Class h;
        if (TextUtils.isEmpty(str) || (h = z79.h(str, YouTubePlugin.class)) == null) {
            return null;
        }
        try {
            return h.getMethod("createWebViewSignInPlugin", null).invoke(null, null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // o.sc3
    public void b(String str, String str2) {
    }

    @Override // o.sc3
    public void c(String str, String str2, long j, boolean z) {
    }

    @Override // o.sc3
    public void a(String str, String str2, Throwable th, String str3, long j) {
    }
}
