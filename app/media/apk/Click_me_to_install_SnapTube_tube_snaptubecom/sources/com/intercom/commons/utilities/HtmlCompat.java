package com.intercom.commons.utilities;

import android.os.Build;
import android.text.Html;
import android.text.Spanned;
/* loaded from: classes2.dex */
public class HtmlCompat {
    public static Spanned fromHtml(String str) {
        Spanned fromHtml;
        if (Build.VERSION.SDK_INT >= 24) {
            fromHtml = Html.fromHtml(str, 0);
            return fromHtml;
        }
        return Html.fromHtml(str);
    }
}
