package o;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.share.GenericFileProvider;
import java.io.File;
/* loaded from: classes4.dex */
public abstract class e7 {
    public static String a;
    public static long b;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            q48.l(PhoenixApplication.y(), R.string.open_file_not_exist);
        }
    }

    public static Intent a(Context context, String str, String str2) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        String f = f(context, intent);
        if (!TextUtils.isEmpty(f)) {
            try {
                intent.setClass(context, Class.forName(f));
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("phoenix.intent.extra.TITLE", str2);
        }
        intent.putExtra("phoenix.intent.extra.URL", str);
        return intent;
    }

    public static String b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf < 0) {
            return null;
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(lastIndexOf + 1));
    }

    public static Uri c(String str) {
        Uri parse = Uri.parse(str);
        if (parse.getScheme() == null) {
            parse = Uri.fromFile(new File(str));
        }
        return GenericFileProvider.b(PhoenixApplication.y(), parse);
    }

    public static Intent d(Context context) {
        Activity i = vv7.i(context);
        if (i != null) {
            return i.getIntent();
        }
        return null;
    }

    public static ActivityInfo e(Context context, Intent intent, String str) {
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 0)) {
            if (TextUtils.equals(resolveInfo.activityInfo.applicationInfo.packageName, str)) {
                return resolveInfo.activityInfo;
            }
        }
        return null;
    }

    public static String f(Context context, Intent intent) {
        ActivityInfo activityInfo;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 65536)) {
            if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null && activityInfo.applicationInfo != null && PhoenixApplication.y().getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                return resolveInfo.activityInfo.name;
            }
        }
        return null;
    }

    public static String g(Activity activity) {
        Uri referrer;
        if (activity == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 22) {
            referrer = activity.getReferrer();
            if (referrer == null) {
                return "";
            }
            if (TextUtils.equals(referrer.getScheme(), "android-app")) {
                return referrer.getAuthority();
            }
            return referrer.toString();
        }
        return activity.getCallingPackage();
    }

    public static String h(Context context) {
        return g(vv7.i(context));
    }

    public static Context i(Context context) {
        if (vv7.U(context)) {
            return context;
        }
        Activity d = g6.d();
        if (vv7.U(d)) {
            return d;
        }
        return null;
    }

    public static boolean j(Context context, Intent intent) {
        if (intent == null || context.getPackageManager().queryIntentActivities(intent, 0).size() <= 0) {
            return false;
        }
        return true;
    }

    public static void k(Fragment fragment) {
        ActionBar supportActionBar;
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (supportActionBar = ((AppCompatActivity) activity).getSupportActionBar()) != null && supportActionBar.isShowing()) {
            supportActionBar.hide();
        }
    }

    public static boolean l(Context context) {
        if (context.getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    public static boolean m(String str, String str2, String str3) {
        Uri c;
        boolean z;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (!new File(str).exists()) {
            PhoenixApplication.L().post(new a());
            return false;
        } else if (!str3.equalsIgnoreCase(DownloadInfo.ContentType.APP.name()) && !str3.equalsIgnoreCase(DownloadInfo.ContentType.PATCH.name())) {
            Context y = PhoenixApplication.y();
            Intent intent = new Intent("android.intent.action.VIEW");
            if (ai.j()) {
                intent.addFlags(1);
                intent.addFlags(2);
                c = GenericFileProvider.b(y, c(str));
            } else {
                c = c(str);
            }
            if (str3.equalsIgnoreCase(DownloadInfo.ContentType.IMAGE.name())) {
                intent.setDataAndType(c, "image/jpeg");
                intent.setAction("snaptube.intent.action.VIEW_IMAGE");
            } else if (str3.equalsIgnoreCase(DownloadInfo.ContentType.VIDEO.name())) {
                String b2 = b(str);
                if (TextUtils.isEmpty(b2)) {
                    b2 = MimeTypes.VIDEO_MPEG;
                }
                intent.setAction("snaptube.intent.action.VIEW_IMAGE");
                intent.setDataAndType(c, b2);
            } else {
                String b3 = b(str);
                if (!TextUtils.isEmpty(b3)) {
                    intent.setDataAndType(c, b3);
                }
            }
            intent.setFlags(268435456);
            if (ai.j()) {
                intent.addFlags(1);
            }
            try {
                if (j(y, intent)) {
                    synchronized (e7.class) {
                        long nanoTime = System.nanoTime();
                        if (TextUtils.equals(a, str) && (nanoTime - b) / 1000000000 < 5) {
                            z = true;
                        } else {
                            z = false;
                        }
                        b = nanoTime;
                        a = str;
                    }
                    if (z) {
                        Intent createChooser = Intent.createChooser(intent, y.getString(R.string.play));
                        createChooser.addFlags(268435456);
                        y.startActivity(createChooser);
                    } else {
                        y.startActivity(intent);
                    }
                    return true;
                }
                q48.m(y, String.format(y.getString(R.string.open_resource_failed), str2));
                return false;
            } catch (ActivityNotFoundException e) {
                e.printStackTrace();
                return false;
            }
        } else {
            ho3.g(str);
            return true;
        }
    }
}
