package com.mopub.common;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mopub.common.b;
import com.mopub.exceptions.IntentNotResolvableException;
import com.mopub.exceptions.UrlParseException;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.net.URISyntaxException;
import java.util.List;
import o.b26;
import o.fq3;
import o.zu4;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public abstract class UrlAction {
    private final boolean mRequiresUserInteraction;
    public static final UrlAction HANDLE_MOPUB_SCHEME = new AnonymousClass1("HANDLE_MOPUB_SCHEME", 0, false);
    public static final UrlAction IGNORE_ABOUT_SCHEME = new AnonymousClass2("IGNORE_ABOUT_SCHEME", 1, false);
    public static final UrlAction HANDLE_PHONE_SCHEME = new AnonymousClass3("HANDLE_PHONE_SCHEME", 2, true);
    public static final UrlAction OPEN_NATIVE_BROWSER = new AnonymousClass4("OPEN_NATIVE_BROWSER", 3, true);
    public static final UrlAction OPEN_APP_MARKET = new AnonymousClass5("OPEN_APP_MARKET", 4, true);
    public static final UrlAction OPEN_IN_APP_BROWSER = new AnonymousClass6("OPEN_IN_APP_BROWSER", 5, true);
    public static final UrlAction HANDLE_SHARE_TWEET = new AnonymousClass7("HANDLE_SHARE_TWEET", 6, true);
    public static final UrlAction FOLLOW_DEEP_LINK_WITH_FALLBACK = new AnonymousClass8("FOLLOW_DEEP_LINK_WITH_FALLBACK", 7, true);
    public static final UrlAction FOLLOW_DEEP_LINK = new AnonymousClass9("FOLLOW_DEEP_LINK", 8, true);
    public static final UrlAction NOOP = new AnonymousClass10("NOOP", 9, false);
    public static final /* synthetic */ UrlAction[] a = a();

    /* renamed from: com.mopub.common.UrlAction$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass1 extends UrlAction {
        @Override // com.mopub.common.UrlAction
        public void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull b bVar, @Nullable String str) throws IntentNotResolvableException {
            String host = uri.getHost();
            b.e f = bVar.f();
            if ("finishLoad".equalsIgnoreCase(host)) {
                f.b();
            } else if ("close".equalsIgnoreCase(host)) {
                f.a();
            } else if ("failLoad".equalsIgnoreCase(host)) {
                f.c();
            } else {
                throw new IntentNotResolvableException("Could not handle MoPub Scheme url: " + uri);
            }
        }

        @Override // com.mopub.common.UrlAction
        public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
            return "mopub".equalsIgnoreCase(uri.getScheme());
        }

        public AnonymousClass1(String str, int i, boolean z) {
            super(str, i, z);
        }
    }

    /* renamed from: com.mopub.common.UrlAction$10  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass10 extends UrlAction {
        @Override // com.mopub.common.UrlAction
        public void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull b bVar, @Nullable String str) throws IntentNotResolvableException {
        }

        @Override // com.mopub.common.UrlAction
        public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
            return false;
        }

        public AnonymousClass10(String str, int i, boolean z) {
            super(str, i, z);
        }
    }

    /* renamed from: com.mopub.common.UrlAction$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass2 extends UrlAction {
        @Override // com.mopub.common.UrlAction
        public void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull b bVar, @Nullable String str) throws IntentNotResolvableException {
            zu4.a("Link to about page ignored.");
        }

        @Override // com.mopub.common.UrlAction
        public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
            return "about".equalsIgnoreCase(uri.getScheme());
        }

        public AnonymousClass2(String str, int i, boolean z) {
            super(str, i, z);
        }
    }

    /* renamed from: com.mopub.common.UrlAction$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass3 extends UrlAction {
        @Override // com.mopub.common.UrlAction
        public void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull b bVar, @Nullable String str) throws IntentNotResolvableException {
            fq3.f(context, uri, "Could not handle intent with URI: " + uri + "\n\tIs this intent supported on your phone?");
        }

        @Override // com.mopub.common.UrlAction
        public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
            String scheme = uri.getScheme();
            if (!SnapAdConstants.VALUE_FEATURE_TEL.equalsIgnoreCase(scheme) && !"voicemail".equalsIgnoreCase(scheme) && !SnapAdConstants.VALUE_FEATURE_SMS.equalsIgnoreCase(scheme) && !"mailto".equalsIgnoreCase(scheme) && !"geo".equalsIgnoreCase(scheme) && !"google.streetview".equalsIgnoreCase(scheme)) {
                return false;
            }
            return true;
        }

        public AnonymousClass3(String str, int i, boolean z) {
            super(str, i, z);
        }
    }

    /* renamed from: com.mopub.common.UrlAction$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass4 extends UrlAction {
        @Override // com.mopub.common.UrlAction
        public void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull b bVar, @Nullable String str) throws IntentNotResolvableException {
            String str2 = "Unable to load mopub native browser url: " + uri;
            try {
                fq3.i(context, fq3.d(uri), str2);
            } catch (UrlParseException e) {
                throw new IntentNotResolvableException(str2 + "\n\t" + e.getMessage());
            }
        }

        @Override // com.mopub.common.UrlAction
        public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
            return "mopubnativebrowser".equalsIgnoreCase(uri.getScheme());
        }

        public AnonymousClass4(String str, int i, boolean z) {
            super(str, i, z);
        }
    }

    /* renamed from: com.mopub.common.UrlAction$5  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass5 extends UrlAction {
        @Override // com.mopub.common.UrlAction
        public void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull b bVar, @Nullable String str) throws IntentNotResolvableException {
            fq3.h(context, uri);
        }

        @Override // com.mopub.common.UrlAction
        public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (!"play.google.com".equalsIgnoreCase(host) && !"market.android.com".equalsIgnoreCase(host) && !"market".equalsIgnoreCase(scheme) && !uri.toString().toLowerCase().startsWith("play.google.com/") && !uri.toString().toLowerCase().startsWith("market.android.com/")) {
                return false;
            }
            return true;
        }

        public AnonymousClass5(String str, int i, boolean z) {
            super(str, i, z);
        }
    }

    /* renamed from: com.mopub.common.UrlAction$6  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass6 extends UrlAction {
        @Override // com.mopub.common.UrlAction
        public void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull b bVar, @Nullable String str) throws IntentNotResolvableException {
            if (!bVar.i()) {
                fq3.j(context, uri, str);
            }
        }

        @Override // com.mopub.common.UrlAction
        public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
            String scheme = uri.getScheme();
            if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
                return false;
            }
            return true;
        }

        public AnonymousClass6(String str, int i, boolean z) {
            super(str, i, z);
        }
    }

    /* renamed from: com.mopub.common.UrlAction$7  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass7 extends UrlAction {
        @Override // com.mopub.common.UrlAction
        public void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull b bVar, @Nullable String str) throws IntentNotResolvableException {
            b26.b(context);
            b26.b(uri);
            String str2 = "Could not handle share tweet intent with URI " + uri;
            try {
                fq3.i(context, Intent.createChooser(fq3.e(uri), "Share via"), str2);
            } catch (UrlParseException e) {
                throw new IntentNotResolvableException(str2 + "\n\t" + e.getMessage());
            }
        }

        @Override // com.mopub.common.UrlAction
        public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
            b26.b(uri);
            if ("mopubshare".equalsIgnoreCase(uri.getScheme()) && "tweet".equalsIgnoreCase(uri.getHost())) {
                return true;
            }
            return false;
        }

        public AnonymousClass7(String str, int i, boolean z) {
            super(str, i, z);
        }
    }

    /* renamed from: com.mopub.common.UrlAction$8  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass8 extends UrlAction {
        @Override // com.mopub.common.UrlAction
        public void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull b bVar, @Nullable String str) throws IntentNotResolvableException {
            if ("navigate".equalsIgnoreCase(uri.getHost())) {
                try {
                    String queryParameter = uri.getQueryParameter("primaryUrl");
                    uri.getQueryParameters("primaryTrackingUrl");
                    String queryParameter2 = uri.getQueryParameter("fallbackUrl");
                    List<String> queryParameters = uri.getQueryParameters("fallbackTrackingUrl");
                    if (queryParameter != null) {
                        Uri parse = Uri.parse(queryParameter);
                        if (!shouldTryHandlingUrl(parse)) {
                            try {
                                fq3.h(context, parse);
                                return;
                            } catch (IntentNotResolvableException unused) {
                                if (queryParameter2 != null) {
                                    if (!shouldTryHandlingUrl(Uri.parse(queryParameter2))) {
                                        bVar.h(context, queryParameter2, true, queryParameters);
                                        return;
                                    }
                                    throw new IntentNotResolvableException("Deeplink+ URL had another Deeplink+ URL as the 'fallbackUrl'.");
                                }
                                throw new IntentNotResolvableException("Unable to handle 'primaryUrl' for Deeplink+ and 'fallbackUrl' was missing.");
                            }
                        }
                        throw new IntentNotResolvableException("Deeplink+ had another Deeplink+ as the 'primaryUrl'.");
                    }
                    throw new IntentNotResolvableException("Deeplink+ did not have 'primaryUrl' query param.");
                } catch (UnsupportedOperationException unused2) {
                    throw new IntentNotResolvableException("Deeplink+ URL was not a hierarchical URI.");
                }
            }
            throw new IntentNotResolvableException("Deeplink+ URL did not have 'navigate' as the host.");
        }

        @Override // com.mopub.common.UrlAction
        public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
            return "deeplink+".equalsIgnoreCase(uri.getScheme());
        }

        public AnonymousClass8(String str, int i, boolean z) {
            super(str, i, z);
        }
    }

    /* renamed from: com.mopub.common.UrlAction$9  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass9 extends UrlAction {
        @Override // com.mopub.common.UrlAction
        public void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull b bVar, @Nullable String str) throws IntentNotResolvableException {
            if ("intent".equalsIgnoreCase(uri.getScheme())) {
                try {
                    fq3.g(context, Intent.parseUri(uri.toString(), 1));
                    return;
                } catch (URISyntaxException unused) {
                    throw new IntentNotResolvableException("Intent uri had invalid syntax: " + uri.toString());
                }
            }
            fq3.h(context, uri);
        }

        @Override // com.mopub.common.UrlAction
        public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
            return !TextUtils.isEmpty(uri.getScheme());
        }

        public AnonymousClass9(String str, int i, boolean z) {
            super(str, i, z);
        }
    }

    public static /* synthetic */ UrlAction[] a() {
        return new UrlAction[]{HANDLE_MOPUB_SCHEME, IGNORE_ABOUT_SCHEME, HANDLE_PHONE_SCHEME, OPEN_NATIVE_BROWSER, OPEN_APP_MARKET, OPEN_IN_APP_BROWSER, HANDLE_SHARE_TWEET, FOLLOW_DEEP_LINK_WITH_FALLBACK, FOLLOW_DEEP_LINK, NOOP};
    }

    public static UrlAction valueOf(String str) {
        return (UrlAction) Enum.valueOf(UrlAction.class, str);
    }

    public static UrlAction[] values() {
        return (UrlAction[]) a.clone();
    }

    public void handleUrl(b bVar, @NonNull Context context, @NonNull Uri uri, boolean z, @Nullable String str) throws IntentNotResolvableException {
        zu4.a("Ad event URL: " + uri);
        if (this.mRequiresUserInteraction && !z) {
            throw new IntentNotResolvableException("Attempted to handle action without user interaction.");
        }
        performAction(context, uri, bVar, str);
    }

    public abstract void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull b bVar, @Nullable String str) throws IntentNotResolvableException;

    public abstract boolean shouldTryHandlingUrl(@NonNull Uri uri);

    public UrlAction(String str, int i, boolean z) {
        this.mRequiresUserInteraction = z;
    }
}
