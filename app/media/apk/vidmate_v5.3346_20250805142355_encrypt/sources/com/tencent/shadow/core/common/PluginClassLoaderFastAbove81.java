package com.tencent.shadow.core.common;

import dalvik.system.BaseDexClassLoader;
import dalvik.system.InMemoryDexClassLoader;
import java.io.File;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import r4.d;
import y4.f;
/* compiled from: PluginClassLoaderFastAbove81.kt */
/* loaded from: classes.dex */
public final class PluginClassLoaderFastAbove81 extends BaseDexClassLoader {
    private final String[] allHostWhiteList;
    private InMemoryDexClassLoader realyClassLoader;
    private final ClassLoader specialClassLoader;

    public PluginClassLoaderFastAbove81(ByteBuffer[] byteBufferArr, String str, File file, String str2, ClassLoader classLoader, ClassLoader classLoader2, String[] strArr) {
        super(str, file, str2, classLoader);
        this.specialClassLoader = classLoader2;
        String[] strArr2 = {"org.apache.commons.logging"};
        if (strArr != null) {
            this.allHostWhiteList = (String[]) d.T(strArr2, strArr);
        } else {
            this.allHostWhiteList = strArr2;
        }
        InMemoryDexClassLoader inMemoryDexClassLoader = new InMemoryDexClassLoader(byteBufferArr, classLoader);
        this.realyClassLoader = inMemoryDexClassLoader;
        setThisDexElements(inMemoryDexClassLoader);
    }

    private final Object getElements(Object obj) {
        try {
            Field declaredField = obj.getClass().getDeclaredField("dexElements");
            f.b(declaredField, "dexElements");
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private final Object getPathList(BaseDexClassLoader baseDexClassLoader) {
        try {
            Class<? super Object> superclass = baseDexClassLoader.getClass().getSuperclass();
            if (superclass != null) {
                Field declaredField = superclass.getDeclaredField("pathList");
                f.b(declaredField, "pathList");
                declaredField.setAccessible(true);
                return declaredField.get(baseDexClassLoader);
            }
            f.i();
            throw null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private final void setThisDexElements(BaseDexClassLoader baseDexClassLoader) {
        Object pathList = getPathList(this);
        Object pathList2 = getPathList(baseDexClassLoader);
        if (pathList2 != null) {
            Object elements = getElements(pathList2);
            if (pathList != null) {
                Field declaredField = pathList.getClass().getDeclaredField("dexElements");
                f.b(declaredField, "dexElements");
                declaredField.setAccessible(true);
                declaredField.set(pathList, elements);
                return;
            }
            f.i();
            throw null;
        }
        f.i();
        throw null;
    }

    public final InMemoryDexClassLoader getRealyClassLoader() {
        return this.realyClassLoader;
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
                        if (PluginClassLoader.Companion.inHost(str)) {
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

    public final void setRealyClassLoader(InMemoryDexClassLoader inMemoryDexClassLoader) {
        this.realyClassLoader = inMemoryDexClassLoader;
    }
}
