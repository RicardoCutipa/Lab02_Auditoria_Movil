package com.mbridge.msdk.video.module.a.a;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.ad;
/* loaded from: classes3.dex */
public class a extends f {
    private Activity a;
    private CampaignEx b;

    public a(Activity activity, CampaignEx campaignEx) {
        this.a = activity;
        this.b = campaignEx;
    }

    @Override // com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public void a(int i, Object obj) {
        super.a(i, obj);
        if (i == 106 && this.a != null && this.b != null) {
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                String a = com.mbridge.msdk.click.c.a(this.b.getClickURL(), "-999", "-999");
                if (!TextUtils.isEmpty(a)) {
                    intent.setData(Uri.parse(a));
                    this.a.startActivity(intent);
                }
            } catch (Throwable th) {
                ad.a("NotifyListener", th.getMessage(), th);
            }
            this.a.finish();
        }
    }
}
