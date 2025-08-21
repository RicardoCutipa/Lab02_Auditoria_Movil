package io.intercom.android.sdk.helpcenter.utils;

import android.content.Context;
import io.intercom.android.sdk.helpcenter.articles.ArticleActivity;
import io.intercom.android.sdk.helpcenter.collections.IntercomHelpCenterActivity;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.uu0;
import o.wq7;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0011\u001a%\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"", "url", "", "helpCenterUrls", "", "isHelpCenterArticleUrl", "(Ljava/lang/String;Ljava/util/Set;)Z", "isHelpCenterCollectionUrl", "lastSegment", "extractIdFromLastSegment", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "articleId", "place", "Lo/dd8;", "openArticle", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "collectionId", "openCollection", "isHelpCenterUrl", "intercom-sdk-base_release"}, k = 2, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class HelpCenterUrlUtilsKt {
    @NotNull
    public static final String extractIdFromLastSegment(@NotNull String str) {
        cr3.f(str, "lastSegment");
        List C0 = StringsKt__StringsKt.C0(str, new String[]{"-"}, false, 0, 6, null);
        if (!C0.isEmpty()) {
            return (String) C0.get(0);
        }
        return "";
    }

    public static final boolean isHelpCenterArticleUrl(@NotNull String str, @NotNull Set<String> set) {
        cr3.f(str, "url");
        cr3.f(set, "helpCenterUrls");
        if (!isHelpCenterUrl(str, set) || !StringsKt__StringsKt.R(str, "/articles/", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static final boolean isHelpCenterCollectionUrl(@NotNull String str, @NotNull Set<String> set) {
        cr3.f(str, "url");
        cr3.f(set, "helpCenterUrls");
        if (!isHelpCenterUrl(str, set) || !StringsKt__StringsKt.R(str, "/collections/", false, 2, null)) {
            return false;
        }
        return true;
    }

    private static final boolean isHelpCenterUrl(String str, Set<String> set) {
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        for (String str2 : set) {
            if (wq7.M(str, str2, false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    public static final void openArticle(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        cr3.f(context, "context");
        cr3.f(str, "articleId");
        cr3.f(str2, "place");
        context.startActivity(ArticleActivity.Companion.buildIntent(context, new ArticleActivity.ArticleActivityArguments(str, str2, false, 4, null)));
    }

    public static final void openCollection(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        cr3.f(context, "context");
        cr3.f(str, "collectionId");
        cr3.f(str2, "place");
        context.startActivity(IntercomHelpCenterActivity.Companion.buildIntent(context, uu0.d(str), str2));
    }
}
