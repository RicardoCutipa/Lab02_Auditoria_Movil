package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentOnAttachListener;
import androidx.lifecycle.Lifecycle;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.navigation.fragment.R$styleable;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
@Navigator.Name("dialog")
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002-.B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0018\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010*¨\u0006/"}, d2 = {"Lo/zl1;", "Landroidx/navigation/Navigator;", "Lo/zl1$b;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "Landroidx/navigation/NavBackStackEntry;", "popUpTo", "", "savedState", "Lo/dd8;", "j", "(Landroidx/navigation/NavBackStackEntry;Z)V", "n", "()Lo/zl1$b;", "", RemoteConfigConstants$ResponseFieldKey.ENTRIES, "Lo/x15;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "e", "(Ljava/util/List;Lo/x15;Landroidx/navigation/Navigator$a;)V", "Lo/q25;", RemoteConfigConstants$ResponseFieldKey.STATE, com.snaptube.player_guide.f.c, "(Lo/q25;)V", "entry", com.mbridge.msdk.foundation.same.report.o.a, "(Landroidx/navigation/NavBackStackEntry;)V", com.snaptube.player_guide.c.a, "Landroid/content/Context;", "d", "Landroidx/fragment/app/FragmentManager;", "", "", "Ljava/util/Set;", "restoredTagsAwaitingAttach", "Landroidx/lifecycle/g;", "Landroidx/lifecycle/g;", "observer", "g", "a", "b", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes.dex */
public final class zl1 extends Navigator {
    public static final a g = new a(null);
    public final Context c;
    public final FragmentManager d;
    public final Set e;
    public final androidx.lifecycle.g f;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static class b extends NavDestination implements ho2 {
        public String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Navigator navigator) {
            super(navigator);
            cr3.f(navigator, "fragmentNavigator");
        }

