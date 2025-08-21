package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes.dex */
public final class t15 {
    public final Context a;
    public final Intent b;
    public NavGraph c;
    public final List d;
    public Bundle e;

    /* loaded from: classes.dex */
    public static final class a {
        public final int a;
        public final Bundle b;

        public a(int i, Bundle bundle) {
            this.a = i;
            this.b = bundle;
        }

        public final Bundle a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }
    }

    public t15(Context context) {
        Intent launchIntentForPackage;
        cr3.f(context, "context");
        this.a = context;
        if (context instanceof Activity) {
            launchIntentForPackage = new Intent(context, context.getClass());
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
            }
        }
        launchIntentForPackage.addFlags(268468224);
        this.b = launchIntentForPackage;
        this.d = new ArrayList();
    }

    public static /* synthetic */ t15 g(t15 t15Var, int i, Bundle bundle, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            bundle = null;
        }
        return t15Var.f(i, bundle);
    }

    public final t15 a(int i, Bundle bundle) {
        this.d.add(new a(i, bundle));
        if (this.c != null) {
            h();
        }
        return this;
    }

    public final zy7 b() {
        if (this.c != null) {
            if (!this.d.isEmpty()) {
                c();
                zy7 b = zy7.e(this.a).b(new Intent(this.b));
                cr3.e(b, "create(context)\n        …rentStack(Intent(intent))");
                int g = b.g();
                int i = 0;
                while (i < g) {
                    int i2 = i + 1;
                    Intent f = b.f(i);
                    if (f != null) {
                        f.putExtra("android-support-nav:controller:deepLinkIntent", this.b);
                    }
                    i = i2;
                }
                return b;
            }
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link".toString());
        }
        throw new IllegalStateException("You must call setGraph() before constructing the deep link".toString());
    }

    public final void c() {
        ArrayList arrayList = new ArrayList();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        NavDestination navDestination = null;
        for (a aVar : this.d) {
            int b = aVar.b();
            Bundle a2 = aVar.a();
            NavDestination d = d(b);
            if (d != null) {
                int[] f = d.f(navDestination);
                int length = f.length;
                int i = 0;
                while (i < length) {
                    int i2 = f[i];
                    i++;
                    arrayList.add(Integer.valueOf(i2));
                    arrayList2.add(a2);
                }
                navDestination = d;
            } else {
                String b2 = NavDestination.j.b(this.a, b);
                throw new IllegalArgumentException("Navigation destination " + b2 + " cannot be found in the navigation graph " + this.c);
            }
        }
        this.b.putExtra("android-support-nav:controller:deepLinkIds", CollectionsKt___CollectionsKt.I0(arrayList));
        this.b.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList2);
    }

    public final NavDestination d(int i) {
        kotlin.collections.c cVar = new kotlin.collections.c();
        NavGraph navGraph = this.c;
        cr3.c(navGraph);
        cVar.add(navGraph);
        while (!cVar.isEmpty()) {
            NavDestination navDestination = (NavDestination) cVar.removeFirst();
            if (navDestination.k() == i) {
                return navDestination;
            }
            if (navDestination instanceof NavGraph) {
                Iterator it2 = ((NavGraph) navDestination).iterator();
                while (it2.hasNext()) {
                    cVar.add((NavDestination) it2.next());
                }
            }
        }
        return null;
    }

    public final t15 e(Bundle bundle) {
        this.e = bundle;
        this.b.putExtra("android-support-nav:controller:deepLinkExtras", bundle);
        return this;
    }

    public final t15 f(int i, Bundle bundle) {
        this.d.clear();
        this.d.add(new a(i, bundle));
        if (this.c != null) {
            h();
        }
        return this;
    }

    public final void h() {
        for (a aVar : this.d) {
            int b = aVar.b();
            if (d(b) == null) {
                String b2 = NavDestination.j.b(this.a, b);
                throw new IllegalArgumentException("Navigation destination " + b2 + " cannot be found in the navigation graph " + this.c);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t15(NavController navController) {
        this(navController.y());
        cr3.f(navController, "navController");
        this.c = navController.C();
    }
}
