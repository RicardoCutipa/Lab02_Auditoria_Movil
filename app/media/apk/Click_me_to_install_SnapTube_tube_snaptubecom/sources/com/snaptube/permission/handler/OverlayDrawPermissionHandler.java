package com.snaptube.permission.handler;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.permission.PermissionCompatKt;
import com.snaptube.permission.handler.OverlayDrawPermissionHandler;
import com.snaptube.ui.library.R$drawable;
import com.wandoujia.base.R$string;
import kotlin.Metadata;
import o.cr3;
import o.dd8;
import o.ig1;
import o.j24;
import o.jg1;
import o.jo5;
import o.n6;
import o.r6;
import o.rd3;
import o.sq5;
import o.t6;
import o.tu2;
import o.vu2;
/* loaded from: classes3.dex */
public final class OverlayDrawPermissionHandler extends rd3 {
    public final Fragment b;
    public final com.snaptube.permission.a c;
    public t6 d;
    public sq5 e;
    public vu2 f;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/snaptube/permission/handler/OverlayDrawPermissionHandler$1", "Lo/jg1;", "Lo/j24;", "owner", "Lo/dd8;", "u", "(Lo/j24;)V", "onDestroy", "base_release"}, k = 1, mv = {1, 8, 0})
    /* renamed from: com.snaptube.permission.handler.OverlayDrawPermissionHandler$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 implements jg1 {
        public AnonymousClass1() {
        }

        public static final void c(OverlayDrawPermissionHandler overlayDrawPermissionHandler, ActivityResult activityResult) {
            vu2 vu2Var;
            cr3.f(overlayDrawPermissionHandler, "this$0");
            if (activityResult.b() == 0 && (vu2Var = overlayDrawPermissionHandler.f) != null) {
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
            t6 t6Var = OverlayDrawPermissionHandler.this.d;
            if (t6Var != null) {
                t6Var.unregister();
            }
            OverlayDrawPermissionHandler.this.d = null;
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
            OverlayDrawPermissionHandler overlayDrawPermissionHandler = OverlayDrawPermissionHandler.this;
            Fragment g = overlayDrawPermissionHandler.g();
            r6 r6Var = new r6();
            final OverlayDrawPermissionHandler overlayDrawPermissionHandler2 = OverlayDrawPermissionHandler.this;
            overlayDrawPermissionHandler.d = g.registerForActivityResult(r6Var, new n6() { // from class: o.ek5
                @Override // o.n6
                public final void onActivityResult(Object obj) {
                    OverlayDrawPermissionHandler.AnonymousClass1.c(OverlayDrawPermissionHandler.this, (ActivityResult) obj);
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
            cr3.f(sq5Var, "pictureMessageDialog");
            this.a.invoke();
            jo5.b("click", "float_windows_play_auth");
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            this.b.invoke();
            sq5Var.dismiss();
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            cr3.f(sq5Var, "dialog");
            this.b.invoke();
            sq5Var.dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayDrawPermissionHandler(Fragment fragment, com.snaptube.permission.a aVar) {
        super(aVar);
        cr3.f(fragment, "fragment");
        cr3.f(aVar, "permissionRequest");
        this.b = fragment;
        this.c = aVar;
        fragment.getLifecycle().a(new AnonymousClass1());
    }

    public static final void l(tu2 tu2Var, OverlayDrawPermissionHandler overlayDrawPermissionHandler, DialogInterface dialogInterface) {
        cr3.f(tu2Var, "$onDismiss");
        cr3.f(overlayDrawPermissionHandler, "this$0");
        tu2Var.invoke();
        overlayDrawPermissionHandler.e = null;
    }

    @Override // o.rd3
    public void a() {
        FragmentActivity activity;
        sq5 sq5Var = this.e;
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
        this.f = vu2Var;
        if (i().j) {
            k(new tu2() { // from class: com.snaptube.permission.handler.OverlayDrawPermissionHandler$requestPermission$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m86invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m86invoke() {
                    vu2.this.invoke("Dialog");
                    tu2Var2.invoke();
                }
            }, new tu2() { // from class: com.snaptube.permission.handler.OverlayDrawPermissionHandler$requestPermission$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m87invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m87invoke() {
                    tu2.this.invoke();
                    OverlayDrawPermissionHandler overlayDrawPermissionHandler = this;
                    final vu2 vu2Var2 = vu2Var;
                    overlayDrawPermissionHandler.j(new tu2() { // from class: com.snaptube.permission.handler.OverlayDrawPermissionHandler$requestPermission$2.1
                        {
                            super(0);
                        }

                        @Override // o.tu2
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m88invoke();
                            return dd8.a;
                        }

                        /* renamed from: invoke  reason: collision with other method in class */
                        public final void m88invoke() {
                            vu2.this.invoke("Settings");
                        }
                    });
                }
            });
            return;
        }
        tu2Var3.invoke();
        j(new tu2() { // from class: com.snaptube.permission.handler.OverlayDrawPermissionHandler$requestPermission$3
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m89invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m89invoke() {
                vu2.this.invoke("Settings");
            }
        });
    }

    public final Fragment g() {
        return this.b;
    }

    public final Intent h(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            String packageName = context.getPackageName();
            Uri parse = Uri.parse("package:" + packageName);
            cr3.e(parse, "parse(this)");
            return new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", parse);
        }
        return PermissionCompatKt.d(context);
    }

    public com.snaptube.permission.a i() {
        return this.c;
    }

    public void j(tu2 tu2Var) {
        t6 t6Var;
        cr3.f(tu2Var, "onResult");
        try {
            Context context = this.b.getContext();
            dd8 dd8Var = null;
            if (context != null && (t6Var = this.d) != null) {
                t6Var.launch(h(context));
                dd8Var = dd8.a;
            }
            if (dd8Var == null) {
                tu2Var.invoke();
            }
        } catch (Exception unused) {
            tu2Var.invoke();
        }
    }

    public void k(final tu2 tu2Var, tu2 tu2Var2) {
        Context context;
        cr3.f(tu2Var, "onDismiss");
        cr3.f(tu2Var2, "onNextStep");
        sq5 sq5Var = this.e;
        if ((sq5Var == null || !sq5Var.isShowing()) && (context = this.b.getContext()) != null) {
            sq5 b = sq5.a.f654o.a(context).z(ContextCompat.getDrawable(context, R$drawable.pic_pip_window_permission)).F(context.getString(R$string.floating_window_dialog_title)).B(context.getString(R$string.allow_permission)).a(false).e(new a(tu2Var2, tu2Var)).b();
            this.e = b;
            if (b != null) {
                b.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.dk5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        OverlayDrawPermissionHandler.l(tu2.this, this, dialogInterface);
                    }
                });
            }
            sq5 sq5Var2 = this.e;
            if (sq5Var2 != null) {
                sq5Var2.show();
            }
        }
    }
}
