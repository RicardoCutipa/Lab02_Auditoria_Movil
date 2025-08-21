package com.snaptube.permission.handler;

import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import com.snaptube.permission.a;
import com.snaptube.permission.handler.NotificationPermissionHandler;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Map;
import kotlin.Metadata;
import o.cr3;
import o.ig1;
import o.j24;
import o.jg1;
import o.n6;
import o.q6;
import o.r6;
import o.rd3;
import o.t6;
import o.tu2;
import o.vu2;
/* loaded from: classes3.dex */
public final class NotificationPermissionHandler extends rd3 {
    public final Fragment b;
    public final a c;
    public t6 d;
    public t6 e;
    public vu2 f;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/snaptube/permission/handler/NotificationPermissionHandler$1", "Lo/jg1;", "Lo/j24;", "owner", "Lo/dd8;", "u", "(Lo/j24;)V", "onDestroy", "base_release"}, k = 1, mv = {1, 8, 0})
    /* renamed from: com.snaptube.permission.handler.NotificationPermissionHandler$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 implements jg1 {
        public AnonymousClass1() {
        }

        public static final void d(NotificationPermissionHandler notificationPermissionHandler, Map map) {
            cr3.f(notificationPermissionHandler, "this$0");
            cr3.e(map, "grantResults");
            notificationPermissionHandler.k(map);
        }

        public static final void e(NotificationPermissionHandler notificationPermissionHandler, ActivityResult activityResult) {
            vu2 vu2Var;
            cr3.f(notificationPermissionHandler, "this$0");
            if (activityResult.b() == 0 && (vu2Var = notificationPermissionHandler.f) != null) {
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
            t6 t6Var = NotificationPermissionHandler.this.d;
            if (t6Var != null) {
                t6Var.unregister();
            }
            NotificationPermissionHandler.this.d = null;
            t6 t6Var2 = NotificationPermissionHandler.this.e;
            if (t6Var2 != null) {
                t6Var2.unregister();
            }
            NotificationPermissionHandler.this.e = null;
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
            NotificationPermissionHandler notificationPermissionHandler = NotificationPermissionHandler.this;
            Fragment j = notificationPermissionHandler.j();
            q6 q6Var = new q6();
            final NotificationPermissionHandler notificationPermissionHandler2 = NotificationPermissionHandler.this;
            notificationPermissionHandler.d = j.registerForActivityResult(q6Var, new n6() { // from class: o.eb5
                @Override // o.n6
                public final void onActivityResult(Object obj) {
                    NotificationPermissionHandler.AnonymousClass1.d(NotificationPermissionHandler.this, (Map) obj);
                }
            });
            NotificationPermissionHandler notificationPermissionHandler3 = NotificationPermissionHandler.this;
            Fragment j2 = notificationPermissionHandler3.j();
            r6 r6Var = new r6();
            final NotificationPermissionHandler notificationPermissionHandler4 = NotificationPermissionHandler.this;
            notificationPermissionHandler3.e = j2.registerForActivityResult(r6Var, new n6() { // from class: o.fb5
                @Override // o.n6
                public final void onActivityResult(Object obj) {
                    NotificationPermissionHandler.AnonymousClass1.e(NotificationPermissionHandler.this, (ActivityResult) obj);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationPermissionHandler(Fragment fragment, a aVar) {
        super(aVar);
        cr3.f(fragment, "fragment");
        cr3.f(aVar, "permissionRequest");
        this.b = fragment;
        this.c = aVar;
        fragment.getLifecycle().a(new AnonymousClass1());
    }

    @Override // o.rd3
    public void a() {
    }

    @Override // o.rd3
    public void b(vu2 vu2Var, tu2 tu2Var, tu2 tu2Var2, tu2 tu2Var3) {
        cr3.f(vu2Var, "permissionFinish");
        cr3.f(tu2Var, "onSystemRequest");
        cr3.f(tu2Var2, "showRationale");
        cr3.f(tu2Var3, "onGoToSettings");
        this.f = vu2Var;
        if (this.b.getActivity() != null) {
            if (i()) {
                t6 t6Var = this.d;
                if (t6Var != null) {
                    t6Var.launch(new String[]{"android.permission.POST_NOTIFICATIONS"});
                }
                tu2Var.invoke();
                return;
            }
            vu2Var.invoke("System");
        }
    }

    public final boolean i() {
        return !GlobalConfig.isNotificationPermissionAsked();
    }

    public final Fragment j() {
        return this.b;
    }

    public final void k(Map map) {
        GlobalConfig.setNotificationPermissionAsked();
        vu2 vu2Var = this.f;
        if (vu2Var != null) {
            vu2Var.invoke("System");
        }
    }
}
