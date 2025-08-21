package io.intercom.android.sdk.api;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"getUserLocaleString", "", "context", "Landroid/content/Context;", "intercom-sdk-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class UserLocaleUtilKt {
    @NotNull
    public static final String getUserLocaleString(@NotNull Context context) {
        LocaleList locales;
        int size;
        Locale locale;
        cr3.f(context, "context");
        if (Build.VERSION.SDK_INT >= 24) {
            locales = context.getResources().getConfiguration().getLocales();
            cr3.e(locales, "context.resources.configuration.locales");
            ArrayList arrayList = new ArrayList();
            size = locales.size();
            if (size > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    locale = locales.get(i);
                    arrayList.add(locale.getLanguage() + '-' + ((Object) locale.getCountry()));
                    if (i2 >= size) {
                        break;
                    }
                    i = i2;
                }
            }
            return CollectionsKt___CollectionsKt.i0(arrayList, RequestTimeModel.DELIMITER, null, null, 0, null, null, 62, null);
        }
        Locale locale2 = context.getResources().getConfiguration().locale;
        return locale2.getLanguage() + '-' + ((Object) locale2.getCountry());
    }
}