        @Override // androidx.navigation.NavDestination
        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof b) || !super.equals(obj) || !cr3.a(this.l, ((b) obj).l)) {
                return false;
            }
            return true;
        }

        @Override // androidx.navigation.NavDestination
        public int hashCode() {
            int hashCode;
            int hashCode2 = super.hashCode() * 31;
            String str = this.l;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            return hashCode2 + hashCode;
        }

        @Override // androidx.navigation.NavDestination
        public void p(Context context, AttributeSet attributeSet) {
            cr3.f(context, "context");
            cr3.f(attributeSet, "attrs");
            super.p(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.DialogFragmentNavigator);
            cr3.e(obtainAttributes, "context.resources.obtain…ntNavigator\n            )");
            String string = obtainAttributes.getString(R$styleable.DialogFragmentNavigator_android_name);
            if (string != null) {
                x(string);
            }
            obtainAttributes.recycle();
        }

        public final String w() {
            String str = this.l;
            if (str != null) {
                if (str != null) {
                    return str;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            throw new IllegalStateException("DialogFragment class was not set".toString());
        }

        public final b x(String str) {
            cr3.f(str, "className");
            this.l = str;
            return this;
        }
    }

    public zl1(Context context, FragmentManager fragmentManager) {
        cr3.f(context, "context");
        cr3.f(fragmentManager, "fragmentManager");
        this.c = context;
        this.d = fragmentManager;
        this.e = new LinkedHashSet();
        this.f = new androidx.lifecycle.g() { // from class: o.xl1
            @Override // androidx.lifecycle.g
            public final void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                zl1.p(zl1.this, j24Var, event);
            }
        };
    }

    public static final void p(zl1 zl1Var, j24 j24Var, Lifecycle.Event event) {
        Object obj;
        cr3.f(zl1Var, "this$0");
        cr3.f(j24Var, "source");
        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_CREATE) {
            DialogFragment dialogFragment = (DialogFragment) j24Var;
            Iterable<NavBackStackEntry> iterable = (Iterable) zl1Var.b().b().getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (NavBackStackEntry navBackStackEntry : iterable) {
                    if (cr3.a(navBackStackEntry.g(), dialogFragment.getTag())) {
                        return;
                    }
                }
            }
            dialogFragment.dismiss();
        } else if (event == Lifecycle.Event.ON_STOP) {
            DialogFragment dialogFragment2 = (DialogFragment) j24Var;
            if (!dialogFragment2.requireDialog().isShowing()) {
                List list = (List) zl1Var.b().b().getValue();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj = listIterator.previous();
                        if (cr3.a(((NavBackStackEntry) obj).g(), dialogFragment2.getTag())) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                if (obj != null) {
                    NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj;
                    if (!cr3.a(CollectionsKt___CollectionsKt.l0(list), navBackStackEntry2)) {
                        Log.i("DialogFragmentNavigator", "Dialog " + dialogFragment2 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
                    }
                    zl1Var.j(navBackStackEntry2, false);
                    return;
                }
                throw new IllegalStateException(("Dialog " + dialogFragment2 + " has already been popped off of the Navigation back stack").toString());
            }
        }
    }

    public static final void q(zl1 zl1Var, FragmentManager fragmentManager, Fragment fragment) {
        cr3.f(zl1Var, "this$0");
        cr3.f(fragmentManager, "$noName_0");
        cr3.f(fragment, "childFragment");
        if (zl1Var.e.remove(fragment.getTag())) {
            fragment.getLifecycle().a(zl1Var.f);
        }
    }

    @Override // androidx.navigation.Navigator
    public void e(List list, x15 x15Var, Navigator.a aVar) {
        cr3.f(list, RemoteConfigConstants$ResponseFieldKey.ENTRIES);
        if (this.d.isStateSaved()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            o((NavBackStackEntry) it2.next());
        }
    }

    @Override // androidx.navigation.Navigator
    public void f(q25 q25Var) {
        Lifecycle lifecycle;
        cr3.f(q25Var, RemoteConfigConstants$ResponseFieldKey.STATE);
        super.f(q25Var);
        for (NavBackStackEntry navBackStackEntry : (List) q25Var.b().getValue()) {
            DialogFragment dialogFragment = (DialogFragment) this.d.findFragmentByTag(navBackStackEntry.g());
            dd8 dd8Var = null;
            if (dialogFragment != null && (lifecycle = dialogFragment.getLifecycle()) != null) {
                lifecycle.a(this.f);
                dd8Var = dd8.a;
            }
            if (dd8Var == null) {
                this.e.add(navBackStackEntry.g());
            }
        }
        this.d.addFragmentOnAttachListener(new FragmentOnAttachListener() { // from class: o.yl1
            @Override // androidx.fragment.app.FragmentOnAttachListener
            public final void onAttachFragment(FragmentManager fragmentManager, Fragment fragment) {
                zl1.q(zl1.this, fragmentManager, fragment);
            }
        });
    }

    @Override // androidx.navigation.Navigator
    public void j(NavBackStackEntry navBackStackEntry, boolean z) {
        cr3.f(navBackStackEntry, "popUpTo");
        if (this.d.isStateSaved()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) b().b().getValue();
        for (NavBackStackEntry navBackStackEntry2 : CollectionsKt___CollectionsKt.u0(list.subList(list.indexOf(navBackStackEntry), list.size()))) {
            Fragment findFragmentByTag = this.d.findFragmentByTag(navBackStackEntry2.g());
            if (findFragmentByTag != null) {
                findFragmentByTag.getLifecycle().d(this.f);
                ((DialogFragment) findFragmentByTag).dismiss();
            }
        }
        b().g(navBackStackEntry, z);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: n */
    public b a() {
        return new b(this);
    }

    public final void o(NavBackStackEntry navBackStackEntry) {
        b bVar = (b) navBackStackEntry.f();
        String w = bVar.w();
        if (w.charAt(0) == '.') {
            w = cr3.o(this.c.getPackageName(), w);
        }
        Fragment instantiate = this.d.getFragmentFactory().instantiate(this.c.getClassLoader(), w);
        cr3.e(instantiate, "fragmentManager.fragment…ader, className\n        )");
        if (DialogFragment.class.isAssignableFrom(instantiate.getClass())) {
            DialogFragment dialogFragment = (DialogFragment) instantiate;
            dialogFragment.setArguments(navBackStackEntry.d());
            dialogFragment.getLifecycle().a(this.f);
            dialogFragment.show(this.d, navBackStackEntry.g());
            b().h(navBackStackEntry);
            return;
        }
        throw new IllegalArgumentException(("Dialog destination " + bVar.w() + " is not an instance of DialogFragment").toString());
    }
}
