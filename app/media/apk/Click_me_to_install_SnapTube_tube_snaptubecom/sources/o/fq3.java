package o;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.mopub.common.MoPubBrowser;
import com.mopub.common.UrlAction;
import com.mopub.exceptions.IntentNotResolvableException;
import com.mopub.exceptions.UrlParseException;
import o.b26;
/* loaded from: classes3.dex */
public abstract class fq3 {
    public static boolean a(Context context, Intent intent) {
        try {
            return !context.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
        } catch (NullPointerException unused) {
            return false;
        }
    }

    public static Uri b(Intent intent) {
        b26.b(intent);
        return Uri.parse("market://details?id=" + intent.getPackage());
    }

    public static Intent c(Context context, Class cls, Bundle bundle) {
        Intent intent = new Intent(context, cls);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        return intent;
    }

    public static Intent d(Uri uri) {
        b26.b(uri);
        if (UrlAction.OPEN_NATIVE_BROWSER.shouldTryHandlingUrl(uri)) {
            if ("navigate".equals(uri.getHost())) {
                try {
                    String queryParameter = uri.getQueryParameter("url");
                    if (queryParameter != null) {
                        return new Intent("android.intent.action.VIEW", Uri.parse(queryParameter));
                    }
                    throw new UrlParseException("URL missing 'url' query parameter.");
                } catch (UnsupportedOperationException unused) {
                    zu4.e("Could not handle url: " + uri);
                    throw new UrlParseException("Passed-in URL did not create a hierarchical URI.");
                }
            }
            throw new UrlParseException("URL missing 'navigate' host parameter.");
        }
        throw new UrlParseException("URL does not have mopubnativebrowser:// scheme.");
    }

    public static Intent e(Uri uri) {
        if (UrlAction.HANDLE_SHARE_TWEET.shouldTryHandlingUrl(uri)) {
            try {
                String queryParameter = uri.getQueryParameter("screen_name");
                String queryParameter2 = uri.getQueryParameter("tweet_id");
                if (!TextUtils.isEmpty(queryParameter)) {
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        String format = String.format("Check out @%s's Tweet: %s", queryParameter, String.format("https://twitter.com/%s/status/%s", queryParameter, queryParameter2));
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.SUBJECT", format);
                        intent.putExtra("android.intent.extra.TEXT", format);
                        return intent;
                    }
                    throw new UrlParseException("URL missing non-empty 'tweet_id' query parameter.");
                }
                throw new UrlParseException("URL missing non-empty 'screen_name' query parameter.");
            } catch (UnsupportedOperationException unused) {
                zu4.e("Could not handle url: " + uri);
                throw new UrlParseException("Passed-in URL did not create a hierarchical URI.");
            }
        }
        throw new UrlParseException("URL does not have mopubshare://tweet? format.");
    }

    public static void f(Context context, Uri uri, String str) {
        b26.b(context);
        b26.b(uri);
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        i(context, intent, str);
    }

    public static void g(Context context, Intent intent) {
        b26.b(context);
        b26.b(intent);
        if (a(context, intent)) {
            String str = "Unable to open intent: " + intent;
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            i(context, intent, str);
            return;
        }
        String stringExtra = intent.getStringExtra("browser_fallback_url");
        if (TextUtils.isEmpty(stringExtra)) {
            if (!"market".equalsIgnoreCase(intent.getScheme())) {
                h(context, b(intent));
                return;
            }
            throw new IntentNotResolvableException("Device could not handle neither intent nor market url.\nIntent: " + intent.toString());
        }
        Uri parse = Uri.parse(stringExtra);
        String scheme = parse.getScheme();
        if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
            h(context, parse);
        } else {
            j(context, parse, null);
        }
    }

    public static void h(Context context, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        b26.b(context);
        b26.b(uri);
        if (a(context, intent)) {
            g(context, intent);
            return;
        }
        throw new IntentNotResolvableException("Could not handle application specific action: " + uri + "\n\tYou may be running in the emulator or another device which does not have the required application.");
    }

    public static void i(Context context, Intent intent, String str) {
        b26.a.a(context);
        b26.a.a(intent);
        try {
            k(context, intent);
        } catch (IntentNotResolvableException e) {
            throw new IntentNotResolvableException(str + "\n" + e.getMessage());
        }
    }

    public static void j(Context context, Uri uri, String str) {
        b26.b(context);
        b26.b(uri);
        zu4.a("Final URI to show in browser: " + uri);
        Bundle bundle = new Bundle();
        bundle.putString("URL", uri.toString());
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("mopub-dsp-creative-id", str);
        }
        Intent c = c(context, MoPubBrowser.class, bundle);
        i(context, c, "Could not show MoPubBrowser for url: " + uri + "\n\tPerhaps you forgot to declare com.mopub.common.MoPubBrowser in your Android manifest file.");
    }

    public static void k(Context context, Intent intent) {
        b26.b(context);
        b26.b(intent);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            throw new IntentNotResolvableException(e);
        }
    }
}
