package com.snaptube.permission;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import com.snaptube.ui.library.R$drawable;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.jvm.internal.Ref$ObjectRef;
import o.ai;
import o.cr3;
import o.no5;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public abstract class PermissionCompatKt {
    public static final int a(a aVar) {
        String str = aVar.a;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1925850455) {
                if (hashCode != -1813079487) {
                    if (hashCode == 1365911975 && str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                        return R$drawable.pic_file_download;
                    }
                } else if (str.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                    return R$drawable.pic_tool_turnon;
                }
            } else if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                return 0;
            }
        }
        String str2 = aVar.a;
        throw new IllegalArgumentException("Illegal permissionName " + str2);
    }

    public static final int b(a aVar) {
        String str = aVar.a;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1925850455) {
                if (hashCode != -1813079487) {
                    if (hashCode == 1365911975 && str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                        return R$string.storage_dialog_subtitle;
                    }
                } else if (str.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                    return R$string.storage_dialog_title;
                }
            } else if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                return 0;
            }
        }
        String str2 = aVar.a;
        throw new IllegalArgumentException("Illegal permissionName " + str2);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, android.content.Intent] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.content.Intent] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, android.content.Intent] */
    public static final Intent c(Context context) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
        if (context != null) {
            ?? intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
            String packageName = context.getPackageName();
            intent.setData(Uri.parse("package:" + packageName));
            ref$ObjectRef.element = intent;
            if (!g(context, intent)) {
                ref$ObjectRef.element = new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
            }
        }
        return (Intent) ref$ObjectRef.element;
    }

    public static final Intent d(Context context) {
        cr3.f(context, "context");
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        String packageName = context.getPackageName();
        intent.setData(Uri.parse("package:" + packageName));
        return intent;
    }

    public static final String e(Context context, a aVar) {
        int b;
        cr3.f(context, "context");
        cr3.f(aVar, "permissionRequest");
        String str = aVar.e;
        if (str != null && str.length() != 0) {
            String str2 = aVar.e;
            cr3.e(str2, "{\n    permissionRequest.messageStr\n  }");
            return str2;
        }
        Integer valueOf = Integer.valueOf(aVar.d);
        if (valueOf.intValue() <= 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            b = valueOf.intValue();
        } else {
            b = b(aVar);
        }
        String string = context.getString(b);
        cr3.e(string, "{\n    context.getString(…d(permissionRequest))\n  }");
        return string;
    }

    public static final int f(a aVar) {
        cr3.f(aVar, "permissionRequest");
        Integer valueOf = Integer.valueOf(aVar.i);
        if (valueOf.intValue() <= 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return a(aVar);
    }

    public static final boolean g(Context context, Intent intent) {
        if (context == null || intent == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        cr3.e(packageManager, "context.packageManager");
        if (packageManager.queryIntentActivities(intent, 65536).size() <= 0) {
            return false;
        }
        return true;
    }

    public static final tu2 h(a aVar) {
        if (aVar == null) {
            return new tu2() { // from class: com.snaptube.permission.PermissionCompatKt$hasPermission$1
                @Override // o.tu2
                @NotNull
                public final Boolean invoke() {
                    return Boolean.FALSE;
                }
            };
        }
        String str = aVar.a;
        if (str != null) {
            switch (str.hashCode()) {
                case -1925850455:
                    if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                        return new tu2() { // from class: com.snaptube.permission.PermissionCompatKt$hasPermission$4
                            @Override // o.tu2
                            @NotNull
                            public final Boolean invoke() {
                                return Boolean.valueOf(no5.k("android.permission.POST_NOTIFICATIONS"));
                            }
                        };
                    }
                    break;
                case -1813079487:
                    if (str.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                        return new tu2() { // from class: com.snaptube.permission.PermissionCompatKt$hasPermission$3
                            @Override // o.tu2
                            @NotNull
                            public final Boolean invoke() {
                                if (ai.c()) {
                                    return Boolean.valueOf(no5.b());
                                }
                                int i = Build.VERSION.SDK_INT;
                                throw new IllegalArgumentException("Illegal sdkVersion:" + i + " permissionName MANAGE_EXTERNAL_STORAGE");
                            }
                        };
                    }
                    break;
                case -1561629405:
                    if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                        return new tu2() { // from class: com.snaptube.permission.PermissionCompatKt$hasPermission$5
                            @Override // o.tu2
                            @NotNull
                            public final Boolean invoke() {
                                return Boolean.valueOf(no5.f());
                            }
                        };
                    }
                    break;
                case 1365911975:
                    if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                        return new tu2() { // from class: com.snaptube.permission.PermissionCompatKt$hasPermission$2
                            @Override // o.tu2
                            @NotNull
                            public final Boolean invoke() {
                                return Boolean.valueOf(no5.m());
                            }
                        };
                    }
                    break;
                case 1534164036:
                    if (str.equals("permission.PICTURE_IN_PICTURE")) {
                        return new tu2() { // from class: com.snaptube.permission.PermissionCompatKt$hasPermission$6
                            @Override // o.tu2
                            @NotNull
                            public final Boolean invoke() {
                                return Boolean.valueOf(no5.i(GlobalConfig.getAppContext()));
                            }
                        };
                    }
                    break;
            }
        }
        String str2 = aVar.a;
        throw new IllegalArgumentException("Illegal permissionName " + str2);
    }
}
