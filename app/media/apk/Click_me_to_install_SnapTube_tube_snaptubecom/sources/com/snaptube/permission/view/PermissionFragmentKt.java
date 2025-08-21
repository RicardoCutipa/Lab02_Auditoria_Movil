package com.snaptube.permission.view;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.snaptube.permission.PermissionCompatKt;
import com.snaptube.permission.a;
import o.cr3;
import o.dd8;
import o.jo5;
import o.po5;
import o.rd3;
import o.tu2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public abstract class PermissionFragmentKt {
    public static final PermissionFragment a(FragmentManager fragmentManager, a aVar) {
        FragmentTransaction beginTransaction;
        cr3.f(fragmentManager, "fragmentManager");
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag("com.snaptube.permission.PermissionFragment");
        PermissionFragment a = PermissionFragment.j.a(aVar);
        if (findFragmentByTag != null) {
            beginTransaction = fragmentManager.beginTransaction().remove(findFragmentByTag);
        } else {
            beginTransaction = fragmentManager.beginTransaction();
        }
        cr3.e(beginTransaction, "if (target != null) {\n  ….beginTransaction()\n    }");
        beginTransaction.add(a, "com.snaptube.permission.PermissionFragment").commitNowAllowingStateLoss();
        return a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        if (r0.equals("android.permission.WRITE_EXTERNAL_STORAGE") != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
        if (r0.equals("android.permission.READ_EXTERNAL_STORAGE") != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
        return new com.snaptube.permission.handler.StoragePermissionHandler(r2, r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final o.rd3 b(androidx.fragment.app.Fragment r2, com.snaptube.permission.a r3) {
        /*
            java.lang.String r0 = "fragment"
            o.cr3.f(r2, r0)
            if (r3 == 0) goto L9b
            java.lang.String r0 = r3.a
            if (r0 == 0) goto L82
            int r1 = r0.hashCode()
            switch(r1) {
                case -1925850455: goto L55;
                case -1813079487: goto L47;
                case -1561629405: goto L39;
                case -406040016: goto L2b;
                case 1365911975: goto L22;
                case 1534164036: goto L14;
                default: goto L12;
            }
        L12:
            goto L82
        L14:
            java.lang.String r1 = "permission.PICTURE_IN_PICTURE"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L82
            com.snaptube.permission.handler.PIPPermissionHandler r0 = new com.snaptube.permission.handler.PIPPermissionHandler
            r0.<init>(r2, r3)
            goto L68
        L22:
            java.lang.String r1 = "android.permission.WRITE_EXTERNAL_STORAGE"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L82
            goto L33
        L2b:
            java.lang.String r1 = "android.permission.READ_EXTERNAL_STORAGE"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L82
        L33:
            com.snaptube.permission.handler.StoragePermissionHandler r0 = new com.snaptube.permission.handler.StoragePermissionHandler
            r0.<init>(r2, r3)
            goto L68
        L39:
            java.lang.String r1 = "android.permission.SYSTEM_ALERT_WINDOW"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L82
            com.snaptube.permission.handler.OverlayDrawPermissionHandler r0 = new com.snaptube.permission.handler.OverlayDrawPermissionHandler
            r0.<init>(r2, r3)
            goto L68
        L47:
            java.lang.String r1 = "android.permission.MANAGE_EXTERNAL_STORAGE"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L82
            com.snaptube.permission.handler.AllFilesPermissionHandler r0 = new com.snaptube.permission.handler.AllFilesPermissionHandler
            r0.<init>(r2, r3)
            goto L68
        L55:
            java.lang.String r1 = "android.permission.POST_NOTIFICATIONS"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L82
            boolean r0 = o.ai.e()
            if (r0 == 0) goto L69
            com.snaptube.permission.handler.NotificationPermissionHandler r0 = new com.snaptube.permission.handler.NotificationPermissionHandler
            r0.<init>(r2, r3)
        L68:
            return r0
        L69:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            int r3 = android.os.Build.VERSION.SDK_INT
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Illegal request POST_NOTIFICATIONS permission, version sdk_int to low:"
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L82:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Illegal permissionName "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L9b:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "permissionRequest is null"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.permission.view.PermissionFragmentKt.b(androidx.fragment.app.Fragment, com.snaptube.permission.a):o.rd3");
    }

    public static final void c(FragmentManager fragmentManager) {
        cr3.f(fragmentManager, "fragmentManager");
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag("com.snaptube.permission.PermissionFragment");
        if (findFragmentByTag != null) {
            fragmentManager.beginTransaction().remove(findFragmentByTag).commitAllowingStateLoss();
            if (findFragmentByTag instanceof PermissionFragment) {
                ((PermissionFragment) findFragmentByTag).P2(true);
            }
        }
    }

    public static final void d(Object obj, final a aVar, final vu2 vu2Var, final tu2 tu2Var) {
        FragmentManager supportFragmentManager;
        FragmentActivity fragmentActivity;
        cr3.f(aVar, "permissionRequest");
        cr3.f(vu2Var, "permissionFinish");
        cr3.f(tu2Var, "onGoToSettings");
        boolean z = obj instanceof Fragment;
        if (z) {
            supportFragmentManager = ((Fragment) obj).getChildFragmentManager();
        } else if (obj instanceof FragmentActivity) {
            supportFragmentManager = ((FragmentActivity) obj).getSupportFragmentManager();
        } else {
            throw new IllegalArgumentException("Illegal permission host, Must be Fragment or FragmentActivity");
        }
        final FragmentManager fragmentManager = supportFragmentManager;
        cr3.e(fragmentManager, "when (requestHost) {\n   …gmentActivity\")\n    }\n  }");
        if (z) {
            fragmentActivity = ((Fragment) obj).getActivity();
        } else if (obj instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) obj;
        } else {
            throw new IllegalArgumentException("Illegal permission host, Must be Fragment or FragmentActivity");
        }
        final FragmentActivity fragmentActivity2 = fragmentActivity;
        final PermissionFragment a = a(fragmentManager, aVar);
        final rd3 L2 = a.L2();
        if (L2 != null) {
            if (aVar.j) {
                jo5.e(aVar.a, "System", aVar.c);
            }
            L2.b(new vu2() { // from class: com.snaptube.permission.view.PermissionFragmentKt$requestPermission$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return dd8.a;
                }

                public final void invoke(@NotNull String str) {
                    cr3.f(str, "it");
                    Boolean bool = (Boolean) PermissionCompatKt.h(a.this).invoke();
                    boolean booleanValue = bool.booleanValue();
                    boolean booleanValue2 = ((Boolean) PermissionCompatKt.h(a.this).invoke()).booleanValue();
                    a aVar2 = a.this;
                    jo5.f(booleanValue2, aVar2.a, str, aVar2.c);
                    if (booleanValue || !a.this.j || cr3.a(str, "Dialog")) {
                        L2.a();
                        PermissionFragmentKt.c(fragmentManager);
                    }
                    a aVar3 = a.this;
                    if (aVar3.f || !aVar3.j) {
                        vu2Var.invoke(bool);
                    }
                }
            }, new tu2() { // from class: com.snaptube.permission.view.PermissionFragmentKt$requestPermission$1$2
                /* renamed from: invoke  reason: collision with other method in class */
                public final void m98invoke() {
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m98invoke();
                    return dd8.a;
                }
            }, new tu2() { // from class: com.snaptube.permission.view.PermissionFragmentKt$requestPermission$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m99invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m99invoke() {
                    a aVar2 = a.this;
                    if (!aVar2.f) {
                        vu2Var.invoke(PermissionCompatKt.h(aVar2).invoke());
                    }
                    PermissionFragmentKt.c(fragmentManager);
                }
            }, new tu2() { // from class: com.snaptube.permission.view.PermissionFragmentKt$requestPermission$1$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m100invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m100invoke() {
                    tu2.this.invoke();
                    if (a.isAdded()) {
                        po5 M2 = a.M2();
                        FragmentActivity fragmentActivity3 = fragmentActivity2;
                        a aVar2 = aVar;
                        String str = aVar2.a;
                        String str2 = aVar2.c;
                        cr3.e(str2, "permissionRequest.mSource");
                        tu2 h = PermissionCompatKt.h(aVar);
                        final a aVar3 = aVar;
                        final rd3 rd3Var = L2;
                        final vu2 vu2Var2 = vu2Var;
                        final FragmentManager fragmentManager2 = fragmentManager;
                        M2.C(fragmentActivity3, str, str2, h, new tu2() { // from class: com.snaptube.permission.view.PermissionFragmentKt$requestPermission$1$4.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m101invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m101invoke() {
                                a aVar4 = a.this;
                                jo5.f(true, aVar4.a, "Settings", aVar4.c);
                                rd3Var.a();
                                vu2Var2.invoke(Boolean.TRUE);
                                PermissionFragmentKt.c(fragmentManager2);
                            }
                        });
                    }
                }
            });
        }
    }
}
