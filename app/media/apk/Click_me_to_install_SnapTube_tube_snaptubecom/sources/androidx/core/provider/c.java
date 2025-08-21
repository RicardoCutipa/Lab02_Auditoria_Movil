package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.core.provider.FontsContractCompat;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import o.fp2;
import o.je4;
import o.m31;
import o.mi6;
import o.oa8;
import o.xa7;
/* loaded from: classes.dex */
public abstract class c {
    public static final je4 a = new je4(16);
    public static final ExecutorService b = mi6.a("fonts-androidx", 10, 10000);
    public static final Object c = new Object();
    public static final xa7 d = new xa7();

    /* loaded from: classes.dex */
    public class a implements Callable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ fp2 c;
        public final /* synthetic */ int d;

        public a(String str, Context context, fp2 fp2Var, int i) {
            this.a = str;
            this.b = context;
            this.c = fp2Var;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public e call() {
            return c.c(this.a, this.b, this.c, this.d);
        }
    }

    /* loaded from: classes.dex */
    public class b implements m31 {
        public final /* synthetic */ androidx.core.provider.a a;

        public b(androidx.core.provider.a aVar) {
            this.a = aVar;
        }

        @Override // o.m31
        /* renamed from: a */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.a.b(eVar);
        }
    }

    /* renamed from: androidx.core.provider.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class CallableC0016c implements Callable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ fp2 c;
        public final /* synthetic */ int d;

        public CallableC0016c(String str, Context context, fp2 fp2Var, int i) {
            this.a = str;
            this.b = context;
            this.c = fp2Var;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public e call() {
            try {
                return c.c(this.a, this.b, this.c, this.d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* loaded from: classes.dex */
    public class d implements m31 {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // o.m31
        /* renamed from: a */
        public void accept(e eVar) {
            synchronized (c.c) {
                try {
                    xa7 xa7Var = c.d;
                    ArrayList arrayList = (ArrayList) xa7Var.get(this.a);
                    if (arrayList == null) {
                        return;
                    }
                    xa7Var.remove(this.a);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((m31) arrayList.get(i)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static String a(fp2 fp2Var, int i) {
        return fp2Var.d() + "-" + i;
    }

    public static int b(FontsContractCompat.a aVar) {
        int i = 1;
        if (aVar.c() != 0) {
            if (aVar.c() != 1) {
                return -3;
            }
            return -2;
        }
        FontsContractCompat.b[] b2 = aVar.b();
        if (b2 != null && b2.length != 0) {
            i = 0;
            for (FontsContractCompat.b bVar : b2) {
                int b3 = bVar.b();
                if (b3 != 0) {
                    if (b3 < 0) {
                        return -3;
                    }
                    return b3;
                }
            }
        }
        return i;
    }

    public static e c(String str, Context context, fp2 fp2Var, int i) {
        je4 je4Var = a;
        Typeface typeface = (Typeface) je4Var.get(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            FontsContractCompat.a e2 = androidx.core.provider.b.e(context, fp2Var, null);
            int b2 = b(e2);
            if (b2 != 0) {
                return new e(b2);
            }
            Typeface b3 = oa8.b(context, null, e2.b(), i);
            if (b3 != null) {
                je4Var.put(str, b3);
                return new e(b3);
            }
            return new e(-3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    public static Typeface d(Context context, fp2 fp2Var, int i, Executor executor, androidx.core.provider.a aVar) {
        String a2 = a(fp2Var, i);
        Typeface typeface = (Typeface) a.get(a2);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (c) {
            try {
                xa7 xa7Var = d;
                ArrayList arrayList = (ArrayList) xa7Var.get(a2);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                xa7Var.put(a2, arrayList2);
                CallableC0016c callableC0016c = new CallableC0016c(a2, context, fp2Var, i);
                if (executor == null) {
                    executor = b;
                }
                mi6.b(executor, callableC0016c, new d(a2));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface e(Context context, fp2 fp2Var, androidx.core.provider.a aVar, int i, int i2) {
        String a2 = a(fp2Var, i);
        Typeface typeface = (Typeface) a.get(a2);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        } else if (i2 == -1) {
            e c2 = c(a2, context, fp2Var, i);
            aVar.b(c2);
            return c2.a;
        } else {
            try {
                e eVar = (e) mi6.c(b, new a(a2, context, fp2Var, i), i2);
                aVar.b(eVar);
                return eVar.a;
            } catch (InterruptedException unused) {
                aVar.b(new e(-3));
                return null;
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class e {
        public final Typeface a;
        public final int b;

        public e(int i) {
            this.a = null;
            this.b = i;
        }

        public boolean a() {
            if (this.b == 0) {
                return true;
            }
            return false;
        }

        public e(Typeface typeface) {
            this.a = typeface;
            this.b = 0;
        }
    }
}
