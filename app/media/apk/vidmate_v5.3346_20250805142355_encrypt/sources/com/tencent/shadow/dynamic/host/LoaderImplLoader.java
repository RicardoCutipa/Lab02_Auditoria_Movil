package com.tencent.shadow.dynamic.host;

import android.content.Context;
import android.os.Build;
import com.tencent.shadow.core.common.BasePluginProcessService;
import com.tencent.shadow.core.common.InstalledApk;
import com.tencent.shadow.core.common.PluginClassLoader;
import com.tencent.shadow.core.common.PluginClassLoaderFastAbove81;
import com.tencent.shadow.core.common.PluginClassLoaderFastBelow81;
import com.tencent.shadow.core.manager.installplugin.SafeZipFile;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import r5.c;
import r5.e;
import s5.a;
import v3.d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class LoaderImplLoader extends ImplLoader {
    private static final String[] sInterfaces = new String[0];
    private static final String sLoaderFactoryImplClassName = "com.tencent.shadow.dynamic.loader.impl.LoaderFactoryImpl";

    /* JADX INFO: Access modifiers changed from: private */
    public BaseDexClassLoader newClassLoaderAndDoOdex(File file, File file2, InstalledApk installedApk) {
        File file3;
        String absolutePath = file.getAbsolutePath();
        if (Build.VERSION.SDK_INT < 29) {
            file3 = file2;
        } else {
            file3 = null;
        }
        PluginClassLoader pluginClassLoader = new PluginClassLoader(absolutePath, file3, installedApk.libraryPath, LoaderImplLoader.class.getClassLoader(), LoaderImplLoader.class.getClassLoader().getParent(), null);
        File file4 = new File(file2, "odexDone");
        if (!file4.exists()) {
            try {
                file4.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return pluginClassLoader;
    }

    @Override // com.tencent.shadow.dynamic.host.ImplLoader
    public String[] getCustomWhiteList() {
        return sInterfaces;
    }

    public ByteBuffer[] getDexFromApk(File file) {
        SafeZipFile safeZipFile;
        ZipEntry entry;
        ArrayList arrayList = new ArrayList();
        SafeZipFile safeZipFile2 = null;
        try {
            safeZipFile = new SafeZipFile(file);
        } catch (Exception unused) {
            safeZipFile = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            Iterator it = Arrays.asList("classes.dex", "classes2.dex", "classes3.dex", "classes4.dex", "classes5.dex").iterator();
            while (it.hasNext() && (entry = safeZipFile.getEntry((String) it.next())) != null) {
                InputStream inputStream = safeZipFile.getInputStream(entry);
                int i6 = e.f4320a;
                a aVar = new a();
                e.b(inputStream, aVar);
                arrayList.add(ByteBuffer.wrap(aVar.m()));
            }
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) arrayList.toArray(new ByteBuffer[0]);
            try {
                safeZipFile.close();
            } catch (IOException unused2) {
            }
            return byteBufferArr;
        } catch (Exception unused3) {
            if (safeZipFile != null) {
                try {
                    safeZipFile.close();
                } catch (IOException unused4) {
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            safeZipFile2 = safeZipFile;
            if (safeZipFile2 != null) {
                try {
                    safeZipFile2.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }

    public <T> T getInterface(BaseDexClassLoader baseDexClassLoader, Class<T> cls, String str) {
        try {
            return cls.cast(baseDexClassLoader.loadClass(str).newInstance());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e6) {
            e6.printStackTrace();
            return null;
        } catch (InstantiationException e7) {
            e7.printStackTrace();
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public PluginLoaderImpl load(final InstalledApk installedApk, String str, Context context, BasePluginProcessService.PPSOpt pPSOpt) {
        File file;
        final File file2;
        final File file3;
        String str2;
        final File file4;
        final File file5;
        String absolutePath;
        String str3;
        ClassLoader classLoader;
        ClassLoader parent;
        File file6;
        final File file7;
        final File file8 = new File(installedApk.apkFilePath);
        if (installedApk.oDexPath == null) {
            file = null;
        } else {
            file = new File(installedApk.oDexPath);
        }
        if (file != null) {
            c.f(file);
        }
        System.currentTimeMillis();
        boolean z5 = false;
        if (file != null) {
            z5 = new File(file, "odexDone").exists();
        }
        if (!pPSOpt.slowDex && !z5) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 < 27) {
                try {
                    absolutePath = file8.getAbsolutePath();
                    str3 = installedApk.libraryPath;
                    classLoader = LoaderImplLoader.class.getClassLoader();
                    parent = LoaderImplLoader.class.getClassLoader().getParent();
                    file6 = file;
                    file7 = file;
                    str2 = sLoaderFactoryImplClassName;
                } catch (Exception unused) {
                    file2 = file;
                    file3 = file8;
                    str2 = sLoaderFactoryImplClassName;
                } catch (Throwable th) {
                    th = th;
                    file4 = file;
                    file5 = file8;
                }
                try {
                    PluginClassLoaderFastBelow81 pluginClassLoaderFastBelow81 = new PluginClassLoaderFastBelow81(absolutePath, file6, str3, classLoader, parent, null);
                    PluginLoaderImpl buildLoader = ((LoaderFactory) getInterface(pluginClassLoaderFastBelow81, LoaderFactory.class, str2)).buildLoader(str, context, pPSOpt, pluginClassLoaderFastBelow81);
                    if (pPSOpt.doOdex) {
                        d.i(20L, TimeUnit.SECONDS).f(n4.a.f3218b).g(new z3.c<Long>() { // from class: com.tencent.shadow.dynamic.host.LoaderImplLoader.1
                            @Override // z3.c
                            public void accept(Long l6) {
                                LoaderImplLoader.this.newClassLoaderAndDoOdex(file8, file7, installedApk);
                            }
                        });
                    }
                    return buildLoader;
                } catch (Exception unused2) {
                    file3 = file8;
                    file2 = file7;
                    if (pPSOpt.doOdex) {
                        d.i(20L, TimeUnit.SECONDS).f(n4.a.f3218b).g(new z3.c<Long>() { // from class: com.tencent.shadow.dynamic.host.LoaderImplLoader.1
                            @Override // z3.c
                            public void accept(Long l6) {
                                LoaderImplLoader.this.newClassLoaderAndDoOdex(file3, file2, installedApk);
                            }
                        });
                    }
                    BaseDexClassLoader newClassLoaderAndDoOdex = newClassLoaderAndDoOdex(file3, file2, installedApk);
                    return ((LoaderFactory) getInterface(newClassLoaderAndDoOdex, LoaderFactory.class, str2)).buildLoader(str, context, pPSOpt, newClassLoaderAndDoOdex);
                } catch (Throwable th2) {
                    th = th2;
                    file5 = file8;
                    file4 = file7;
                    if (pPSOpt.doOdex) {
                        d.i(20L, TimeUnit.SECONDS).f(n4.a.f3218b).g(new z3.c<Long>() { // from class: com.tencent.shadow.dynamic.host.LoaderImplLoader.1
                            @Override // z3.c
                            public void accept(Long l6) {
                                LoaderImplLoader.this.newClassLoaderAndDoOdex(file5, file4, installedApk);
                            }
                        });
                    }
                    throw th;
                }
            }
            file2 = file;
            file3 = file8;
            str2 = sLoaderFactoryImplClassName;
            if (i6 >= 27) {
                try {
                    PluginClassLoaderFastAbove81 pluginClassLoaderFastAbove81 = new PluginClassLoaderFastAbove81(getDexFromApk(file3), "", null, installedApk.libraryPath, LoaderImplLoader.class.getClassLoader(), LoaderImplLoader.class.getClassLoader().getParent(), null);
                    PluginLoaderImpl buildLoader2 = ((LoaderFactory) getInterface(pluginClassLoaderFastAbove81, LoaderFactory.class, str2)).buildLoader(str, context, pPSOpt, pluginClassLoaderFastAbove81);
                    if (pPSOpt.doOdex) {
                        d.i(20L, TimeUnit.SECONDS).f(n4.a.f3218b).g(new z3.c<Long>() { // from class: com.tencent.shadow.dynamic.host.LoaderImplLoader.2
                            @Override // z3.c
                            public void accept(Long l6) {
                                LoaderImplLoader.this.newClassLoaderAndDoOdex(file3, file2, installedApk);
                            }
                        });
                    }
                    return buildLoader2;
                } catch (Exception unused3) {
                    if (pPSOpt.doOdex) {
                        d.i(20L, TimeUnit.SECONDS).f(n4.a.f3218b).g(new z3.c<Long>() { // from class: com.tencent.shadow.dynamic.host.LoaderImplLoader.2
                            @Override // z3.c
                            public void accept(Long l6) {
                                LoaderImplLoader.this.newClassLoaderAndDoOdex(file3, file2, installedApk);
                            }
                        });
                    }
                } catch (Throwable th3) {
                    if (pPSOpt.doOdex) {
                        d.i(20L, TimeUnit.SECONDS).f(n4.a.f3218b).g(new z3.c<Long>() { // from class: com.tencent.shadow.dynamic.host.LoaderImplLoader.2
                            @Override // z3.c
                            public void accept(Long l6) {
                                LoaderImplLoader.this.newClassLoaderAndDoOdex(file3, file2, installedApk);
                            }
                        });
                    }
                    throw th3;
                }
            }
        } else {
            file2 = file;
            file3 = file8;
            str2 = sLoaderFactoryImplClassName;
        }
        BaseDexClassLoader newClassLoaderAndDoOdex2 = newClassLoaderAndDoOdex(file3, file2, installedApk);
        return ((LoaderFactory) getInterface(newClassLoaderAndDoOdex2, LoaderFactory.class, str2)).buildLoader(str, context, pPSOpt, newClassLoaderAndDoOdex2);
    }
}
