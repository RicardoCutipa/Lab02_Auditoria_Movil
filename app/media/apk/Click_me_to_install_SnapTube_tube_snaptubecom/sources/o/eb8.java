package o;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
/* loaded from: classes4.dex */
public class eb8 {
    public static String a;
    public static AtomicLong b = new AtomicLong();

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            eb8.n();
            eb8.r(this.a, this.b);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Context c;

        public b(String str, String str2, Context context) {
            this.a = str;
            this.b = str2;
            this.c = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.b)) {
                PreferenceManager.getDefaultSharedPreferences(this.c).edit().putString(this.a, this.b).apply();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements cc3 {
        @Override // o.cc3
        public void a(Exception exc) {
            if (!(exc instanceof FileNotFoundException)) {
                ProductionEnv.logException("GetUdidException", exc);
            }
        }
    }

    public static void b(Context context, String str) {
        c(context, "udid", str);
        a = null;
    }

    public static void c(Context context, String str, String str2) {
        o18.h(new b(str, str2, context));
    }

    public static void d(Context context, String str) {
        o18.h(new a(context, str));
    }

    public static void e(Context context, String str) {
        c(context, "udid_time", str);
    }

    public static String f(String str, String str2) {
        boolean z;
        try {
            z = vv7.g0();
        } catch (Exception e) {
            e.printStackTrace();
            z = false;
        }
        if (z) {
            return GlobalConfig.getAppContext().getExternalFilesDir(null) + "/" + str + "/.config/" + str2;
        }
        return "";
    }

    public static String g(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        synchronized (eb8.class) {
            try {
                if (fk5.b()) {
                    String e = ng4.e(String.valueOf(System.currentTimeMillis()));
                    a = e;
                    return e;
                }
                String c2 = cb8.a.c(context, new c(), false);
                a = c2;
                return c2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static lc8 h(Context context, boolean z) {
        long o2;
        boolean z2 = false;
        if (b.get() != 0) {
            return new lc8(b.get(), false);
        }
        if (z) {
            long o3 = o(l(context));
            o2 = o(m(context));
            int i = (o3 > 0L ? 1 : (o3 == 0L ? 0 : -1));
            if (i != 0 && o2 != 0) {
                if (o3 != o2) {
                    o2 = Math.min(o3, o2);
                }
            } else {
                if (i == 0) {
                    o3 = o2;
                }
                o2 = o3;
            }
            z2 = true;
        } else {
            o2 = o(m(context));
        }
        b.compareAndSet(0L, o2);
        return new lc8(b.get(), z2);
    }

    public static String i() {
        return f(SnaptubeNativeAdModel.NETWORK_NAME, ".udid_time");
    }

    public static String j(Context context, String str) {
        BufferedReader bufferedReader;
        String str2;
        if (!TextUtils.isEmpty(str) && di2.v(str)) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    try {
                        bufferedReader = new BufferedReader(new FileReader(str));
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (FileNotFoundException e) {
                    e = e;
                } catch (IOException e2) {
                    e = e2;
                } catch (Exception e3) {
                    e = e3;
                } catch (OutOfMemoryError e4) {
                    e = e4;
                }
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            try {
                String readLine = bufferedReader.readLine();
                if (TextUtils.isEmpty(readLine)) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                    return "";
                }
                String[] split = readLine.split("\t");
                if (split.length >= 2) {
                    String A = vv7.A(context);
                    if (TextUtils.isEmpty(A)) {
                        if (TextUtils.isEmpty(split[1]) && !TextUtils.isEmpty(split[0])) {
                            str2 = split[0];
                            readLine = str2;
                        }
                        readLine = "";
                    } else {
                        if (split[1].equals(km1.d(A)) && !TextUtils.isEmpty(split[0])) {
                            str2 = split[0];
                            readLine = str2;
                        }
                        readLine = "";
                    }
                }
                ProductionEnv.debugLog("UDIDUtil", "loadStringFromFS " + str + ", ret =" + readLine);
                try {
                    bufferedReader.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
                return readLine;
            } catch (FileNotFoundException e8) {
                e = e8;
                bufferedReader2 = bufferedReader;
                ProductionEnv.errorLog("UDIDUtil", "loadStringFromFS file not found " + e.toString());
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                return "";
            } catch (IOException e9) {
                e = e9;
                bufferedReader2 = bufferedReader;
                ProductionEnv.errorLog("UDIDUtil", "loadStringFromFS IO exception = " + e.toString());
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                return "";
            } catch (Exception e10) {
                e = e10;
                bufferedReader2 = bufferedReader;
                ProductionEnv.errorLog("UDIDUtil", "loadStringFromFS e = " + e.toString());
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                return "";
            } catch (OutOfMemoryError e11) {
                e = e11;
                bufferedReader2 = bufferedReader;
                e.printStackTrace();
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                return "";
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
                throw th;
            }
        }
        return "";
    }

    public static String k(Context context, String str) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(str, "");
    }

    public static String l(Context context) {
        return j(context, i());
    }

    public static String m(Context context) {
        return k(context, "udid_time");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void n() {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.eb8.n():void");
    }

    public static long o(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static void p(Context context, String str, String str2) {
        StringBuilder sb;
        if (!TextUtils.isEmpty(str2)) {
            File file = new File(str2);
            file.getParentFile().mkdirs();
            BufferedWriter bufferedWriter = null;
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    String A = vv7.A(context);
                    sb2.append(str);
                    if (!TextUtils.isEmpty(A)) {
                        String d = km1.d(A);
                        if (!TextUtils.isEmpty(d)) {
                            sb2.append("\t");
                            sb2.append(d);
                        }
                    }
                    bufferedWriter2.write(sb2.toString());
                    ProductionEnv.errorLog("UDIDUtil", "saveStringToFS " + str + " , file path = " + str2 + " , success.");
                    try {
                        bufferedWriter2.close();
                    } catch (IOException e) {
                        e = e;
                        sb = new StringBuilder();
                        sb.append("close stream e = ");
                        sb.append(e.toString());
                        ProductionEnv.errorLog("UDIDUtil", sb.toString());
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    try {
                        ProductionEnv.errorLog("UDIDUtil", "save string to fs e = " + th.toString());
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e2) {
                                e = e2;
                                sb = new StringBuilder();
                                sb.append("close stream e = ");
                                sb.append(e.toString());
                                ProductionEnv.errorLog("UDIDUtil", sb.toString());
                            }
                        }
                    } catch (Throwable th2) {
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e3) {
                                ProductionEnv.errorLog("UDIDUtil", "close stream e = " + e3.toString());
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public static void q(Context context, long j) {
        if (j != 0) {
            b.set(j);
            String valueOf = String.valueOf(b);
            e(context, valueOf);
            d(context, valueOf);
        }
    }

    public static void r(Context context, String str) {
        p(context, str, i());
    }
}
