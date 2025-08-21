package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class oIF extends Button {
    public oIF(Context context) {
        super(context);
        EW();
    }

    private void EW() {
        setId(com.bytedance.sdk.openadsdk.utils.dms.Fs);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, jio.lc(context, 48.0f)));
        setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_browser_download_selector"));
        setText(du.EW(context, "tt_video_download_apk"));
        setTextColor(-1);
        setTextSize(2, 16.0f);
    }
}
