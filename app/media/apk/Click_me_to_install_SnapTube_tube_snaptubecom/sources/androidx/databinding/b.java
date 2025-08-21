package androidx.databinding;

import androidx.databinding.d;
/* loaded from: classes.dex */
public abstract class b extends androidx.databinding.a {

    /* loaded from: classes.dex */
    public class a extends d.a {
        public a() {
        }

        @Override // androidx.databinding.d.a
        public void a(d dVar, int i) {
            b.this.notifyChange();
        }
    }

    public b() {
    }

    public b(d... dVarArr) {
        if (dVarArr == null || dVarArr.length == 0) {
            return;
        }
        a aVar = new a();
        for (d dVar : dVarArr) {
            dVar.addOnPropertyChangedCallback(aVar);
        }
    }
}
