package com.snaptube.premium.reyclerbin.adapter;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import o.cr3;
import o.ek1;
import o.nf1;
/* loaded from: classes4.dex */
public abstract class a {
    public static final C0431a a = new C0431a(null);

    /* renamed from: com.snaptube.premium.reyclerbin.adapter.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0431a {
        public C0431a() {
        }

        public /* synthetic */ C0431a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends a {
        public final ek1 b;
        public final int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ek1 ek1Var, int i) {
            super(null);
            cr3.f(ek1Var, "record");
            this.b = ek1Var;
            this.c = i;
        }

        @Override // com.snaptube.premium.reyclerbin.adapter.a
        public int a() {
            return this.c;
        }

        public final ek1 b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                return cr3.a(this.b, bVar.b) && this.c == bVar.c;
            }
            return false;
        }

        public int hashCode() {
            return (this.b.hashCode() * 31) + this.c;
        }

        public String toString() {
            ek1 ek1Var = this.b;
            int i = this.c;
            return "Item(record=" + ek1Var + ", type=" + i + ")";
        }

        public /* synthetic */ b(ek1 ek1Var, int i, int i2, nf1 nf1Var) {
            this(ek1Var, (i2 & 2) != 0 ? 1 : i);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends a {
        public final String b;
        public final int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, int i) {
            super(null);
            cr3.f(str, SiteExtractLog.INFO_TIME);
            this.b = str;
            this.c = i;
        }

        @Override // com.snaptube.premium.reyclerbin.adapter.a
        public int a() {
            return this.c;
        }

        public final String b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                c cVar = (c) obj;
                return cr3.a(this.b, cVar.b) && this.c == cVar.c;
            }
            return false;
        }

        public int hashCode() {
            return (this.b.hashCode() * 31) + this.c;
        }

        public String toString() {
            String str = this.b;
            int i = this.c;
            return "Title(time=" + str + ", type=" + i + ")";
        }

        public /* synthetic */ c(String str, int i, int i2, nf1 nf1Var) {
            this(str, (i2 & 2) != 0 ? 2 : i);
        }
    }

    public a() {
    }

    public abstract int a();

    public /* synthetic */ a(nf1 nf1Var) {
        this();
    }
}
