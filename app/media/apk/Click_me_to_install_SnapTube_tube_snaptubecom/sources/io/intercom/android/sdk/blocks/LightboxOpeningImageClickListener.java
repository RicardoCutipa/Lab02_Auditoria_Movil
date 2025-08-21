package io.intercom.android.sdk.blocks;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import io.intercom.android.sdk.api.Api;
import io.intercom.android.sdk.lightbox.LightBoxActivity;
import io.intercom.android.sdk.utilities.LinkOpener;
import o.k6;
/* loaded from: classes5.dex */
public class LightboxOpeningImageClickListener implements ImageClickListener {
    private final Api api;

    public LightboxOpeningImageClickListener(Api api) {
        this.api = api;
    }

    @Override // io.intercom.android.sdk.blocks.ImageClickListener
    public void onImageClicked(String str, String str2, ImageView imageView, int i, int i2) {
        Context context = imageView.getContext();
        if (!TextUtils.isEmpty(str2)) {
            LinkOpener.handleUrl(str2, context, this.api);
            return;
        }
        boolean z = false;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if ((activity.getWindow().getAttributes().flags & 1024) != 0) {
                z = true;
            }
            activity.startActivity(LightBoxActivity.imageIntent(activity, str, z), k6.b(activity, imageView, LightBoxActivity.TRANSITION_KEY).c());
            return;
        }
        context.startActivity(LightBoxActivity.imageIntent(context, str, false));
    }
}
