package io.intercom.android.sdk.utilities;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.intercom.twig.Twig;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.activities.IntercomCarouselActivity;
import io.intercom.android.sdk.activities.IntercomMessengerActivity;
import io.intercom.android.sdk.activities.IntercomNoteActivity;
import io.intercom.android.sdk.activities.IntercomPostActivity;
import io.intercom.android.sdk.api.Api;
import io.intercom.android.sdk.helpcenter.utils.HelpCenterUrlUtilsKt;
import io.intercom.android.sdk.logger.LumberMill;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.Locale;
import java.util.Set;
/* loaded from: classes5.dex */
public class LinkOpener {
    private static final Twig twig = LumberMill.getLogger();

    private static String getPlaceFromContext(Context context) {
        if (context instanceof IntercomCarouselActivity) {
            return "carousel_message";
        }
        if (!(context instanceof IntercomPostActivity) && !(context instanceof IntercomNoteActivity)) {
            if (context instanceof IntercomMessengerActivity) {
                return "conversation";
            }
            return MetricTracker.Place.PUSH;
        }
        return MetricTracker.Place.IN_APP;
    }

    @VisibleForTesting
    public static Uri getTargetUriFromTrackingUrl(String str) {
        String str2;
        Uri parse = Uri.parse(str);
        if (parse.isHierarchical()) {
            str2 = parse.getQueryParameter("url");
        } else {
            str2 = str;
        }
        if (str2 != null) {
            str = str2;
        }
        return parseUrl(str);
    }

    public static void handleUrl(String str, Context context, Api api) {
        Uri parseUrl;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (isTrackingUrl(str)) {
            api.hitTrackingUrl(str);
            parseUrl = getTargetUriFromTrackingUrl(str);
        } else {
            parseUrl = parseUrl(str);
        }
        Set<String> helpCenterUrls = Injector.get().getAppConfigProvider().get().getHelpCenterUrls();
        String uri = parseUrl.toString();
        String placeFromContext = getPlaceFromContext(context);
        if (HelpCenterUrlUtilsKt.isHelpCenterArticleUrl(uri, helpCenterUrls)) {
            HelpCenterUrlUtilsKt.openArticle(context, HelpCenterUrlUtilsKt.extractIdFromLastSegment(parseUrl.getLastPathSegment()), placeFromContext);
        } else if (HelpCenterUrlUtilsKt.isHelpCenterCollectionUrl(uri, helpCenterUrls)) {
            HelpCenterUrlUtilsKt.openCollection(context, HelpCenterUrlUtilsKt.extractIdFromLastSegment(parseUrl.getLastPathSegment()), placeFromContext);
        } else {
            openUrl(parseUrl, context);
        }
    }

    private static boolean isTrackingUrl(String str) {
        return str.contains("via.intercom.io");
    }

    private static Uri normalizeScheme(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme == null) {
            return uri;
        }
        String lowerCase = scheme.toLowerCase(Locale.ROOT);
        if (scheme.equals(lowerCase)) {
            return uri;
        }
        return uri.buildUpon().scheme(lowerCase).build();
    }

    private static void openUrl(Uri uri, Context context) {
        String str;
        if ("mailto".equals(uri.getScheme())) {
            str = "android.intent.action.SENDTO";
        } else {
            str = "android.intent.action.VIEW";
        }
        Intent intent = new Intent(str, uri);
        intent.addFlags(268435456);
        try {
            IntentUtils.safelyOpenIntent(context, intent);
        } catch (ActivityNotFoundException unused) {
            Twig twig2 = twig;
            twig2.e("No Activity found to handle the URL '" + uri.toString() + "'", new Object[0]);
        } catch (SecurityException e) {
            Twig twig3 = twig;
            twig3.e("Couldn't open link because of error: " + e.getMessage(), new Object[0]);
        }
    }

    private static Uri parseUrl(String str) {
        Uri parse = Uri.parse(str);
        if (parse.getScheme() == null) {
            parse = Uri.parse(Format.DOWNLOAD_HTTP + str);
        }
        if (parse.getScheme().equalsIgnoreCase("http") || parse.getScheme().equalsIgnoreCase("https")) {
            return normalizeScheme(parse);
        }
        return parse;
    }
}
