package com.tencent.shadow.core.common;

import android.os.Build;
import dalvik.system.BaseDexClassLoader;
import e5.g;
import java.io.File;
import r4.d;
import y4.e;
import y4.f;
/* compiled from: PluginClassLoader.kt */
/* loaded from: classes.dex */
public final class PluginClassLoader extends BaseDexClassLoader {
    public static final Companion Companion = new Companion(null);
    private final String[] allHostWhiteList;
    private final ClassLoader specialClassLoader;

    /* compiled from: PluginClassLoader.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final boolean inHost(String str) {
            if ((!g.z(str, "com.tencent.s") || (!g.z(str, "com.tencent.shadow.core.") && ((!g.z(str, "com.tencent.shadow.dynamic.") || str.equals("com.tencent.shadow.dynamic.loader.impl.CoreLoaderFactoryImpl")) && !g.z(str, "com.tencent.shadow.sample.host.lib.")))) && ((Build.VERSION.SDK_INT < 28 || (!g.z(str, "org.apache.http") && !g.z(str, "android.net.http"))) && !g.z(str, "com.nemo.vidmate.MyApplication") && !g.z(str, "a.a.bc"))) {
                return false;
            }
            return true;
        }
    }

    public PluginClassLoader(String str, File file, String str2, ClassLoader classLoader, ClassLoader classLoader2, String[] strArr) {
        super(str, file, str2, classLoader);
        this.specialClassLoader = classLoader2;
        String[] strArr2 = {"org.apache.commons.logging"};
        if (strArr != null) {
            this.allHostWhiteList = (String[]) d.T(strArr2, strArr);
        } else {
            this.allHostWhiteList = strArr2;
        }
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z5) {
        Class<?> findClass;
        Class<?> findLoadedClass = findLoadedClass(str);
        if (findLoadedClass == null) {
            try {
                findClass = findClass(str);
            } catch (ClassNotFoundException e) {
                e = e;
            }
            if (findClass != null) {
                findLoadedClass = findClass;
                e = null;
                if (findLoadedClass == null) {
                    try {
                        if (Companion.inHost(str)) {
                            findLoadedClass = super.loadClass(str, z5);
                            if (findLoadedClass == null) {
                                f.i();
                                throw null;
                            }
                        } else {
                            ClassLoader classLoader = this.specialClassLoader;
                            if (classLoader != null) {
                                findLoadedClass = classLoader.loadClass(str);
                                if (findLoadedClass == null) {
                                    f.i();
                                    throw null;
                                }
                            } else {
                                f.i();
                                throw null;
                            }
                        }
                    } catch (ClassNotFoundException e6) {
                        e6.addSuppressed(e);
                        throw e6;
                    }
                }
            } else {
                f.i();
                throw null;
            }
        }
        if (z5) {
            resolveClass(findLoadedClass);
        }
        return findLoadedClass;
    }
}
