package x0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final int f4648a;

    /* renamed from: b  reason: collision with root package name */
    public static final f f4649b;

    static {
        boolean z5 = i.f4650a;
        f4648a = 12451000;
        f4649b = new f();
    }

    public Intent a(int i6, Context context, String str) {
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3) {
                return null;
            }
            int i7 = a1.x.f92a;
            Uri fromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(fromParts);
            return intent;
        } else if (context != null && e1.d.a(context)) {
            int i8 = a1.x.f92a;
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        } else {
            StringBuilder c6 = c.b.c("gcore_");
            c6.append(f4648a);
            c6.append("-");
            if (!TextUtils.isEmpty(str)) {
                c6.append(str);
            }
            c6.append("-");
            if (context != null) {
                c6.append(context.getPackageName());
            }
            c6.append("-");
            if (context != null) {
                try {
                    c6.append(g1.c.a(context).b(context.getPackageName(), 0).versionCode);
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            String sb = c6.toString();
            int i9 = a1.x.f92a;
            Intent intent3 = new Intent("android.intent.action.VIEW");
            Uri.Builder appendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
            if (!TextUtils.isEmpty(sb)) {
                appendQueryParameter.appendQueryParameter("pcampaignid", sb);
            }
            intent3.setData(appendQueryParameter.build());
            intent3.setPackage("com.android.vending");
            intent3.addFlags(524288);
            return intent3;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:1|(2:2|3)|4|(2:8|(2:10|(2:12|13))(2:15|16))|17|(4:19|(3:21|(1:27)(1:25)|26)|28|(13:30|(1:32)(1:93)|33|(2:89|90)|35|36|37|38|(1:40)(1:(7:67|(1:69)(1:86)|(1:71)|(1:73)(4:74|(2:80|81)|76|(1:78)(1:79))|42|(2:(4:46|47|48|(2:49|(2:51|(1:53))(2:54|55)))|45)(0)|(1:59)(1:60))(1:66))|41|42|(0)(0)|(0)(0)))|94|(0)(0)|33|(0)|35|36|37|38|(0)(0)|41|42|(0)(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015f, code lost:
        android.util.Log.w("GooglePlayServicesUtil", java.lang.String.valueOf(r5).concat(" requires Google Play services, but they are missing."));
     */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ab A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int b(android.content.Context r12, int r13) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.f.b(android.content.Context, int):int");
    }
}
