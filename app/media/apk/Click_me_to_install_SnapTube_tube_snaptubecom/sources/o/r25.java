package o;

import android.content.Context;
import android.os.Parcelable;
import android.util.LruCache;
import androidx.recyclerview.widget.RecyclerView;
import com.trello.rxlifecycle.components.RxFragment;
import java.lang.ref.WeakReference;
import java.util.List;
/* loaded from: classes4.dex */
public final class r25 extends iw0 {
    public static final a s = new a(null);
    public final LruCache q;
    public final LruCache r;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public final String a;
        public final WeakReference b;

        public b(String str, WeakReference weakReference) {
            cr3.f(str, "id");
            cr3.f(weakReference, "reference");
            this.a = str;
            this.b = weakReference;
        }

        public final String a() {
            return this.a;
        }

        public final WeakReference b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (cr3.a(this.a, bVar.a) && cr3.a(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            String str = this.a;
            WeakReference weakReference = this.b;
            return "ViewHolderRef(id=" + str + ", reference=" + weakReference + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r25(RxFragment rxFragment, Context context, vc3 vc3Var) {
        super(rxFragment, context, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(context, "context");
        cr3.f(vc3Var, "actionListener");
        this.q = new LruCache(50);
        this.r = new LruCache(50);
    }

    public final void k0() {
        Parcelable parcelable;
        for (b bVar : this.r.snapshot().values()) {
            s25 s25Var = (s25) bVar.b().get();
            if (s25Var != null) {
                LruCache lruCache = this.q;
                String a2 = bVar.a();
                RecyclerView.LayoutManager J = s25Var.J();
                if (J != null) {
                    parcelable = J.onSaveInstanceState();
                } else {
                    parcelable = null;
                }
                lruCache.put(a2, parcelable);
            }
        }
        this.r.evictAll();
    }

    public final void l0(RecyclerView.a0 a0Var) {
        if (a0Var instanceof s25) {
            s25 s25Var = (s25) a0Var;
            RecyclerView.LayoutManager J = s25Var.J();
            if (J != null) {
                Parcelable parcelable = (Parcelable) this.q.get(s25Var.getId());
                if (parcelable != null) {
                    J.onRestoreInstanceState(parcelable);
                } else {
                    J.scrollToPosition(0);
                }
            }
            s25 s25Var2 = (s25) a0Var;
            this.r.put(Integer.valueOf(a0Var.hashCode()), new b(s25Var2.getId(), new WeakReference(s25Var2)));
        }
    }

    @Override // o.gu4, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        cr3.f(a0Var, "holder");
        l0(a0Var);
        super.onBindViewHolder(a0Var, i);
    }

    @Override // o.gu4, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.a0 a0Var) {
        Parcelable parcelable;
        cr3.f(a0Var, "holder");
        if (a0Var instanceof s25) {
            s25 s25Var = (s25) a0Var;
            RecyclerView.LayoutManager J = s25Var.J();
            if (J != null) {
                parcelable = J.onSaveInstanceState();
            } else {
                parcelable = null;
            }
            this.q.put(s25Var.getId(), parcelable);
            this.r.remove(Integer.valueOf(a0Var.hashCode()));
        }
        super.onViewRecycled(a0Var);
    }

    @Override // o.gu4, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i, List list) {
        cr3.f(a0Var, "holder");
        cr3.f(list, "payloads");
        l0(a0Var);
        super.onBindViewHolder(a0Var, i);
    }
}
