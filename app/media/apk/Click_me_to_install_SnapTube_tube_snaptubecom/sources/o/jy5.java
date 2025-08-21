package o;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public class jy5 extends xw5 {
    public volatile vb2 g;
    public volatile dm8 h;

    public jy5(Class cls, Object obj, Map map) {
        super(cls, obj, map);
    }

    private static Map i() {
        HashMap hashMap = new HashMap();
        xw5.e(hashMap, "getExtractor#", new Class[0]);
        xw5.e(hashMap, "getExtractor#String", String.class);
        xw5.e(hashMap, "getVideoAudioMux#", new Class[0]);
        return hashMap;
    }

    public static jy5 k(ClassLoader classLoader, String str) {
        try {
            Class<?> loadClass = classLoader.loadClass(str);
            try {
                try {
                    return new jy5(loadClass, loadClass.newInstance(), xw5.g(loadClass, i()));
                } catch (NoSuchMethodException e) {
                    e.printStackTrace();
                    return null;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        } catch (ClassNotFoundException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public vb2 h() {
        vb2 vb2Var = this.g;
        if (this.g == null) {
            synchronized (this) {
                try {
                    if (this.g == null) {
                        vb2Var = vb2.i(f("getExtractor#", Object.class, null, new Object[0]));
                        this.g = vb2Var;
                    }
                } finally {
                }
            }
        }
        return vb2Var;
    }

    public dm8 j() {
        dm8 dm8Var = this.h;
        if (this.h == null) {
            synchronized (this) {
                try {
                    if (this.h == null) {
                        dm8Var = dm8.j(f("getVideoAudioMux#", Object.class, null, new Object[0]));
                        this.h = dm8Var;
                    }
                } finally {
                }
            }
        }
        return dm8Var;
    }
}
