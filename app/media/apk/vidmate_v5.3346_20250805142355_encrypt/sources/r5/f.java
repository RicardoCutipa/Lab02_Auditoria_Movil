package r5;

import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
/* compiled from: Java7Support.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f4321a;

    /* renamed from: b  reason: collision with root package name */
    public static Method f4322b;

    /* renamed from: c  reason: collision with root package name */
    public static Method f4323c;

    /* renamed from: d  reason: collision with root package name */
    public static Object f4324d;
    public static Object e;

    static {
        boolean z5 = true;
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            Class<?> loadClass = contextClassLoader.loadClass("java.nio.file.Files");
            Class<?> loadClass2 = contextClassLoader.loadClass("java.nio.file.Path");
            Class<?> loadClass3 = contextClassLoader.loadClass("java.nio.file.attribute.FileAttribute");
            Class<?> loadClass4 = contextClassLoader.loadClass("java.nio.file.LinkOption");
            f4322b = loadClass.getMethod("isSymbolicLink", loadClass2);
            loadClass.getMethod("delete", loadClass2);
            loadClass.getMethod("readSymbolicLink", loadClass2);
            Object newInstance = Array.newInstance(loadClass3, 0);
            e = newInstance;
            loadClass.getMethod("createSymbolicLink", loadClass2, loadClass2, newInstance.getClass());
            Object newInstance2 = Array.newInstance(loadClass4, 0);
            f4324d = newInstance2;
            loadClass.getMethod("exists", loadClass2, newInstance2.getClass());
            f4323c = File.class.getMethod("toPath", new Class[0]);
            loadClass2.getMethod("toFile", new Class[0]);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            z5 = false;
        }
        f4321a = z5;
    }
}
