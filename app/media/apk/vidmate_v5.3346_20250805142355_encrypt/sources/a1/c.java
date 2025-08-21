package a1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.video.fun.app.R;
import javax.annotation.concurrent.GuardedBy;
/* loaded from: classes.dex */
public final class c {
    @GuardedBy("sCache")

    /* renamed from: a  reason: collision with root package name */
    public static final d.f<String, String> f37a = new d.f<>();

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            g1.b a6 = g1.c.a(context);
            return a6.f1484a.getPackageManager().getApplicationLabel(a6.f1484a.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            if (TextUtils.isEmpty(str)) {
                return packageName;
            }
            return str;
        }
    }

    public static String b(Context context, int i6) {
        Resources resources = context.getResources();
        String a6 = a(context);
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 5) {
                        if (i6 != 7) {
                            if (i6 != 9) {
                                if (i6 != 20) {
                                    switch (i6) {
                                        case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                                            return e(context, "common_google_play_services_api_unavailable_text", a6);
                                        case 17:
                                            return e(context, "common_google_play_services_sign_in_failed_text", a6);
                                        case 18:
                                            return resources.getString(R.string.common_google_play_services_updating_text, a6);
                                        default:
                                            return resources.getString(R.string.common_google_play_services_unknown_issue, a6);
                                    }
                                }
                                return e(context, "common_google_play_services_restricted_profile_text", a6);
                            }
                            return resources.getString(R.string.common_google_play_services_unsupported_text, a6);
                        }
                        return e(context, "common_google_play_services_network_error_text", a6);
                    }
                    return e(context, "common_google_play_services_invalid_account_text", a6);
                }
                return resources.getString(R.string.common_google_play_services_enable_text, a6);
            } else if (e1.d.a(context)) {
                return resources.getString(R.string.common_google_play_services_wear_update_text);
            } else {
                return resources.getString(R.string.common_google_play_services_update_text, a6);
            }
        }
        return resources.getString(R.string.common_google_play_services_install_text, a6);
    }

    public static String c(Context context, int i6) {
        Resources resources = context.getResources();
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 5) {
                        if (i6 != 7) {
                            if (i6 != 17) {
                                if (i6 != 20) {
                                    return null;
                                }
                                return d(context, "common_google_play_services_restricted_profile_title");
                            }
                            return d(context, "common_google_play_services_sign_in_failed_title");
                        }
                        return d(context, "common_google_play_services_network_error_title");
                    }
                    return d(context, "common_google_play_services_invalid_account_title");
                }
                return resources.getString(R.string.common_google_play_services_enable_title);
            }
            return resources.getString(R.string.common_google_play_services_update_title);
        }
        return resources.getString(R.string.common_google_play_services_install_title);
    }

    public static String d(Context context, String str) {
        Resources resources;
        String str2;
        String str3;
        d.f<String, String> fVar = f37a;
        synchronized (fVar) {
            String str4 = fVar.get(str);
            if (str4 != null) {
                return str4;
            }
            int i6 = x0.h.e;
            try {
                resources = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
            } catch (PackageManager.NameNotFoundException unused) {
                resources = null;
            }
            if (resources == null) {
                return null;
            }
            int identifier = resources.getIdentifier(str, "string", "com.google.android.gms");
            if (identifier == 0) {
                if (str.length() != 0) {
                    str3 = "Missing resource: ".concat(str);
                } else {
                    str3 = new String("Missing resource: ");
                }
                Log.w("GoogleApiAvailability", str3);
                return null;
            }
            String string = resources.getString(identifier);
            if (TextUtils.isEmpty(string)) {
                if (str.length() != 0) {
                    str2 = "Got empty resource: ".concat(str);
                } else {
                    str2 = new String("Got empty resource: ");
                }
                Log.w("GoogleApiAvailability", str2);
                return null;
            }
            f37a.put(str, string);
            return string;
        }
    }

    public static String e(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String d2 = d(context, str);
        if (d2 == null) {
            d2 = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, d2, str2);
    }
}
