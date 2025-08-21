package androidx.navigation;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.navigation.Navigator;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.snaptube.player_guide.c;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.p25;
import o.uu0;
import o.x15;
@Navigator.Name(NotificationCompat.CATEGORY_NAVIGATION)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0011\u001a\u00020\u00102\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/navigation/a;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavGraph;", "Lo/p25;", "navigatorProvider", "<init>", "(Lo/p25;)V", "l", "()Landroidx/navigation/NavGraph;", "", "Landroidx/navigation/NavBackStackEntry;", RemoteConfigConstants$ResponseFieldKey.ENTRIES, "Lo/x15;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "Lo/dd8;", "e", "(Ljava/util/List;Lo/x15;Landroidx/navigation/Navigator$a;)V", "entry", "m", "(Landroidx/navigation/NavBackStackEntry;Lo/x15;Landroidx/navigation/Navigator$a;)V", c.a, "Lo/p25;", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes.dex */
public class a extends Navigator {
    public final p25 c;

    public a(p25 p25Var) {
        cr3.f(p25Var, "navigatorProvider");
        this.c = p25Var;
    }

    @Override // androidx.navigation.Navigator
    public void e(List list, x15 x15Var, Navigator.a aVar) {
        cr3.f(list, RemoteConfigConstants$ResponseFieldKey.ENTRIES);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            m((NavBackStackEntry) it2.next(), x15Var, aVar);
        }
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: l */
    public NavGraph a() {
        return new NavGraph(this);
    }

    public final void m(NavBackStackEntry navBackStackEntry, x15 x15Var, Navigator.a aVar) {
        NavDestination y;
        NavGraph navGraph = (NavGraph) navBackStackEntry.f();
        Bundle d = navBackStackEntry.d();
        int D = navGraph.D();
        String E = navGraph.E();
        if (D == 0 && E == null) {
            throw new IllegalStateException(cr3.o("no start destination defined via app:startDestination for ", navGraph.j()).toString());
        }
        if (E != null) {
            y = navGraph.A(E, false);
        } else {
            y = navGraph.y(D, false);
        }
        if (y != null) {
            this.c.d(y.l()).e(uu0.d(b().a(y, y.e(d))), x15Var, aVar);
            return;
        }
        String C = navGraph.C();
        throw new IllegalArgumentException("navigation destination " + C + " is not a direct child of this NavGraph");
    }
}
