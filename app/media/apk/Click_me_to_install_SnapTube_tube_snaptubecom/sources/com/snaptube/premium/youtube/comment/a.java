package com.snaptube.premium.youtube.comment;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.snaptube.premium.youtube.comment.RecommendsRepository;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import o.bi;
import o.cz4;
import o.ei0;
import o.p34;
import o.ru0;
import o.vu2;
/* loaded from: classes4.dex */
public class a extends bi {
    public boolean b;
    public final cz4 c;
    public LiveData d;
    public RecommendsRepository e;
    public Card f;
    public int g;

    /* renamed from: com.snaptube.premium.youtube.comment.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0450a implements vu2 {
        public C0450a() {
        }

        @Override // o.vu2
        /* renamed from: a */
        public List invoke(List list) {
            ArrayList arrayList = new ArrayList(list);
            a.this.S();
            if (a.this.f != null) {
                arrayList.add(a.this.f);
            }
            return arrayList;
        }
    }

    public a(@NonNull Application application) {
        super(application);
        this.b = false;
        this.c = new cz4();
    }

    public void C() {
        this.d = Transformations.a(this.c, new C0450a());
    }

    public void N(p34 p34Var, RecommendsRepository.c cVar) {
        RecommendsRepository recommendsRepository = this.e;
        if (recommendsRepository != null) {
            recommendsRepository.g(p34Var, cVar);
        }
        C();
    }

    public final void S() {
        if (this.b) {
            this.f = null;
            return;
        }
        if (h0()) {
            this.f = ei0.x().w(1).k();
        } else if (g0()) {
            this.f = ei0.x().w(1192).k();
        } else if (f0()) {
            this.f = ei0.x().w(2).k();
        } else {
            this.f = null;
        }
        if (this.f == null) {
            this.g = -1;
        }
    }

    public Card T() {
        return this.f;
    }

    public String V() {
        RecommendsRepository recommendsRepository = this.e;
        if (recommendsRepository == null) {
            return null;
        }
        return recommendsRepository.j();
    }

    public LiveData W() {
        return this.d;
    }

    public RecommendsRepository X() {
        return this.e;
    }

    public boolean Z() {
        RecommendsRepository recommendsRepository = this.e;
        if (recommendsRepository != null && recommendsRepository.m()) {
            return true;
        }
        return false;
    }

    public void b0(String str, List list, String str2) {
        if (this.e == null) {
            this.e = new RecommendsRepository(str, this);
        }
        this.e.p(str2);
        d0(list, true);
    }

    public final void d0(List list, boolean z) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(list);
            if (!ru0.c(arrayList) && !z && !ru0.c((Collection) this.c.f())) {
                arrayList.addAll(0, (Collection) this.c.f());
            }
            this.c.p(arrayList);
        }
    }

    public void e0(boolean z) {
        this.b = z;
    }

    public final boolean f0() {
        RecommendsRepository recommendsRepository;
        if (!ru0.c((Collection) this.c.f()) && (recommendsRepository = this.e) != null && recommendsRepository.l()) {
            return true;
        }
        return false;
    }

    public final boolean g0() {
        if (!this.b && Z() && !ru0.c((Collection) this.c.f())) {
            return true;
        }
        return false;
    }

    public final boolean h0() {
        RecommendsRepository recommendsRepository;
        if (!this.b && !ru0.c((Collection) this.c.f()) && (recommendsRepository = this.e) != null && recommendsRepository.n()) {
            return true;
        }
        return false;
    }

    public Card i0() {
        S();
        return this.f;
    }

    @Override // o.gt8
    public void onCleared() {
        super.onCleared();
        RecommendsRepository recommendsRepository = this.e;
        if (recommendsRepository != null) {
            recommendsRepository.h();
        }
    }

    public void y(List list) {
        d0(list, false);
    }
}
