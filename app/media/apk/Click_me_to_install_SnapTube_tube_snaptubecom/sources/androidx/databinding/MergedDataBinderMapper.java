package androidx.databinding;

import android.util.Log;
import android.view.View;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import o.cc1;
import o.dc1;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class MergedDataBinderMapper extends cc1 {
    public Set a = new HashSet();
    public List b = new CopyOnWriteArrayList();
    public List c = new CopyOnWriteArrayList();

    @Override // o.cc1
    public ViewDataBinding b(dc1 dc1Var, View view, int i) {
        for (cc1 cc1Var : this.b) {
            ViewDataBinding b = cc1Var.b(dc1Var, view, i);
            if (b != null) {
                return b;
            }
        }
        if (e()) {
            return b(dc1Var, view, i);
        }
        return null;
    }

    @Override // o.cc1
    public ViewDataBinding c(dc1 dc1Var, View[] viewArr, int i) {
        for (cc1 cc1Var : this.b) {
            ViewDataBinding c = cc1Var.c(dc1Var, viewArr, i);
            if (c != null) {
                return c;
            }
        }
        if (e()) {
            return c(dc1Var, viewArr, i);
        }
        return null;
    }

    public void d(cc1 cc1Var) {
        if (this.a.add(cc1Var.getClass())) {
            this.b.add(cc1Var);
            for (cc1 cc1Var2 : cc1Var.a()) {
                d(cc1Var2);
            }
        }
    }

    public final boolean e() {
        boolean z = false;
        for (String str : this.c) {
            try {
                Class<?> cls = Class.forName(str);
                if (cc1.class.isAssignableFrom(cls)) {
                    d((cc1) cls.newInstance());
                    this.c.remove(str);
                    z = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e);
            } catch (InstantiationException e2) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e2);
            }
        }
        return z;
    }
}
