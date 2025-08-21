package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.a;
import java.util.Map;
import o.cr3;
import o.dr6;
import o.i14;
import o.nt8;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class SavedStateHandlesProvider implements a.c {
    public final androidx.savedstate.a a;
    public boolean b;
    public Bundle c;
    public final i14 d;

    public SavedStateHandlesProvider(androidx.savedstate.a aVar, final nt8 nt8Var) {
        cr3.f(aVar, "savedStateRegistry");
        cr3.f(nt8Var, "viewModelStoreOwner");
        this.a = aVar;
        this.d = kotlin.b.b(new tu2() { // from class: androidx.lifecycle.SavedStateHandlesProvider$viewModel$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final dr6 invoke() {
                return SavedStateHandleSupport.e(nt8.this);
            }
        });
    }

    @Override // androidx.savedstate.a.c
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : c().s().entrySet()) {
            String str = (String) entry.getKey();
            Bundle a = ((k) entry.getValue()).g().a();
            if (!cr3.a(a, Bundle.EMPTY)) {
                bundle.putBundle(str, a);
            }
        }
        this.b = false;
        return bundle;
    }

    public final Bundle b(String str) {
        Bundle bundle;
        cr3.f(str, "key");
        d();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle = bundle2.getBundle(str);
        } else {
            bundle = null;
        }
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.c = null;
        }
        return bundle;
    }

    public final dr6 c() {
        return (dr6) this.d.getValue();
    }

    public final void d() {
        if (!this.b) {
            Bundle b = this.a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle bundle = new Bundle();
            Bundle bundle2 = this.c;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            if (b != null) {
                bundle.putAll(b);
            }
            this.c = bundle;
            this.b = true;
            c();
        }
    }
}
