package o;

import android.content.Context;
import com.snaptube.extractor.pluginlib.utils.PluginContextUtil;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public class vh6 extends xw5 implements mf3 {
    public vh6(Class cls, Object obj, Map map) {
        super(cls, obj, map);
    }

    private static Map h() {
        HashMap hashMap = new HashMap();
        xw5.e(hashMap, "setEventName#String", String.class);
        xw5.e(hashMap, "setAction#String", String.class);
        xw5.e(hashMap, "setProperty#String", String.class, Object.class);
        xw5.e(hashMap, "reportEvent#", new Class[0]);
        return hashMap;
    }

    public static mf3 i(ClassLoader classLoader) {
        try {
            try {
                return j(classLoader.loadClass("com.snaptube.premium.log.ReportPropertyBuilder").newInstance());
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    public static mf3 j(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new vh6(cls, obj, xw5.g(cls, h()));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static mf3 k() {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return mf3.c;
        }
        mf3 i = i(appContext.getClassLoader());
        if (i == null) {
            return mf3.c;
        }
        return i;
    }

    @Override // o.mf3
    public void reportEvent() {
        try {
            f("reportEvent#", Void.class, null, new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // o.mf3
    public mf3 setAction(String str) {
        try {
            f("setAction#String", Object.class, null, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }

    @Override // o.mf3
    public mf3 setEventName(String str) {
        try {
            f("setEventName#String", Object.class, null, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }

    @Override // o.mf3
    public mf3 setProperty(String str, Object obj) {
        try {
            f("setProperty#String", Object.class, null, str, obj);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }
}
