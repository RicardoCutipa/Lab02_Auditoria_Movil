package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.Navigator;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import o.cr3;
import o.dd8;
import o.q25;
import o.vu2;
import o.x15;
import o.y15;
import o.z15;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public abstract class Navigator {
    public q25 a;
    public boolean b;

    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001B\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003R\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/navigation/Navigator$Name;", "", "value", "", "()Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention(AnnotationRetention.RUNTIME)
    /* loaded from: classes.dex */
    public @interface Name {
        String value();
    }

    /* loaded from: classes.dex */
    public interface a {
    }

    public abstract NavDestination a();

    public final q25 b() {
        q25 q25Var = this.a;
        if (q25Var != null) {
            return q25Var;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }

    public final boolean c() {
        return this.b;
    }

    public NavDestination d(NavDestination navDestination, Bundle bundle, x15 x15Var, a aVar) {
        cr3.f(navDestination, "destination");
        return navDestination;
    }

    public void e(List list, final x15 x15Var, final a aVar) {
        cr3.f(list, RemoteConfigConstants$ResponseFieldKey.ENTRIES);
        for (NavBackStackEntry navBackStackEntry : SequencesKt___SequencesKt.o(SequencesKt___SequencesKt.x(CollectionsKt___CollectionsKt.N(list), new vu2(x15Var, aVar) { // from class: androidx.navigation.Navigator$navigate$1
            final /* synthetic */ x15 $navOptions;
            final /* synthetic */ Navigator.a $navigatorExtras;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            @Nullable
            public final NavBackStackEntry invoke(@NotNull NavBackStackEntry navBackStackEntry2) {
                NavDestination d;
                cr3.f(navBackStackEntry2, "backStackEntry");
                NavDestination f = navBackStackEntry2.f();
                if (!(f instanceof NavDestination)) {
                    f = null;
                }
                if (f != null && (d = Navigator.this.d(f, navBackStackEntry2.d(), this.$navOptions, null)) != null) {
                    return cr3.a(d, f) ? navBackStackEntry2 : Navigator.this.b().a(d, d.e(navBackStackEntry2.d()));
                }
                return null;
            }
        }))) {
            b().h(navBackStackEntry);
        }
    }

    public void f(q25 q25Var) {
        cr3.f(q25Var, RemoteConfigConstants$ResponseFieldKey.STATE);
        this.a = q25Var;
        this.b = true;
    }

    public void g(NavBackStackEntry navBackStackEntry) {
        cr3.f(navBackStackEntry, "backStackEntry");
        NavDestination f = navBackStackEntry.f();
        if (!(f instanceof NavDestination)) {
            f = null;
        }
        if (f == null) {
            return;
        }
        d(f, null, z15.a(new vu2() { // from class: androidx.navigation.Navigator$onLaunchSingleTop$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((y15) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull y15 y15Var) {
                cr3.f(y15Var, "$this$navOptions");
                y15Var.h(true);
            }
        }), null);
        b().f(navBackStackEntry);
    }

    public void h(Bundle bundle) {
        cr3.f(bundle, "savedState");
    }

    public Bundle i() {
        return null;
    }

    public void j(NavBackStackEntry navBackStackEntry, boolean z) {
        cr3.f(navBackStackEntry, "popUpTo");
        List list = (List) b().b().getValue();
        if (list.contains(navBackStackEntry)) {
            ListIterator listIterator = list.listIterator(list.size());
            NavBackStackEntry navBackStackEntry2 = null;
            while (k()) {
                navBackStackEntry2 = (NavBackStackEntry) listIterator.previous();
                if (cr3.a(navBackStackEntry2, navBackStackEntry)) {
                    break;
                }
            }
            if (navBackStackEntry2 != null) {
                b().g(navBackStackEntry2, z);
                return;
            }
            return;
        }
        throw new IllegalStateException(("popBackStack was called with " + navBackStackEntry + " which does not exist in back stack " + list).toString());
    }

    public boolean k() {
        return true;
    }
}
