package com.snaptube.search.api.facebook.pojo;

import java.util.ArrayList;
import java.util.List;
import o.cr3;
import o.nf1;
/* loaded from: classes4.dex */
public final class a {
    public static final b d = new b(null);
    public static final a e = new a();
    public List a;
    public Boolean b;
    public String c;

    /* renamed from: com.snaptube.search.api.facebook.pojo.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0452a {
        public final List a = new ArrayList();
        public Boolean b;
        public String c;

        public final C0452a a(c cVar) {
            cr3.f(cVar, "entity");
            this.a.add(cVar);
            return this;
        }

        public final a b() {
            a aVar = new a(null);
            c(aVar);
            return aVar;
        }

        public final void c(a aVar) {
            aVar.a = this.a;
            aVar.g(this.b);
            aVar.f(this.c);
        }

        public final void d(String str) {
            this.c = str;
        }

        public final void e(Boolean bool) {
            this.b = bool;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public b() {
        }

        public final a a() {
            return a.e;
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static abstract class c {
        private final int type;

        public /* synthetic */ c(int i, nf1 nf1Var) {
            this(i);
        }

        public final int getType() {
            return this.type;
        }

        public c(int i) {
            this.type = i;
        }
    }

    public a() {
    }

    public final String c() {
        return this.c;
    }

    public final List d() {
        return this.a;
    }

    public final Boolean e() {
        return this.b;
    }

    public final void f(String str) {
        this.c = str;
    }

    public final void g(Boolean bool) {
        this.b = bool;
    }

    public /* synthetic */ a(nf1 nf1Var) {
        this();
    }
}
