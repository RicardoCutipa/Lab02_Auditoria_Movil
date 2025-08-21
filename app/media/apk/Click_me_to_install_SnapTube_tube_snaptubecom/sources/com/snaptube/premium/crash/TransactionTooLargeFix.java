package com.snaptube.premium.crash;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.fragment.youtube.YtbUserFragment;
import com.snaptube.premium.playback.detail.VideoPlaybackFragment;
import com.snaptube.premium.search.MixedSearchResultFragment;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.ig1;
import o.j24;
import o.jg1;
import o.nf1;
import o.vu0;
/* loaded from: classes4.dex */
public final class TransactionTooLargeFix {
    public static final a a = new a(null);
    public static final List b = vu0.m(VideoPlaybackFragment.class, YtbUserFragment.class, MixedSearchResultFragment.class);

    @Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0005*\u0001\u001d\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/snaptube/premium/crash/TransactionTooLargeFix$Fixer;", "Lo/jg1;", "Landroidx/fragment/app/Fragment;", "fragment", "", "Ljava/lang/Class;", "fragmentClasses", "<init>", "(Landroidx/fragment/app/Fragment;Ljava/util/List;)V", "Lo/j24;", "owner", "Lo/dd8;", "u", "(Lo/j24;)V", "onDestroy", "Landroid/os/Bundle;", "outState", f.c, c.a, "(Landroid/os/Bundle;Landroidx/fragment/app/Fragment;)V", "Landroid/os/Parcelable;", "parcelable", "", "d", "(Landroid/os/Parcelable;)I", "a", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "com/snaptube/premium/crash/TransactionTooLargeFix$Fixer$a", "b", "Lcom/snaptube/premium/crash/TransactionTooLargeFix$Fixer$a;", "callbacks", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public static final class Fixer implements jg1 {
        public final Fragment a;
        public final a b;

        /* loaded from: classes4.dex */
        public static final class a extends FragmentManager.FragmentLifecycleCallbacks {
            public final /* synthetic */ List a;
            public final /* synthetic */ Fixer b;

            public a(List list, Fixer fixer) {
                this.a = list;
                this.b = fixer;
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
                cr3.f(fragmentManager, "fm");
                cr3.f(fragment, f.c);
                cr3.f(bundle, "outState");
                super.onFragmentSaveInstanceState(fragmentManager, fragment, bundle);
                if (this.a.contains(fragment.getClass())) {
                    this.b.c(bundle, fragment);
                    bundle.remove("android:support:fragments");
                }
            }
        }

        public Fixer(Fragment fragment, List list) {
            cr3.f(fragment, "fragment");
            cr3.f(list, "fragmentClasses");
            this.a = fragment;
            this.b = new a(list, this);
        }

        @Override // o.jg1
        public /* synthetic */ void F(j24 j24Var) {
            ig1.c(this, j24Var);
        }

        @Override // o.jg1
        public /* synthetic */ void M(j24 j24Var) {
            ig1.d(this, j24Var);
        }

        public final void c(Bundle bundle, Fragment fragment) {
            Parcelable parcelable;
            if (ProductionEnv.isLoggable() && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                String simpleName = fragment.getClass().getSimpleName();
                int d = d(parcelable);
                ProductionEnv.debugLog("TransactionTooLargeFix", simpleName + " remove child size: " + d);
            }
        }

        public final int d(Parcelable parcelable) {
            Parcel obtain = Parcel.obtain();
            cr3.e(obtain, "obtain()");
            try {
                obtain.writeParcelable(parcelable, 0);
                return obtain.dataSize();
            } finally {
                obtain.recycle();
            }
        }

        @Override // o.jg1
        public void onDestroy(j24 j24Var) {
            cr3.f(j24Var, "owner");
            this.a.getParentFragmentManager().unregisterFragmentLifecycleCallbacks(this.b);
            ig1.b(this, j24Var);
        }

        @Override // o.jg1
        public /* synthetic */ void onStart(j24 j24Var) {
            ig1.e(this, j24Var);
        }

        @Override // o.jg1
        public /* synthetic */ void onStop(j24 j24Var) {
            ig1.f(this, j24Var);
        }

        @Override // o.jg1
        public void u(j24 j24Var) {
            cr3.f(j24Var, "owner");
            ig1.a(this, j24Var);
            this.a.getParentFragmentManager().registerFragmentLifecycleCallbacks(this.b, true);
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Bundle bundle) {
            cr3.f(bundle, "outState");
            Bundle bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle2 != null) {
                bundle2.remove("android:support:fragments");
            }
        }

        public final void b(Fragment fragment) {
            cr3.f(fragment, "homeFragment");
            fragment.getLifecycle().a(new Fixer(fragment, TransactionTooLargeFix.b));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void b(Bundle bundle) {
        a.a(bundle);
    }

    public static final void c(Fragment fragment) {
        a.b(fragment);
    }
}
