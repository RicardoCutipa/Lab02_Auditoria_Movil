package com.snaptube.permission.handler;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.permission.PermissionCompatKt;
import com.snaptube.permission.handler.StoragePermissionHandler;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.dd8;
import o.ib8;
import o.ig1;
import o.j24;
import o.jg1;
import o.n6;
import o.q6;
import o.r6;
import o.rd3;
import o.sq5;
import o.t6;
import o.tu2;
import o.vu2;
/* loaded from: classes3.dex */
public final class StoragePermissionHandler extends rd3 {
    public final Fragment b;
    public final com.snaptube.permission.a c;
    public sq5 d;
    public t6 e;
    public t6 f;
    public vu2 g;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/snaptube/permission/handler/StoragePermissionHandler$1", "Lo/jg1;", "Lo/j24;", "owner", "Lo/dd8;", "u", "(Lo/j24;)V", "onDestroy", "base_release"}, k = 1, mv = {1, 8, 0})
    /* renamed from: com.snaptube.permission.handler.StoragePermissionHandler$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 implements jg1 {
        public AnonymousClass1() {
        }

        public static final void d(StoragePermissionHandler storagePermissionHandler, Map map) {
            cr3.f(storagePermissionHandler, "this$0");
            cr3.e(map, "grantResults");
            storagePermissionHandler.o(map);
        }

        public static final void e(StoragePermissionHandler storagePermissionHandler, ActivityResult activityResult) {
            vu2 vu2Var;
            cr3.f(storagePermissionHandler, "this$0");
            if (activityResult.b() == 0 && (vu2Var = storagePermissionHandler.g) != null) {
                vu2Var.invoke("Settings");
            }
        }

        @Override // o.jg1
        public /* synthetic */ void F(j24 j24Var) {
            ig1.c(this, j24Var);
        }

        @Override // o.jg1
        public /* synthetic */ void M(j24 j24Var) {
            ig1.d(this, j24Var);
        }

        @Override // o.jg1
        public void onDestroy(j24 j24Var) {
            cr3.f(j24Var, "owner");
            t6 t6Var = StoragePermissionHandler.this.e;
            if (t6Var != null) {
                t6Var.unregister();
            }
            StoragePermissionHandler.this.e = null;
            t6 t6Var2 = StoragePermissionHandler.this.f;
            if (t6Var2 != null) {
                t6Var2.unregister();
            }
            StoragePermissionHandler.this.f = null;
        }

        @Override // o.jg1
        public /* synthetic */ void onStart(j24 j24Var) {
            ig1.e(this, j24Var);
        }

        @Override // o.jg1
        public /* synthetic */ void onStop(j24 j24Var) {
            ig1.f(this, j24Var);
        }

