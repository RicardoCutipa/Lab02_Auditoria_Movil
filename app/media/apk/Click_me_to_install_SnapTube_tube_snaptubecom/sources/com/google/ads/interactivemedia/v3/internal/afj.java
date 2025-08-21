package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
/* loaded from: classes2.dex */
public class afj extends afi {
    private static Method c = null;
    private static Method d = null;
    private static Method e = null;
    private static Method f = null;
    private static Method g = null;
    private static Method h = null;
    private static Method i = null;
    private static Method j = null;
    private static Method k = null;
    private static Method l = null;
    private static Method m = null;
    private static Method n = null;

    /* renamed from: o  reason: collision with root package name */
    private static Method f130o = null;
    private static String p = null;
    private static String q = null;
    private static String r = null;
    private static long s = 0;
    private static afq t = null;
    private static boolean u = false;

    public afj(Context context, afo afoVar, afp afpVar) {
        super(context, afoVar, afpVar);
    }

    public static synchronized void a(String str, Context context, afo afoVar) {
        File file;
        synchronized (afj.class) {
            try {
                if (!u) {
                    try {
                        afq afqVar = new afq(afoVar, null);
                        t = afqVar;
                        p = str;
                        try {
                            byte[] a = afqVar.a(qi.f());
                            byte[] a2 = t.a(a, qi.g());
                            File cacheDir = context.getCacheDir();
                            if (cacheDir == null && (cacheDir = context.getDir("dex", 0)) == null) {
                                throw new afk();
                            }
                            File createTempFile = File.createTempFile(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, ".jar", cacheDir);
                            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                            fileOutputStream.write(a2, 0, a2.length);
                            fileOutputStream.close();
                            if (createTempFile != null) {
                                try {
                                    createTempFile.setReadOnly();
                                } catch (Throwable th) {
                                    th = th;
                                    file = createTempFile;
                                    String name = file.getName();
                                    file.delete();
                                    new File(cacheDir, name.replace(".jar", ".dex")).delete();
                                    throw th;
                                }
                            }
                            DexClassLoader dexClassLoader = new DexClassLoader(createTempFile.getAbsolutePath(), cacheDir.getAbsolutePath(), null, context.getClassLoader());
                            Class<?> loadClass = dexClassLoader.loadClass(b(a, qi.p()));
                            Class<?> loadClass2 = dexClassLoader.loadClass(b(a, qi.D()));
                            Class<?> loadClass3 = dexClassLoader.loadClass(b(a, qi.x()));
                            Class<?> loadClass4 = dexClassLoader.loadClass(b(a, qi.t()));
                            Class<?> loadClass5 = dexClassLoader.loadClass(b(a, qi.F()));
                            Class<?> loadClass6 = dexClassLoader.loadClass(b(a, qi.r()));
                            Class<?> loadClass7 = dexClassLoader.loadClass(b(a, qi.B()));
                            Class<?> loadClass8 = dexClassLoader.loadClass(b(a, qi.z()));
                            Class<?> loadClass9 = dexClassLoader.loadClass(b(a, qi.n()));
                            Class<?> loadClass10 = dexClassLoader.loadClass(b(a, qi.l()));
                            Class<?> loadClass11 = dexClassLoader.loadClass(b(a, qi.j()));
                            File file2 = cacheDir;
                            try {
                                Class<?> loadClass12 = dexClassLoader.loadClass(b(a, qi.v()));
                                file = createTempFile;
                                try {
                                    Class<?> loadClass13 = dexClassLoader.loadClass(b(a, qi.h()));
                                    c = loadClass.getMethod(b(a, qi.q()), null);
                                    d = loadClass2.getMethod(b(a, qi.E()), null);
                                    e = loadClass3.getMethod(b(a, qi.y()), null);
                                    f = loadClass4.getMethod(b(a, qi.u()), Context.class);
                                    g = loadClass5.getMethod(b(a, qi.G()), MotionEvent.class, DisplayMetrics.class);
                                    h = loadClass6.getMethod(b(a, qi.s()), Context.class);
                                    i = loadClass7.getMethod(b(a, qi.C()), Context.class);
                                    j = loadClass8.getMethod(b(a, qi.A()), Context.class);
                                    k = loadClass9.getMethod(b(a, qi.o()), Context.class);
                                    l = loadClass10.getMethod(b(a, qi.m()), Context.class);
                                    m = loadClass11.getMethod(b(a, qi.k()), Context.class);
                                    n = loadClass12.getMethod(b(a, qi.w()), Context.class);
                                    f130o = loadClass13.getMethod(b(a, qi.i()), Context.class);
                                    String name2 = file.getName();
                                    file.delete();
                                    new File(file2, name2.replace(".jar", ".dex")).delete();
                                    s = b().longValue();
                                    u = true;
                                } catch (Throwable th2) {
                                    th = th2;
                                    cacheDir = file2;
                                    String name3 = file.getName();
                                    file.delete();
                                    new File(cacheDir, name3.replace(".jar", ".dex")).delete();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                cacheDir = file2;
                                file = createTempFile;
                                String name32 = file.getName();
                                file.delete();
                                new File(cacheDir, name32.replace(".jar", ".dex")).delete();
                                throw th;
                            }
                        } catch (afr e2) {
                            throw new afk(e2);
                        } catch (FileNotFoundException e3) {
                            throw new afk(e3);
                        } catch (IOException e4) {
                            throw new afk(e4);
                        } catch (ClassNotFoundException e5) {
                            throw new afk(e5);
                        } catch (NoSuchMethodException e6) {
                            throw new afk(e6);
                        } catch (NullPointerException e7) {
                            throw new afk(e7);
                        }
                    } catch (afk unused) {
                    } catch (UnsupportedOperationException unused2) {
                    }
                }
            } finally {
            }
        }
    }

    private static Long b() throws afk {
        Method method = c;
        if (method != null) {
            try {
                return (Long) method.invoke(null, null);
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    private static String c() throws afk {
        Method method = e;
        if (method != null) {
            try {
                return (String) method.invoke(null, null);
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    public static String d(Context context) throws afk {
        Method method = h;
        if (method != null) {
            try {
                String str = (String) method.invoke(null, context);
                if (str != null) {
                    return str;
                }
                throw new afk();
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    private static String e(Context context) throws afk {
        Method method = l;
        if (method != null) {
            try {
                return (String) method.invoke(null, context);
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    private static Long f(Context context) throws afk {
        Method method = m;
        if (method != null) {
            try {
                return (Long) method.invoke(null, context);
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    private static ArrayList<Long> g(Context context) throws afk {
        Method method = j;
        if (method != null) {
            try {
                ArrayList<Long> arrayList = (ArrayList) method.invoke(null, context);
                if (arrayList != null && arrayList.size() == 2) {
                    return arrayList;
                }
                throw new afk();
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    private static int[] h(Context context) throws afk {
        Method method = k;
        if (method != null) {
            try {
                return (int[]) method.invoke(null, context);
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    private static int i(Context context) throws afk {
        Method method = n;
        if (method != null) {
            try {
                return ((Integer) method.invoke(null, context)).intValue();
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    private static int j(Context context) throws afk {
        Method method = f130o;
        if (method != null) {
            try {
                return ((Integer) method.invoke(null, context)).intValue();
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    private static String b(Context context, afo afoVar) throws afk {
        String str = r;
        if (str != null) {
            return str;
        }
        Method method = i;
        if (method != null) {
            try {
                ByteBuffer byteBuffer = (ByteBuffer) method.invoke(null, context);
                if (byteBuffer != null) {
                    String a = afoVar.a(byteBuffer.array(), true);
                    r = a;
                    return a;
                }
                throw new afk();
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.afi
    public final void c(Context context) {
        try {
            try {
                a(2, a());
            } catch (afk unused) {
            }
            try {
                a(1, c());
            } catch (afk unused2) {
            }
            try {
                a(25, b().longValue());
            } catch (afk unused3) {
            }
            try {
                ArrayList<Long> a = a((MotionEvent) null, this.a);
                a(14, a.get(0).longValue());
                a(15, a.get(1).longValue());
                if (a.size() >= 3) {
                    a(16, a.get(2).longValue());
                }
            } catch (afk unused4) {
            }
            try {
                a(34, e(context));
            } catch (afk unused5) {
            }
            a(35, f(context).longValue());
        } catch (afk | IOException unused6) {
        }
    }

    private static Long d() throws afk {
        Method method = d;
        if (method != null) {
            try {
                return (Long) method.invoke(null, null);
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    private static String b(byte[] bArr, String str) throws afk {
        try {
            return new String(t.a(bArr, str), "UTF-8");
        } catch (afr e2) {
            throw new afk(e2);
        } catch (UnsupportedEncodingException e3) {
            throw new afk(e3);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.afi
    public void b(Context context) {
        try {
            try {
                a(1, c());
            } catch (afk | IOException unused) {
                return;
            }
        } catch (afk unused2) {
        }
        try {
            a(2, a());
        } catch (afk unused3) {
        }
        try {
            long longValue = b().longValue();
            a(25, longValue);
            long j2 = s;
            if (j2 != 0) {
                a(17, longValue - j2);
                a(23, s);
            }
        } catch (afk unused4) {
        }
        try {
            ArrayList<Long> g2 = g(context);
            a(31, g2.get(0).longValue());
            a(32, g2.get(1).longValue());
        } catch (afk unused5) {
        }
        try {
            a(33, d().longValue());
        } catch (afk unused6) {
        }
        try {
            a(27, a(context, this.b));
        } catch (afk unused7) {
        }
        try {
            a(29, b(context, this.b));
        } catch (afk unused8) {
        }
        try {
            int[] h2 = h(context);
            a(5, h2[0]);
            a(6, h2[1]);
        } catch (afk unused9) {
        }
        try {
            a(12, i(context));
        } catch (afk unused10) {
        }
        try {
            a(3, j(context));
        } catch (afk unused11) {
        }
        try {
            a(34, e(context));
        } catch (afk unused12) {
        }
        a(35, f(context).longValue());
    }

    private static String a() throws afk {
        String str = p;
        if (str != null) {
            return str;
        }
        throw new afk();
    }

    private static ArrayList<Long> a(MotionEvent motionEvent, DisplayMetrics displayMetrics) throws afk {
        Method method = g;
        if (method != null && motionEvent != null) {
            try {
                return (ArrayList) method.invoke(null, motionEvent, displayMetrics);
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }

    private static String a(Context context, afo afoVar) throws afk {
        String str = q;
        if (str != null) {
            return str;
        }
        Method method = f;
        if (method != null) {
            try {
                ByteBuffer byteBuffer = (ByteBuffer) method.invoke(null, context);
                if (byteBuffer != null) {
                    String a = afoVar.a(byteBuffer.array(), true);
                    q = a;
                    return a;
                }
                throw new afk();
            } catch (IllegalAccessException e2) {
                throw new afk(e2);
            } catch (InvocationTargetException e3) {
                throw new afk(e3);
            }
        }
        throw new afk();
    }
}
