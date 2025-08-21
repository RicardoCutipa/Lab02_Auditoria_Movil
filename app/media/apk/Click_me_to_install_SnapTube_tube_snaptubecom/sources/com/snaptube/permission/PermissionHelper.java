package com.snaptube.permission;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.permission.a;
import com.snaptube.permission.view.PermissionFragmentKt;
import o.cr3;
import o.dd8;
import o.mo5;
import o.no5;
import o.tu2;
import o.vu2;
import o.vv7;
/* loaded from: classes3.dex */
public final class PermissionHelper {
    public static final PermissionHelper a = new PermissionHelper();
    public static mo5 b;
    public static a c;

    /* loaded from: classes3.dex */
    public interface a {
        void a();

        void b();
    }

    public final boolean e(Fragment fragment) {
        if (fragment.isAdded() && !fragment.isDetached() && !fragment.isRemoving()) {
            return true;
        }
        return false;
    }

    public final void f() {
        mo5 mo5Var = b;
        if (mo5Var != null) {
            mo5Var.a();
        }
        b = null;
    }

    public final void g(Throwable th) {
        mo5 mo5Var = b;
        if (mo5Var != null) {
            mo5Var.b(th);
        }
        b = null;
    }

    public final void h(Activity activity, String str, a aVar) {
        cr3.f(str, "positionSource");
        com.snaptube.permission.a a2 = new a.C0382a().g(no5.e()).d(1).b(true).i(str).a();
        cr3.e(a2, "Builder()\n      .setPerm…ionSource)\n      .build()");
        i(activity, a2, aVar);
    }

    public final void i(Activity activity, final com.snaptube.permission.a aVar, final a aVar2) {
        mo5 mo5Var;
        if (aVar != null) {
            mo5Var = aVar.b;
        } else {
            mo5Var = null;
        }
        b = mo5Var;
        if (activity != null && aVar != null && vv7.U(activity)) {
            if (((Boolean) PermissionCompatKt.h(aVar).invoke()).booleanValue()) {
                mo5 mo5Var2 = b;
                if (mo5Var2 != null) {
                    mo5Var2.c(new String[]{aVar.a});
                    return;
                }
                return;
            }
            c = aVar2;
            if (activity instanceof FragmentActivity) {
                PermissionFragmentKt.d(activity, aVar, new vu2() { // from class: com.snaptube.permission.PermissionHelper$requestPermission$1
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Boolean) obj).booleanValue());
                        return dd8.a;
                    }

                    public final void invoke(boolean z) {
                        mo5 mo5Var3;
                        if (!z) {
                            PermissionHelper.a.f();
                            return;
                        }
                        PermissionHelper permissionHelper = PermissionHelper.a;
                        String str = a.this.a;
                        cr3.e(str, "request.mPermissionName");
                        permissionHelper.k(str);
                        mo5Var3 = PermissionHelper.b;
                        if (mo5Var3 != null) {
                            mo5Var3.c(new String[]{a.this.a});
                        }
                    }
                }, new tu2() { // from class: com.snaptube.permission.PermissionHelper$requestPermission$2
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m80invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m80invoke() {
                        PermissionHelper.a aVar3;
                        aVar3 = PermissionHelper.c;
                        if (aVar3 != null) {
                            aVar3.a();
                        }
                        PermissionHelper.a aVar4 = PermissionHelper.a.this;
                        if (aVar4 != null) {
                            aVar4.a();
                        }
                    }
                });
                return;
            }
            return;
        }
        g(null);
    }

    public final void j(Fragment fragment, final com.snaptube.permission.a aVar, final a aVar2) {
        mo5 mo5Var;
        if (aVar != null) {
            mo5Var = aVar.b;
        } else {
            mo5Var = null;
        }
        b = mo5Var;
        if (fragment != null && aVar != null && e(fragment)) {
            if (((Boolean) PermissionCompatKt.h(aVar).invoke()).booleanValue()) {
                mo5 mo5Var2 = b;
                if (mo5Var2 != null) {
                    mo5Var2.c(new String[]{aVar.a});
                    return;
                }
                return;
            }
            c = aVar2;
            PermissionFragmentKt.d(fragment, aVar, new vu2() { // from class: com.snaptube.permission.PermissionHelper$requestPermission$3
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Boolean) obj).booleanValue());
                    return dd8.a;
                }

                public final void invoke(boolean z) {
                    mo5 mo5Var3;
                    if (!z) {
                        PermissionHelper.a.f();
                        return;
                    }
                    PermissionHelper permissionHelper = PermissionHelper.a;
                    String str = a.this.a;
                    cr3.e(str, "request.mPermissionName");
                    permissionHelper.k(str);
                    mo5Var3 = PermissionHelper.b;
                    if (mo5Var3 != null) {
                        mo5Var3.c(new String[]{a.this.a});
                    }
                }
            }, new tu2() { // from class: com.snaptube.permission.PermissionHelper$requestPermission$4
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m81invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m81invoke() {
                    PermissionHelper.a aVar3;
                    aVar3 = PermissionHelper.c;
                    if (aVar3 != null) {
                        aVar3.a();
                    }
                    PermissionHelper.a aVar4 = PermissionHelper.a.this;
                    if (aVar4 != null) {
                        aVar4.a();
                    }
                }
            });
            return;
        }
        g(null);
    }

    public final void k(String str) {
        a aVar;
        if ((cr3.a("android.permission.WRITE_EXTERNAL_STORAGE", str) || cr3.a("android.permission.MANAGE_EXTERNAL_STORAGE", str)) && (aVar = c) != null) {
            aVar.b();
        }
    }
}
