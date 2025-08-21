package com.snaptube.premium.minibar;

import o.cr3;
import o.nf1;
import o.sh5;
/* loaded from: classes4.dex */
public abstract class e {

    /* loaded from: classes4.dex */
    public static final class a extends e {
        public final sh5 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(sh5 sh5Var) {
            super(null);
            cr3.f(sh5Var, "media");
            this.a = sh5Var;
        }

        public final sh5 a() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && cr3.a(this.a, ((a) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            sh5 sh5Var = this.a;
            return "Remove(media=" + sh5Var + ")";
        }
    }

    public e() {
    }

    public /* synthetic */ e(nf1 nf1Var) {
        this();
    }
}
