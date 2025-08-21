package o;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import com.snaptube.premium.dialog.coordinator.IPopElement;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes4.dex */
public abstract class f60 implements IPopElement {
    public AppCompatActivity a;
    public com.snaptube.premium.dialog.coordinator.a b;
    public ViewGroup c;
    public int d;
    public View e;
    public int f;
    public Set g;
    public Set h;
    public ka3 i;
    public Set j;

    public f60(AppCompatActivity appCompatActivity) {
        this(appCompatActivity, null);
    }

    public void C(Set set) {
        set.add(Lifecycle.State.RESUMED);
    }

    public void N(String str, Object obj) {
        if (this.g.size() > 0 && this.g.contains(str)) {
            this.h.add(str);
        }
    }

    public final boolean S() {
        ViewGroup viewGroup = this.c;
        View view = this.e;
        int i = this.d;
        if (i > 0 && (viewGroup = (ViewGroup) this.a.findViewById(i)) == null) {
            return false;
        }
        int i2 = this.f;
        if (i2 > 0 && (view = this.a.findViewById(i2)) == null) {
            return false;
        }
        return T(viewGroup, view);
    }

    public abstract boolean T(ViewGroup viewGroup, View view);

    public boolean V() {
        return false;
    }

    public f60 W(com.snaptube.premium.dialog.coordinator.a aVar) {
        this.b = aVar;
        return this;
    }

    @Override // com.snaptube.premium.dialog.coordinator.IPopElement
    public boolean a() {
        return false;
    }

    @Override // com.snaptube.premium.dialog.coordinator.IPopElement
    public boolean d(IPopElement iPopElement) {
        return false;
    }

    @Override // com.snaptube.premium.dialog.coordinator.IPopElement
    public boolean e(IPopElement iPopElement) {
        return false;
    }

    @Override // com.snaptube.premium.dialog.coordinator.IPopElement
    public boolean f(IPopElement iPopElement) {
        return true;
    }

    @Override // com.snaptube.premium.dialog.coordinator.IPopElement
    public boolean g(IPopElement iPopElement) {
        return true;
    }

    public void h() {
        this.b.c(this);
    }

    public final boolean i() {
        ka3 ka3Var;
        if ((this.g.size() != 0 && this.g.size() != this.h.size()) || ((ka3Var = this.i) != null && !ka3Var.u(this))) {
            return false;
        }
        return true;
    }

    public abstract boolean o();

    public final boolean r(Lifecycle.State state) {
        Set set = this.j;
        if (set != null && set.contains(state)) {
            return true;
        }
        return false;
    }

    public boolean s() {
        return true;
    }

    public abstract boolean t();

    public f60(AppCompatActivity appCompatActivity, ka3 ka3Var) {
        this.g = new HashSet();
        this.h = new HashSet();
        HashSet hashSet = new HashSet();
        this.j = hashSet;
        this.a = appCompatActivity;
        this.i = ka3Var;
        C(hashSet);
        y(this.g);
    }

    public void y(Set set) {
    }
}