        @Override // o.jg1
        public void u(j24 j24Var) {
            cr3.f(j24Var, "owner");
            StoragePermissionHandler storagePermissionHandler = StoragePermissionHandler.this;
            Fragment l = storagePermissionHandler.l();
            q6 q6Var = new q6();
            final StoragePermissionHandler storagePermissionHandler2 = StoragePermissionHandler.this;
            storagePermissionHandler.e = l.registerForActivityResult(q6Var, new n6() { // from class: o.hp7
                @Override // o.n6
                public final void onActivityResult(Object obj) {
                    StoragePermissionHandler.AnonymousClass1.d(StoragePermissionHandler.this, (Map) obj);
                }
            });
            StoragePermissionHandler storagePermissionHandler3 = StoragePermissionHandler.this;
            Fragment l2 = storagePermissionHandler3.l();
            r6 r6Var = new r6();
            final StoragePermissionHandler storagePermissionHandler4 = StoragePermissionHandler.this;
            storagePermissionHandler3.f = l2.registerForActivityResult(r6Var, new n6() { // from class: o.ip7
                @Override // o.n6
                public final void onActivityResult(Object obj) {
                    StoragePermissionHandler.AnonymousClass1.e(StoragePermissionHandler.this, (ActivityResult) obj);
                }
            });
        }
    }

    /* loaded from: classes3.dex */
    public static final class a implements sq5.b {
        public final /* synthetic */ tu2 a;
        public final /* synthetic */ tu2 b;

        public a(tu2 tu2Var, tu2 tu2Var2) {
            this.a = tu2Var;
            this.b = tu2Var2;
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            this.a.invoke();
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            this.b.invoke();
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            sq5.b.a.a(this, sq5Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoragePermissionHandler(Fragment fragment, com.snaptube.permission.a aVar) {
        super(aVar);
        cr3.f(fragment, "fragment");
        cr3.f(aVar, "permissionRequest");
        this.b = fragment;
        this.c = aVar;
        fragment.getLifecycle().a(new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(Map map) {
        if (cr3.a((Boolean) map.get("android.permission.WRITE_EXTERNAL_STORAGE"), Boolean.FALSE)) {
            FragmentActivity activity = this.b.getActivity();
            if (activity != null && !ActivityCompat.shouldShowRequestPermissionRationale(activity, (String) CollectionsKt___CollectionsKt.W(map.keySet()))) {
                GlobalConfig.setStoragePermissionDeniedWithNoAsk();
                return;
            }
            return;
        }
        vu2 vu2Var = this.g;
        if (vu2Var != null) {
            vu2Var.invoke("System");
        }
    }

    public static final void q(tu2 tu2Var, DialogInterface dialogInterface) {
        cr3.f(tu2Var, "$onDismiss");
        tu2Var.invoke();
    }

    public static final void r(tu2 tu2Var, StoragePermissionHandler storagePermissionHandler, DialogInterface dialogInterface) {
        cr3.f(tu2Var, "$onDismiss");
        cr3.f(storagePermissionHandler, "this$0");
        tu2Var.invoke();
        storagePermissionHandler.d = null;
    }

    @Override // o.rd3
    public void a() {
        FragmentActivity activity;
        sq5 sq5Var = this.d;
        if (sq5Var != null && (activity = this.b.getActivity()) != null && !activity.isFinishing() && activity.getLifecycle().b() != Lifecycle.State.DESTROYED && sq5Var.isShowing()) {
            sq5Var.dismiss();
        }
    }

    @Override // o.rd3
    public void b(final vu2 vu2Var, tu2 tu2Var, final tu2 tu2Var2, final tu2 tu2Var3) {
        cr3.f(vu2Var, "permissionFinish");
        cr3.f(tu2Var, "onSystemRequest");
        cr3.f(tu2Var2, "closeRationale");
        cr3.f(tu2Var3, "onGoToSettings");
        this.g = vu2Var;
        FragmentActivity activity = this.b.getActivity();
        if (activity != null) {
            String str = m().a;
            cr3.e(str, "permissionRequest.mPermissionName");
            if (k(activity, str)) {
                t6 t6Var = this.e;
                if (t6Var != null) {
                    t6Var.launch(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
                }
                tu2Var.invoke();
            } else if (m().j) {
                p(new tu2() { // from class: com.snaptube.permission.handler.StoragePermissionHandler$requestPermission$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m94invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m94invoke() {
                        vu2.this.invoke("Dialog");
                        tu2Var2.invoke();
                    }
                }, new tu2() { // from class: com.snaptube.permission.handler.StoragePermissionHandler$requestPermission$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m95invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m95invoke() {
                        tu2.this.invoke();
                        StoragePermissionHandler storagePermissionHandler = this;
                        final vu2 vu2Var2 = vu2Var;
                        storagePermissionHandler.n(new tu2() { // from class: com.snaptube.permission.handler.StoragePermissionHandler$requestPermission$1$2.1
                            {
                                super(0);
                            }

                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m96invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m96invoke() {
                                vu2.this.invoke("Settings");
                            }
                        });
                    }
                });
            } else {
                tu2Var3.invoke();
                n(new tu2() { // from class: com.snaptube.permission.handler.StoragePermissionHandler$requestPermission$1$3
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m97invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m97invoke() {
                        vu2.this.invoke("Settings");
                    }
                });
            }
        }
    }

    public final boolean k(Activity activity, String str) {
        if (GlobalConfig.isStoragePermissionDeniedWithNoAsk() && !ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
            return false;
        }
        return true;
    }

    public final Fragment l() {
        return this.b;
    }

    public com.snaptube.permission.a m() {
        return this.c;
    }

    public void n(tu2 tu2Var) {
        t6 t6Var;
        cr3.f(tu2Var, "onResult");
        try {
            Context context = this.b.getContext();
            if (context != null && (t6Var = this.f) != null) {
                t6Var.launch(PermissionCompatKt.d(context));
            }
        } catch (Exception e) {
            boolean i = ib8.i(this.b.getContext());
            ProductionEnv.throwExceptForDebugging("PermissionException", new IllegalArgumentException("isTelevision: " + i, e));
            tu2Var.invoke();
        }
    }

    public void p(final tu2 tu2Var, tu2 tu2Var2) {
        cr3.f(tu2Var, "onDismiss");
        cr3.f(tu2Var2, "onNextStep");
        FragmentActivity activity = this.b.getActivity();
        if (activity != null) {
            sq5 sq5Var = this.d;
            if (sq5Var != null && sq5Var.isShowing()) {
                return;
            }
            sq5 b = sq5.a.f654o.a(activity).B(activity.getString(R$string.ok)).x(activity.getString(R$string.cancel)).F(activity.getString(R$string.storage_dialog_title)).D(PermissionCompatKt.e(activity, m())).u(ContextCompat.getDrawable(activity, PermissionCompatKt.f(m()))).c(m().f).e(new a(tu2Var2, tu2Var)).b();
            this.d = b;
            if (b != null) {
                b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: o.fp7
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        StoragePermissionHandler.q(tu2.this, dialogInterface);
                    }
                });
            }
            sq5 sq5Var2 = this.d;
            if (sq5Var2 != null) {
                sq5Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.gp7
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        StoragePermissionHandler.r(tu2.this, this, dialogInterface);
                    }
                });
            }
            sq5 sq5Var3 = this.d;
            if (sq5Var3 != null) {
                sq5Var3.show();
            }
        }
    }
}
