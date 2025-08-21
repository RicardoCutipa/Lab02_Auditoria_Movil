package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.firebase.crashlytics.internal.Logger;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import m2.c;
import s1.u;
/* loaded from: classes.dex */
public class IdManager implements InstallIdProvider {
    public static final String DEFAULT_VERSION_NAME = "0.0";

    /* renamed from: f  reason: collision with root package name */
    public static final Pattern f655f = Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: g  reason: collision with root package name */
    public static final String f656g = Pattern.quote("/");

    /* renamed from: a  reason: collision with root package name */
    public final InstallerPackageNameProvider f657a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f658b;

    /* renamed from: c  reason: collision with root package name */
    public final String f659c;

    /* renamed from: d  reason: collision with root package name */
    public final c f660d;
    public String e;

    public IdManager(Context context, String str, c cVar) {
        if (context != null) {
            if (str != null) {
                this.f658b = context;
                this.f659c = str;
                this.f660d = cVar;
                this.f657a = new InstallerPackageNameProvider();
                return;
            }
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        throw new IllegalArgumentException("appContext must not be null");
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        String uuid = UUID.randomUUID().toString();
        if (uuid == null) {
            lowerCase = null;
        } else {
            lowerCase = f655f.matcher(uuid).replaceAll("").toLowerCase(Locale.US);
        }
        Logger logger = Logger.getLogger();
        logger.d("Created new Crashlytics IID: " + lowerCase);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final synchronized void b(String str, String str2, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        Logger logger = Logger.getLogger();
        logger.d("Migrating legacy Crashlytics IID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", str).putString("firebase.installation.id", str2).apply();
        sharedPreferences2.edit().remove("crashlytics.installation.id").remove("crashlytics.advertising.id").apply();
    }

    public String getAppIdentifier() {
        return this.f659c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InstallIdProvider
    public synchronized String getCrashlyticsInstallId() {
        String str;
        String str2 = this.e;
        if (str2 != null) {
            return str2;
        }
        SharedPreferences sharedPrefs = CommonUtils.getSharedPrefs(this.f658b);
        u id = this.f660d.getId();
        String string = sharedPrefs.getString("firebase.installation.id", null);
        try {
            str = (String) Utils.awaitEvenIfOnMainThread(id);
        } catch (Exception e) {
            Logger.getLogger().d("Failed to retrieve installation id", e);
            if (string != null) {
                str = string;
            } else {
                str = null;
            }
        }
        if (string == null) {
            SharedPreferences legacySharedPrefs = CommonUtils.getLegacySharedPrefs(this.f658b);
            String string2 = legacySharedPrefs.getString("crashlytics.installation.id", null);
            Logger.getLogger().d("No cached FID; legacy id is " + string2);
            if (string2 == null) {
                this.e = a(sharedPrefs, str);
            } else {
                this.e = string2;
                b(string2, str, sharedPrefs, legacySharedPrefs);
            }
            return this.e;
        }
        if (string.equals(str)) {
            this.e = sharedPrefs.getString("crashlytics.installation.id", null);
            Logger.getLogger().d("Found matching FID, using Crashlytics IID: " + this.e);
            if (this.e == null) {
                this.e = a(sharedPrefs, str);
            }
        } else {
            this.e = a(sharedPrefs, str);
        }
        return this.e;
    }

    public String getInstallerPackageName() {
        String str;
        InstallerPackageNameProvider installerPackageNameProvider = this.f657a;
        Context context = this.f658b;
        synchronized (installerPackageNameProvider) {
            if (installerPackageNameProvider.f661a == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                installerPackageNameProvider.f661a = installerPackageName;
            }
            if ("".equals(installerPackageNameProvider.f661a)) {
                str = null;
            } else {
                str = installerPackageNameProvider.f661a;
            }
        }
        return str;
    }

    public String getModelName() {
        Locale locale = Locale.US;
        String str = Build.MANUFACTURER;
        String str2 = f656g;
        return String.format(locale, "%s/%s", str.replaceAll(str2, ""), Build.MODEL.replaceAll(str2, ""));
    }

    public String getOsBuildVersionString() {
        return Build.VERSION.INCREMENTAL.replaceAll(f656g, "");
    }

    public String getOsDisplayVersionString() {
        return Build.VERSION.RELEASE.replaceAll(f656g, "");
    }
}
