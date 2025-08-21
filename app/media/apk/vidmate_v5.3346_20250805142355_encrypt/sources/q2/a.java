package q2;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import g.a;
import h2.c;
/* compiled from: DataCollectionConfigStorage.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final c f4116a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4117b;

    public a(Context context, String str, c cVar) {
        boolean z5;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            Object obj = g.a.f1429a;
            if (i6 >= 24) {
                context = a.c.a(context);
            } else {
                context = null;
            }
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f4116a = cVar;
        boolean z6 = true;
        if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
            z5 = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
        } else {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                    z6 = applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            z5 = z6;
        }
        this.f4117b = z5;
    }
}
