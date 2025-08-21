package com.snaptube.premium.youtube.comment;

import android.text.TextUtils;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.p34;
import o.qr7;
import o.ru0;
import o.w3;
import o.yh;
/* loaded from: classes4.dex */
public class RecommendsRepository {
    public p34 a;
    public boolean b = true;
    public int c = 2;
    public final String d;
    public final com.snaptube.premium.youtube.comment.a e;
    public c f;
    public qr7 g;
    public String h;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes4.dex */
    public @interface LoadStatus {
    }

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(ListPageResponse listPageResponse) {
            if (listPageResponse == null || ru0.c(listPageResponse.card)) {
                RecommendsRepository.this.c = 3;
                if (RecommendsRepository.this.f != null) {
                    RecommendsRepository.this.f.c();
                    return;
                }
                return;
            }
            RecommendsRepository.this.e.y(listPageResponse.card);
            RecommendsRepository.this.b = !TextUtils.isEmpty(listPageResponse.nextOffset);
            if (RecommendsRepository.this.b) {
                RecommendsRepository.this.h = listPageResponse.nextOffset;
            }
            RecommendsRepository.this.c = 2;
            if (RecommendsRepository.this.f != null) {
                RecommendsRepository.this.f.b();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
            RecommendsRepository.this.c = 3;
            if (RecommendsRepository.this.f != null) {
                RecommendsRepository.this.f.c();
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a();

        void b();

        void c();
    }

    public RecommendsRepository(String str, com.snaptube.premium.youtube.comment.a aVar) {
        this.d = str;
        this.e = aVar;
    }

    public void g(p34 p34Var, c cVar) {
        this.a = p34Var;
        this.f = cVar;
    }

    public void h() {
        qr7 qr7Var = this.g;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.g.unsubscribe();
        }
    }

    public final boolean i() {
        if (this.c != 0) {
            return true;
        }
        return false;
    }

    public String j() {
        return this.h;
    }

    public final rx.c k(boolean z) {
        CacheControl cacheControl;
        p34 p34Var = this.a;
        String str = this.d;
        String str2 = this.h;
        if (z) {
            cacheControl = CacheControl.NO_CACHE;
        } else {
            cacheControl = CacheControl.NORMAL;
        }
        return p34Var.d(str, str2, 5, false, cacheControl);
    }

    public boolean l() {
        if (3 == this.c) {
            return true;
        }
        return false;
    }

    public boolean m() {
        return this.b;
    }

    public boolean n() {
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    public void o() {
        if (!i() || this.a == null) {
            return;
        }
        this.c = 0;
        c cVar = this.f;
        if (cVar != null) {
            cVar.a();
        }
        this.g = k(l()).W(yh.c()).s0(new a(), new b());
    }

    public void p(String str) {
        this.h = str;
        this.b = !TextUtils.isEmpty(str);
    }

    public void q() {
        this.a = null;
        this.f = null;
        qr7 qr7Var = this.g;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
    }
}
