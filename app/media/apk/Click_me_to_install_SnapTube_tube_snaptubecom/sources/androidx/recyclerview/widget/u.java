package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import o.g06;
import o.gc4;
import o.i06;
import o.xa7;
/* loaded from: classes.dex */
public class u {
    public final xa7 a = new xa7();
    public final gc4 b = new gc4();

    /* loaded from: classes.dex */
    public static class a {
        public static g06 d = new i06(20);
        public int a;
        public RecyclerView.ItemAnimator.c b;
        public RecyclerView.ItemAnimator.c c;

        public static void a() {
            do {
            } while (d.a() != null);
        }

        public static a b() {
            a aVar = (a) d.a();
            if (aVar == null) {
                return new a();
            }
            return aVar;
        }

        public static void c(a aVar) {
            aVar.a = 0;
            aVar.b = null;
            aVar.c = null;
            d.b(aVar);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar, RecyclerView.ItemAnimator.c cVar2);

        void b(RecyclerView.a0 a0Var);

        void c(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar, RecyclerView.ItemAnimator.c cVar2);

        void d(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar, RecyclerView.ItemAnimator.c cVar2);
    }

    public void a(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar) {
        a aVar = (a) this.a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.a.put(a0Var, aVar);
        }
        aVar.a |= 2;
        aVar.b = cVar;
    }

    public void b(RecyclerView.a0 a0Var) {
        a aVar = (a) this.a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.a.put(a0Var, aVar);
        }
        aVar.a |= 1;
    }

    public void c(long j, RecyclerView.a0 a0Var) {
        this.b.l(j, a0Var);
    }

    public void d(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar) {
        a aVar = (a) this.a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.a.put(a0Var, aVar);
        }
        aVar.c = cVar;
        aVar.a |= 8;
    }

    public void e(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar) {
        a aVar = (a) this.a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.a.put(a0Var, aVar);
        }
        aVar.b = cVar;
        aVar.a |= 4;
    }

    public void f() {
        this.a.clear();
        this.b.b();
    }

    public RecyclerView.a0 g(long j) {
        return (RecyclerView.a0) this.b.g(j);
    }

    public boolean h(RecyclerView.a0 a0Var) {
        a aVar = (a) this.a.get(a0Var);
        if (aVar != null && (aVar.a & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean i(RecyclerView.a0 a0Var) {
        a aVar = (a) this.a.get(a0Var);
        if (aVar != null && (aVar.a & 4) != 0) {
            return true;
        }
        return false;
    }

    public void j() {
        a.a();
    }

    public void k(RecyclerView.a0 a0Var) {
        p(a0Var);
    }

    public final RecyclerView.ItemAnimator.c l(RecyclerView.a0 a0Var, int i) {
        a aVar;
        RecyclerView.ItemAnimator.c cVar;
        int g = this.a.g(a0Var);
        if (g >= 0 && (aVar = (a) this.a.n(g)) != null) {
            int i2 = aVar.a;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                aVar.a = i3;
                if (i == 4) {
                    cVar = aVar.b;
                } else if (i == 8) {
                    cVar = aVar.c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    this.a.l(g);
                    a.c(aVar);
                }
                return cVar;
            }
        }
        return null;
    }

    public RecyclerView.ItemAnimator.c m(RecyclerView.a0 a0Var) {
        return l(a0Var, 8);
    }

    public RecyclerView.ItemAnimator.c n(RecyclerView.a0 a0Var) {
        return l(a0Var, 4);
    }

    public void o(b bVar) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            RecyclerView.a0 a0Var = (RecyclerView.a0) this.a.j(size);
            a aVar = (a) this.a.l(size);
            int i = aVar.a;
            if ((i & 3) == 3) {
                bVar.b(a0Var);
            } else if ((i & 1) != 0) {
                RecyclerView.ItemAnimator.c cVar = aVar.b;
                if (cVar == null) {
                    bVar.b(a0Var);
                } else {
                    bVar.c(a0Var, cVar, aVar.c);
                }
            } else if ((i & 14) == 14) {
                bVar.a(a0Var, aVar.b, aVar.c);
            } else if ((i & 12) == 12) {
                bVar.d(a0Var, aVar.b, aVar.c);
            } else if ((i & 4) != 0) {
                bVar.c(a0Var, aVar.b, null);
            } else if ((i & 8) != 0) {
                bVar.a(a0Var, aVar.b, aVar.c);
            }
            a.c(aVar);
        }
    }

    public void p(RecyclerView.a0 a0Var) {
        a aVar = (a) this.a.get(a0Var);
        if (aVar == null) {
            return;
        }
        aVar.a &= -2;
    }

    public void q(RecyclerView.a0 a0Var) {
        int o2 = this.b.o() - 1;
        while (true) {
            if (o2 < 0) {
                break;
            } else if (a0Var == this.b.p(o2)) {
                this.b.n(o2);
                break;
            } else {
                o2--;
            }
        }
        a aVar = (a) this.a.remove(a0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
