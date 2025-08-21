package o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
/* loaded from: classes.dex */
public abstract class yc4 {
    public static final Map a = new HashMap();
    public static final byte[] b = {80, 75, 3, 4};

    public static boolean A(Context context) {
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            return true;
        }
        return false;
    }

    public static Boolean B(ud0 ud0Var) {
        try {
            ud0 peek = ud0Var.peek();
            for (byte b2 : b) {
                if (peek.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            peek.close();
            return Boolean.TRUE;
        } catch (Exception e) {
            ib4.b("Failed to check zip file header", e);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    public static /* synthetic */ void C(String str, AtomicBoolean atomicBoolean, Throwable th) {
        a.remove(str);
        atomicBoolean.set(true);
    }

    public static /* synthetic */ xd4 D(pc4 pc4Var) {
        return new xd4(pc4Var);
    }

    public static /* synthetic */ void E(String str, AtomicBoolean atomicBoolean, pc4 pc4Var) {
        a.remove(str);
        atomicBoolean.set(true);
    }

    public static /* synthetic */ xd4 H(WeakReference weakReference, Context context, int i, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return v(context, i, str);
    }

    public static /* synthetic */ xd4 I(Context context, String str, String str2) {
        xd4 c = yy3.d(context).c(str, str2);
        if (str2 != null && c.b() != null) {
            qc4.b().c(str2, (pc4) c.b());
        }
        return c;
    }

    public static String J(Context context, int i) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        if (A(context)) {
            str = "_night_";
        } else {
            str = "_day_";
        }
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    public static zd4 h(final String str, Callable callable) {
        final pc4 a2;
        if (str == null) {
            a2 = null;
        } else {
            a2 = qc4.b().a(str);
        }
        if (a2 != null) {
            return new zd4(new Callable() { // from class: o.uc4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    xd4 D;
                    D = yc4.D(pc4.this);
                    return D;
                }
            });
        }
        if (str != null) {
            Map map = a;
            if (map.containsKey(str)) {
                return (zd4) map.get(str);
            }
        }
        zd4 zd4Var = new zd4(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            zd4Var.d(new sd4() { // from class: o.vc4
                @Override // o.sd4
                public final void a(Object obj) {
                    yc4.E(str, atomicBoolean, (pc4) obj);
                }
            });
            zd4Var.c(new sd4() { // from class: o.wc4
                @Override // o.sd4
                public final void a(Object obj) {
                    yc4.C(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                a.put(str, zd4Var);
            }
        }
        return zd4Var;
    }

    public static rd4 i(pc4 pc4Var, String str) {
        for (rd4 rd4Var : pc4Var.j().values()) {
            if (rd4Var.b().equals(str)) {
                return rd4Var;
            }
        }
        return null;
    }

    public static zd4 j(Context context, String str) {
        return k(context, str, "asset_" + str);
    }

    public static zd4 k(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return h(str2, new Callable() { // from class: o.tc4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                xd4 m;
                m = yc4.m(applicationContext, str, str2);
                return m;
            }
        });
    }

    public static xd4 l(Context context, String str) {
        return m(context, str, "asset_" + str);
    }

    public static xd4 m(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return o(context.getAssets().open(str), str2);
            }
            return y(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new xd4((Throwable) e);
        }
    }

    public static zd4 n(final InputStream inputStream, final String str) {
        return h(str, new Callable() { // from class: o.sc4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                xd4 o2;
                o2 = yc4.o(inputStream, str);
                return o2;
            }
        });
    }

    public static xd4 o(InputStream inputStream, String str) {
        return p(inputStream, str, true);
    }

    public static xd4 p(InputStream inputStream, String str, boolean z) {
        try {
            return q(JsonReader.t(se5.d(se5.l(inputStream))), str);
        } finally {
            if (z) {
                zi8.c(inputStream);
            }
        }
    }

    public static xd4 q(JsonReader jsonReader, String str) {
        return r(jsonReader, str, true);
    }

    public static xd4 r(JsonReader jsonReader, String str, boolean z) {
        try {
            try {
                pc4 a2 = zc4.a(jsonReader);
                if (str != null) {
                    qc4.b().c(str, a2);
                }
                xd4 xd4Var = new xd4(a2);
                if (z) {
                    zi8.c(jsonReader);
                }
                return xd4Var;
            } catch (Exception e) {
                xd4 xd4Var2 = new xd4((Throwable) e);
                if (z) {
                    zi8.c(jsonReader);
                }
                return xd4Var2;
            }
        } catch (Throwable th) {
            if (z) {
                zi8.c(jsonReader);
            }
            throw th;
        }
    }

    public static zd4 s(Context context, int i) {
        return t(context, i, J(context, i));
    }

    public static zd4 t(Context context, final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return h(str, new Callable() { // from class: o.xc4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                xd4 H;
                H = yc4.H(weakReference, applicationContext, i, str);
                return H;
            }
        });
    }

    public static xd4 u(Context context, int i) {
        return v(context, i, J(context, i));
    }

    public static xd4 v(Context context, int i, String str) {
        try {
            ud0 d = se5.d(se5.l(context.getResources().openRawResource(i)));
            if (B(d).booleanValue()) {
                return y(new ZipInputStream(d.inputStream()), str);
            }
            return o(d.inputStream(), str);
        } catch (Resources.NotFoundException e) {
            return new xd4((Throwable) e);
        }
    }

    public static zd4 w(Context context, String str) {
        return x(context, str, "url_" + str);
    }

    public static zd4 x(final Context context, final String str, final String str2) {
        return h(str2, new Callable() { // from class: o.rc4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                xd4 I;
                I = yc4.I(context, str, str2);
                return I;
            }
        });
    }

    public static xd4 y(ZipInputStream zipInputStream, String str) {
        try {
            return z(zipInputStream, str);
        } finally {
            zi8.c(zipInputStream);
        }
    }

    public static xd4 z(ZipInputStream zipInputStream, String str) {
        String[] split;
        HashMap hashMap = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            pc4 pc4Var = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    pc4Var = (pc4) r(JsonReader.t(se5.d(se5.l(zipInputStream))), null, false).b();
                } else {
                    if (!name.contains(".png") && !name.contains(".webp") && !name.contains(".jpg") && !name.contains(".jpeg")) {
                        zipInputStream.closeEntry();
                    }
                    hashMap.put(name.split("/")[split.length - 1], BitmapFactory.decodeStream(zipInputStream));
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (pc4Var == null) {
                return new xd4((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                rd4 i = i(pc4Var, (String) entry.getKey());
                if (i != null) {
                    i.f(zi8.l((Bitmap) entry.getValue(), i.e(), i.c()));
                }
            }
            for (Map.Entry entry2 : pc4Var.j().entrySet()) {
                if (((rd4) entry2.getValue()).a() == null) {
                    return new xd4((Throwable) new IllegalStateException("There is no image for " + ((rd4) entry2.getValue()).b()));
                }
            }
            if (str != null) {
                qc4.b().c(str, pc4Var);
            }
            return new xd4(pc4Var);
        } catch (IOException e) {
            return new xd4((Throwable) e);
        }
    }
}
