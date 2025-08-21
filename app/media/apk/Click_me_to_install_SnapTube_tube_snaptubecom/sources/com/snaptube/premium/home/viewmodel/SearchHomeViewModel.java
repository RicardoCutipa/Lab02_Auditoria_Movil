package com.snaptube.premium.home.viewmodel;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import com.snaptube.premium.R;
import com.snaptube.premium.app.d;
import com.snaptube.premium.home.decoration.HomeDecorationHelper;
import com.snaptube.premium.home.decoration.ResourceUrl;
import com.snaptube.premium.home.viewmodel.SearchHomeViewModel;
import com.snaptube.premium.manager.SearchHistoryManager;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.coroutines.Continuation;
import o.bi;
import o.cr3;
import o.en7;
import o.fb1;
import o.gh7;
import o.hz4;
import o.io2;
import o.it3;
import o.it8;
import o.mo2;
import o.nn1;
import o.p34;
import o.t57;
import o.v45;
import o.xd0;
import o.zd0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class SearchHomeViewModel extends bi {
    @Inject
    public Lazy<p34> b;
    public it3 c;
    public it3 d;
    public final List e;
    public final hz4 f;
    public final io2 g;
    public boolean h;
    public boolean i;
    public int j;
    public final SearchHistoryManager.b k;
    public final hz4 l;
    public final io2 m;
    public final hz4 n;

    /* renamed from: o  reason: collision with root package name */
    public final io2 f441o;
    public final SharedPreferences.OnSharedPreferenceChangeListener p;
    public final SharedPreferences.OnSharedPreferenceChangeListener q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHomeViewModel(@NotNull Application application) {
        super(application);
        cr3.f(application, "appContext");
        this.e = new ArrayList();
        hz4 a = en7.a(null);
        this.f = a;
        this.g = mo2.u(mo2.b(a));
        this.j = -1;
        SearchHistoryManager.b bVar = new SearchHistoryManager.b() { // from class: o.jy6
            @Override // com.snaptube.premium.manager.SearchHistoryManager.b
            public final void a() {
                SearchHomeViewModel.l0(SearchHomeViewModel.this);
            }
        };
        this.k = bVar;
        hz4 a2 = en7.a(null);
        this.l = a2;
        this.m = mo2.u(mo2.b(a2));
        hz4 a3 = en7.a(null);
        this.n = a3;
        this.f441o = mo2.u(mo2.b(a3));
        this.p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: o.ky6
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                SearchHomeViewModel.s0(SearchHomeViewModel.this, sharedPreferences, str);
            }
        };
        this.q = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: o.ly6
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                SearchHomeViewModel.v0(SearchHomeViewModel.this, sharedPreferences, str);
            }
        };
        ((d) fb1.c(application)).x(this);
        SearchHistoryManager.d().i(bVar);
        q0();
        m0();
    }

    public static final void l0(SearchHomeViewModel searchHomeViewModel) {
        cr3.f(searchHomeViewModel, "this$0");
        searchHomeViewModel.q0();
    }

    public static final void s0(SearchHomeViewModel searchHomeViewModel, SharedPreferences sharedPreferences, String str) {
        cr3.f(searchHomeViewModel, "this$0");
        if (str != null && str.hashCode() == 511090339 && str.equals("homepage_decoration_enabled")) {
            searchHomeViewModel.n0();
        }
    }

    public static final void v0(SearchHomeViewModel searchHomeViewModel, SharedPreferences sharedPreferences, String str) {
        cr3.f(searchHomeViewModel, "this$0");
        if (str != null && str.hashCode() == -1433934744 && str.equals("KEY_DEFAULT_NIGHT_MODE")) {
            searchHomeViewModel.n0();
        }
    }

    public final gh7 f0(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -873713414) {
            if (hashCode != 28903346) {
                if (hashCode == 497130182 && str.equals("facebook")) {
                    return new gh7("facebook", R.string.facebook_link, R.drawable.ic_facebook_colored);
                }
            } else if (str.equals("instagram")) {
                return new gh7("instagram", R.string.instagram_link, R.drawable.ic_instagram_colored);
            }
        } else if (str.equals("tiktok")) {
            return new gh7("tiktok", R.string.tiktok_link, R.drawable.ic_tiktok_colored);
        }
        return new gh7("youtube", R.string.youtube_link, R.drawable.ic_youtube_colored);
    }

    public final Intent g0() {
        return HomeDecorationHelper.a.h();
    }

    public final io2 h0() {
        return this.m;
    }

    public final boolean i0() {
        boolean z;
        CharSequence charSequence = (CharSequence) this.f.getValue();
        if (charSequence != null && charSequence.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final io2 j0() {
        return this.g;
    }

    public final io2 k0() {
        return this.f441o;
    }

    public final void m0() {
        t57.c().registerOnSharedPreferenceChangeListener(this.p);
        v45.a.l().registerOnSharedPreferenceChangeListener(this.q);
    }

    public final void n0() {
        if (t57.f()) {
            this.l.setValue(HomeDecorationHelper.a.k());
        } else {
            this.l.setValue(ResourceUrl.Companion.a());
        }
    }

    public final Object o0(Continuation continuation) {
        return xd0.g(nn1.b(), new SearchHomeViewModel$loadSearchWords$2(null), continuation);
    }

    @Override // o.gt8
    public void onCleared() {
        SearchHistoryManager.d().k(this.k);
        t57.c().unregisterOnSharedPreferenceChangeListener(this.p);
        v45.a.l().unregisterOnSharedPreferenceChangeListener(this.q);
        super.onCleared();
    }

    public final void p0() {
        zd0.d(it8.a(this), nn1.b(), null, new SearchHomeViewModel$loadSocialList$1(this, null), 2, null);
    }

    public final void q0() {
        it3 d;
        it3 it3Var = this.c;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        d = zd0.d(it8.a(this), null, null, new SearchHomeViewModel$loadSourceData$1(this, null), 3, null);
        this.c = d;
    }

    public final void r0() {
        this.f.setValue("");
    }

    public final void t0() {
        it3 d;
        this.h = true;
        it3 it3Var = this.d;
        if (it3Var != null && it3Var.isActive()) {
            return;
        }
        if (!this.e.isEmpty()) {
            d = zd0.d(it8.a(this), null, null, new SearchHomeViewModel$start$1(this, null), 3, null);
            this.d = d;
            return;
        }
        r0();
    }

    public final void u0() {
        this.h = false;
        it3 it3Var = this.d;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        this.d = null;
    }
}
