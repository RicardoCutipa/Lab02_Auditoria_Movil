package com.google.android.gms.dynamite;

import a1.n;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.util.DynamiteApi;
import dalvik.system.DelegateLastClassLoader;
import i1.e;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class DynamiteModule {
    @GuardedBy("DynamiteModule.class")

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f430b = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: c  reason: collision with root package name */
    public static i1.c f431c = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: d  reason: collision with root package name */
    public static e f432d = null;
    @GuardedBy("DynamiteModule.class")
    public static String e = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: f  reason: collision with root package name */
    public static int f433f = -1;

    /* renamed from: g  reason: collision with root package name */
    public static final ThreadLocal<c> f434g = new ThreadLocal<>();

    /* renamed from: h  reason: collision with root package name */
    public static final com.google.android.gms.dynamite.a f435h = new com.google.android.gms.dynamite.a();

    /* renamed from: i  reason: collision with root package name */
    public static final com.google.android.gms.dynamite.b f436i = new com.google.android.gms.dynamite.b();

    /* renamed from: j  reason: collision with root package name */
    public static final com.google.android.gms.dynamite.c f437j = new com.google.android.gms.dynamite.c();

    /* renamed from: k  reason: collision with root package name */
    public static final com.google.android.gms.dynamite.d f438k = new com.google.android.gms.dynamite.d();

    /* renamed from: a  reason: collision with root package name */
    public final Context f439a;

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    @DynamiteApi
    /* loaded from: classes.dex */
    public static class DynamiteLoaderClassLoader {
        @GuardedBy("DynamiteLoaderClassLoader.class")
        public static ClassLoader sClassLoader;
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }

        public a(String str, Throwable th) {
            super(str, th);
        }
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public interface b {

        /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public int f440a = 0;

            /* renamed from: b  reason: collision with root package name */
            public int f441b = 0;

            /* renamed from: c  reason: collision with root package name */
            public int f442c = 0;
        }

        /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public interface InterfaceC0011b {
            int a(Context context, String str);

            int b(Context context, String str, boolean z5);
        }

        a a(Context context, String str, InterfaceC0011b interfaceC0011b);
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public Cursor f443a;
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public static class d implements b.InterfaceC0011b {

        /* renamed from: a  reason: collision with root package name */
        public final int f444a;

        public d(int i6) {
            this.f444a = i6;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.b.InterfaceC0011b
        public final int a(Context context, String str) {
            return this.f444a;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.b.InterfaceC0011b
        public final int b(Context context, String str, boolean z5) {
            return 0;
        }
    }

    public DynamiteModule(Context context) {
        n.g(context);
        this.f439a = context;
    }

    public static int a(Context context, String str) {
        String str2;
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(str.length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> loadClass = classLoader.loadClass(sb.toString());
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (!declaredField.get(null).equals(str)) {
                return 0;
            }
            return declaredField2.getInt(null);
        } catch (ClassNotFoundException unused) {
            StringBuilder sb2 = new StringBuilder(str.length() + 45);
            sb2.append("Local module descriptor class for ");
            sb2.append(str);
            sb2.append(" not found.");
            Log.w("DynamiteModule", sb2.toString());
            return 0;
        } catch (Exception e6) {
            String valueOf = String.valueOf(e6.getMessage());
            if (valueOf.length() != 0) {
                str2 = "Failed to load module descriptor class: ".concat(valueOf);
            } else {
                str2 = new String("Failed to load module descriptor class: ");
            }
            Log.e("DynamiteModule", str2);
            return 0;
        }
    }

    public static DynamiteModule c(Context context, b bVar, String str) {
        String str2;
        ThreadLocal<c> threadLocal = f434g;
        c cVar = threadLocal.get();
        c cVar2 = new c();
        threadLocal.set(cVar2);
        try {
            b.a a6 = bVar.a(context, str, f435h);
            int i6 = a6.f442c;
            if (i6 != 0 && ((i6 != -1 || a6.f440a != 0) && (i6 != 1 || a6.f441b != 0))) {
                if (i6 == -1) {
                    if (str.length() != 0) {
                        "Selected local version of ".concat(str);
                    }
                    DynamiteModule dynamiteModule = new DynamiteModule(context.getApplicationContext());
                    Cursor cursor = cVar2.f443a;
                    if (cursor != null) {
                        cursor.close();
                    }
                    threadLocal.set(cVar);
                    return dynamiteModule;
                } else if (i6 == 1) {
                    try {
                        DynamiteModule e6 = e(a6.f441b, context, str);
                        Cursor cursor2 = cVar2.f443a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(cVar);
                        return e6;
                    } catch (a e7) {
                        String valueOf = String.valueOf(e7.getMessage());
                        if (valueOf.length() != 0) {
                            str2 = "Failed to load remote module: ".concat(valueOf);
                        } else {
                            str2 = new String("Failed to load remote module: ");
                        }
                        Log.w("DynamiteModule", str2);
                        int i7 = a6.f440a;
                        if (i7 != 0 && bVar.a(context, str, new d(i7)).f442c == -1) {
                            if (str.length() != 0) {
                                "Selected local version of ".concat(str);
                            }
                            DynamiteModule dynamiteModule2 = new DynamiteModule(context.getApplicationContext());
                            Cursor cursor3 = cVar2.f443a;
                            if (cursor3 != null) {
                                cursor3.close();
                            }
                            f434g.set(cVar);
                            return dynamiteModule2;
                        }
                        throw new a("Remote load failed. No local fallback found.", e7);
                    }
                } else {
                    int i8 = a6.f442c;
                    StringBuilder sb = new StringBuilder(47);
                    sb.append("VersionPolicy returned invalid code:");
                    sb.append(i8);
                    throw new a(sb.toString());
                }
            }
            int i9 = a6.f440a;
            int i10 = a6.f441b;
            StringBuilder sb2 = new StringBuilder(91);
            sb2.append("No acceptable module found. Local version is ");
            sb2.append(i9);
            sb2.append(" and remote version is ");
            sb2.append(i10);
            sb2.append(".");
            throw new a(sb2.toString());
        } catch (Throwable th) {
            Cursor cursor4 = cVar2.f443a;
            if (cursor4 != null) {
                cursor4.close();
            }
            f434g.set(cVar);
            throw th;
        }
    }

    public static int d(Context context, String str, boolean z5) {
        Field declaredField;
        ClassLoader aVar;
        String str2;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f430b;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e6) {
                        String valueOf = String.valueOf(e6);
                        StringBuilder sb = new StringBuilder(valueOf.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(valueOf);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader != null) {
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else {
                                try {
                                    f(classLoader);
                                } catch (a unused) {
                                }
                                bool = Boolean.TRUE;
                            }
                        } else if ("com.google.android.gms".equals(context.getApplicationContext().getPackageName())) {
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        } else {
                            try {
                                int i6 = i(context, str, z5);
                                String str3 = e;
                                if (str3 != null && !str3.isEmpty()) {
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        aVar = new DelegateLastClassLoader(e, ClassLoader.getSystemClassLoader());
                                    } else {
                                        aVar = new i1.a(ClassLoader.getSystemClassLoader(), e);
                                    }
                                    f(aVar);
                                    declaredField.set(null, aVar);
                                    f430b = Boolean.TRUE;
                                    return i6;
                                }
                                return i6;
                            } catch (a unused2) {
                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                bool = Boolean.FALSE;
                            }
                        }
                        f430b = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return i(context, str, z5);
                    } catch (a e7) {
                        String valueOf2 = String.valueOf(e7.getMessage());
                        if (valueOf2.length() != 0) {
                            str2 = "Failed to retrieve remote module version: ".concat(valueOf2);
                        } else {
                            str2 = new String("Failed to retrieve remote module version: ");
                        }
                        Log.w("DynamiteModule", str2);
                        return 0;
                    }
                }
                return g(context, str, z5);
            }
        } catch (Throwable th) {
            try {
                n.g(context);
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public static DynamiteModule e(int i6, Context context, String str) {
        Boolean bool;
        h1.a o6;
        try {
            synchronized (DynamiteModule.class) {
                bool = f430b;
            }
            if (bool != null) {
                if (bool.booleanValue()) {
                    return h(i6, context, str);
                }
                i1.c j6 = j(context);
                if (j6 != null) {
                    if (j6.u() >= 2) {
                        o6 = j6.d(new h1.b(context), str, i6);
                    } else {
                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                        o6 = j6.o(new h1.b(context), str, i6);
                    }
                    if (h1.b.G(o6) != null) {
                        return new DynamiteModule((Context) h1.b.G(o6));
                    }
                    throw new a("Failed to load remote module.");
                }
                throw new a("Failed to create IDynamiteLoader.");
            }
            throw new a("Failed to determine which loading route to use.");
        } catch (RemoteException e6) {
            throw new a("Failed to load remote module.", e6);
        } catch (a e7) {
            throw e7;
        } catch (Throwable th) {
            try {
                n.g(context);
            } catch (Exception unused) {
            }
            throw new a("Failed to load remote module.", th);
        }
    }

    @GuardedBy("DynamiteModule.class")
    public static void f(ClassLoader classLoader) {
        e dVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                dVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof e) {
                    dVar = (e) queryLocalInterface;
                } else {
                    dVar = new i1.d(iBinder);
                }
            }
            f432d = dVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e6) {
            throw new a("Failed to instantiate dynamite loader", e6);
        }
    }

    public static int g(Context context, String str, boolean z5) {
        String str2;
        i1.c j6 = j(context);
        if (j6 == null) {
            return 0;
        }
        try {
            if (j6.u() >= 2) {
                return j6.j(new h1.b(context), str, z5);
            }
            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
            return j6.t(new h1.b(context), str, z5);
        } catch (RemoteException e6) {
            String valueOf = String.valueOf(e6.getMessage());
            if (valueOf.length() != 0) {
                str2 = "Failed to retrieve remote module version: ".concat(valueOf);
            } else {
                str2 = new String("Failed to retrieve remote module version: ");
            }
            Log.w("DynamiteModule", str2);
            return 0;
        }
    }

    public static DynamiteModule h(int i6, Context context, String str) {
        e eVar;
        boolean z5;
        Boolean valueOf;
        h1.a q6;
        synchronized (DynamiteModule.class) {
            eVar = f432d;
        }
        if (eVar != null) {
            c cVar = f434g.get();
            if (cVar != null && cVar.f443a != null) {
                Context applicationContext = context.getApplicationContext();
                Cursor cursor = cVar.f443a;
                new h1.b(null);
                synchronized (DynamiteModule.class) {
                    if (f433f >= 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    valueOf = Boolean.valueOf(z5);
                }
                if (valueOf.booleanValue()) {
                    q6 = eVar.e(new h1.b(applicationContext), str, i6, new h1.b(cursor));
                } else {
                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                    q6 = eVar.q(new h1.b(applicationContext), str, i6, new h1.b(cursor));
                }
                Context context2 = (Context) h1.b.G(q6);
                if (context2 != null) {
                    return new DynamiteModule(context2);
                }
                throw new a("Failed to get module context");
            }
            throw new a("No result cursor");
        }
        throw new a("DynamiteLoaderV2 was not cached.");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int i(android.content.Context r7, java.lang.String r8, boolean r9) {
        /*
            r0 = 0
            android.content.ContentResolver r1 = r7.getContentResolver()     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            if (r9 == 0) goto La
            java.lang.String r7 = "api_force_staging"
            goto Lc
        La:
            java.lang.String r7 = "api"
        Lc:
            int r9 = r7.length()     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            int r9 = r9 + 42
            int r2 = r8.length()     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            int r9 = r9 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            r2.<init>(r9)     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            java.lang.String r9 = "content://com.google.android.gms.chimera/"
            r2.append(r9)     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            r2.append(r7)     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            java.lang.String r7 = "/"
            r2.append(r7)     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            r2.append(r8)     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            java.lang.String r7 = r2.toString()     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            android.net.Uri r2 = android.net.Uri.parse(r7)     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r7 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> La6
            if (r7 == 0) goto L7f
            boolean r8 = r7.moveToFirst()     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
            if (r8 == 0) goto L7f
            r8 = 0
            int r8 = r7.getInt(r8)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
            if (r8 <= 0) goto L78
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r9 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r9)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
            r1 = 2
            java.lang.String r1 = r7.getString(r1)     // Catch: java.lang.Throwable -> L75
            com.google.android.gms.dynamite.DynamiteModule.e = r1     // Catch: java.lang.Throwable -> L75
            java.lang.String r1 = "loaderVersion"
            int r1 = r7.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L75
            if (r1 < 0) goto L63
            int r1 = r7.getInt(r1)     // Catch: java.lang.Throwable -> L75
            com.google.android.gms.dynamite.DynamiteModule.f433f = r1     // Catch: java.lang.Throwable -> L75
        L63:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L75
            java.lang.ThreadLocal<com.google.android.gms.dynamite.DynamiteModule$c> r9 = com.google.android.gms.dynamite.DynamiteModule.f434g     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
            java.lang.Object r9 = r9.get()     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
            com.google.android.gms.dynamite.DynamiteModule$c r9 = (com.google.android.gms.dynamite.DynamiteModule.c) r9     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
            if (r9 == 0) goto L78
            android.database.Cursor r1 = r9.f443a     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
            if (r1 != 0) goto L78
            r9.f443a = r7     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
            goto L79
        L75:
            r8 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L75
            throw r8     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
        L78:
            r0 = r7
        L79:
            if (r0 == 0) goto L7e
            r0.close()
        L7e:
            return r8
        L7f:
            java.lang.String r8 = "DynamiteModule"
            java.lang.String r9 = "Failed to retrieve remote module version."
            android.util.Log.w(r8, r9)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
            com.google.android.gms.dynamite.DynamiteModule$a r8 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
            java.lang.String r9 = "Failed to connect to dynamite module ContentResolver."
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
            throw r8     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L91
        L8e:
            r8 = move-exception
            r0 = r7
            goto La8
        L91:
            r8 = move-exception
            r0 = r7
            goto L98
        L94:
            r8 = r7
            goto La8
        L96:
            r7 = move-exception
            r8 = r7
        L98:
            boolean r7 = r8 instanceof com.google.android.gms.dynamite.DynamiteModule.a     // Catch: java.lang.Throwable -> La6
            if (r7 == 0) goto L9e
            throw r8     // Catch: java.lang.Throwable -> La6
        L9e:
            com.google.android.gms.dynamite.DynamiteModule$a r7 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> La6
            java.lang.String r9 = "V2 version check failed"
            r7.<init>(r9, r8)     // Catch: java.lang.Throwable -> La6
            throw r7     // Catch: java.lang.Throwable -> La6
        La6:
            r7 = move-exception
            goto L94
        La8:
            if (r0 == 0) goto Lad
            r0.close()
        Lad:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.i(android.content.Context, java.lang.String, boolean):int");
    }

    public static i1.c j(Context context) {
        String str;
        i1.c bVar;
        synchronized (DynamiteModule.class) {
            i1.c cVar = f431c;
            if (cVar != null) {
                return cVar;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    bVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    if (queryLocalInterface instanceof i1.c) {
                        bVar = (i1.c) queryLocalInterface;
                    } else {
                        bVar = new i1.b(iBinder);
                    }
                }
                if (bVar != null) {
                    f431c = bVar;
                    return bVar;
                }
            } catch (Exception e6) {
                String valueOf = String.valueOf(e6.getMessage());
                if (valueOf.length() != 0) {
                    str = "Failed to load IDynamiteLoader from GmsCore: ".concat(valueOf);
                } else {
                    str = new String("Failed to load IDynamiteLoader from GmsCore: ");
                }
                Log.e("DynamiteModule", str);
            }
            return null;
        }
    }

    public final IBinder b(String str) {
        String str2;
        try {
            return (IBinder) this.f439a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e6) {
            if (str.length() != 0) {
                str2 = "Failed to instantiate module class: ".concat(str);
            } else {
                str2 = new String("Failed to instantiate module class: ");
            }
            throw new a(str2, e6);
        }
    }
}
