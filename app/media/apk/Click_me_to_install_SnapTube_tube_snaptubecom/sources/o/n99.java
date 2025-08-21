package o;

import android.text.TextUtils;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.plugin.YouTubePlugin;
import com.snaptube.dataadapter.plugin.cache.PluginOnlineResourceManager;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes3.dex */
public class n99 extends z79 implements se3 {
    public final String e;
    public final ad f;

    public n99(Object obj, String str) {
        super(obj);
        load(z79.c);
        this.e = str;
        this.f = new ad();
        if (System.currentTimeMillis() - k11.a() > ah5.a()) {
            PluginOnlineResourceManager.getInstance().updateOnlinePreferences();
            k11.b();
        }
    }

    public static n99 l(IYouTubeDataAdapter iYouTubeDataAdapter, String str) {
        return new n99(iYouTubeDataAdapter, str);
    }

    @Override // o.sc3
    public void a(String str, String str2, Throwable th, String str3, long j) {
        String adapterErrMsg;
        if (!z35.B(GlobalConfig.getAppContext())) {
            c(str, str3, j, true);
        }
        if ("PLUGIN".equals(str3)) {
            adapterErrMsg = m(th);
        } else {
            adapterErrMsg = YouTubePlugin.getAdapterErrMsg(th);
        }
        this.f.g(str, str2, str3, adapterErrMsg, j, th);
    }

    @Override // o.sc3
    public void b(String str, String str2) {
        this.f.b(str, str2);
    }

    @Override // o.sc3
    public void c(String str, String str2, long j, boolean z) {
        this.f.c(str, str2, j, z);
    }

    @Override // o.z79, o.se3
    public boolean load(String str) {
        super.load(str);
        this.b = n(this.e, str);
        return true;
    }

    public String m(Throwable th) {
        Class<?> cls;
        try {
            cls = this.b.getClass().getClassLoader().loadClass(YouTubePlugin.class.getName());
        } catch (Throwable th2) {
            th2.printStackTrace();
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (String) cls.getMethod(YouTubePlugin.METHOD_GET_ERROR_MSG, Throwable.class).invoke(null, th);
        } catch (Throwable th3) {
            th3.printStackTrace();
            return null;
        }
    }

    public final Object n(String str, String str2) {
        Class h;
        if (TextUtils.isEmpty(str2) || (h = z79.h(str2, YouTubePlugin.class)) == null) {
            return null;
        }
        try {
            return h.getMethod(YouTubePlugin.METHOD_CRATE, Object.class, String.class).invoke(null, null, str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
