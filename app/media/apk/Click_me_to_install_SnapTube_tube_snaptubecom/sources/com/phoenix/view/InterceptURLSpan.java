package com.phoenix.view;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.ParcelableSpan;
import android.text.style.URLSpan;
import android.view.View;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cr3;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/phoenix/view/InterceptURLSpan;", "Landroid/text/style/URLSpan;", "Landroid/text/ParcelableSpan;", "Landroid/view/View;", "widget", "Lo/dd8;", "onClick", "(Landroid/view/View;)V", "base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class InterceptURLSpan extends URLSpan implements ParcelableSpan {
    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        cr3.f(view, "widget");
        Uri parse = Uri.parse(getURL());
        Context context = view.getContext();
        Intent intent = new Intent("android.intent.action.VIEW", parse);
        intent.putExtra("com.android.browser.application_id", context.getPackageName());
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            ProductionEnv.w("URLSpan", "Actvity was not found for intent, " + intent);
        }
    }
}
