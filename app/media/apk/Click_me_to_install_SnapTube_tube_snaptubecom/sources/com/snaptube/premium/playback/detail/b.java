package com.snaptube.premium.playback.detail;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import o.e08;
import o.nf1;
/* loaded from: classes4.dex */
public abstract class b {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final VideoDetailInfo a(Intent intent) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5 = null;
            if (intent == null) {
                return null;
            }
            VideoDetailInfo videoDetailInfo = new VideoDetailInfo();
            Uri data = intent.getData();
            String stringExtra = intent.getStringExtra("playlistUrl");
            if (data != null) {
                str = data.getQueryParameter(IntentUtil.SERVER_TAG);
            } else {
                str = null;
            }
            videoDetailInfo.h = str;
            videoDetailInfo.c = stringExtra;
            if (data != null) {
                str2 = data.getQueryParameter("refer_url");
            } else {
                str2 = null;
            }
            videoDetailInfo.O = str2;
            if (data != null) {
                str3 = data.getQueryParameter("card_pos");
            } else {
                str3 = null;
            }
            videoDetailInfo.T = str3;
            videoDetailInfo.g = intent.getStringExtra(IntentUtil.POS);
            videoDetailInfo.S = intent.getStringExtra("title");
            videoDetailInfo.R = stringExtra;
            if (TextUtils.isEmpty(videoDetailInfo.g)) {
                if (data != null) {
                    str5 = data.getQueryParameter(IntentUtil.POS);
                }
                videoDetailInfo.g = str5;
            }
            videoDetailInfo.q = intent.getStringExtra(IntentUtil.COVER_URL);
            videoDetailInfo.l = intent.getStringExtra(IntentUtil.VIDEO_TITLE);
            String stringExtra2 = intent.getStringExtra(IntentUtil.DURATION);
            if (stringExtra2 == null) {
                str4 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            } else {
                str4 = stringExtra2;
            }
            videoDetailInfo.p = str4;
            videoDetailInfo.f = intent.getStringExtra("creatorId");
            videoDetailInfo.r = intent.getStringExtra("report_meta");
            if (intent.hasExtra("subtitle")) {
                videoDetailInfo.c("subtitle", intent.getStringExtra("subtitle"));
            }
            if (intent.hasExtra("push_title")) {
                videoDetailInfo.c("push_title", intent.getStringExtra("push_title"));
                videoDetailInfo.c("push_campaign_id", intent.getStringExtra("push_campaign_id"));
                videoDetailInfo.c("platform", intent.getStringExtra("platform"));
                videoDetailInfo.c("push_crowd_type", intent.getStringExtra("push_crowd_type"));
                if (intent.hasExtra("is_preload")) {
                    videoDetailInfo.c("is_preload", Boolean.valueOf(intent.getBooleanExtra("is_preload", false)));
                }
                if (intent.hasExtra("push_click_time")) {
                    videoDetailInfo.B0 = intent.getLongExtra("push_click_time", 0L);
                }
                if (intent.hasExtra("push_subtype")) {
                    videoDetailInfo.c("push_subtype", intent.getStringExtra("push_subtype"));
                }
            }
            long longExtra = intent.getLongExtra("start_position", 0L);
            long longExtra2 = intent.getLongExtra("end_position", 0L);
            if (longExtra2 == 0) {
                longExtra2 = e08.z(stringExtra2);
            }
            videoDetailInfo.M = longExtra;
            videoDetailInfo.N = longExtra2;
            String stringExtra3 = intent.getStringExtra("author");
            if (stringExtra3 == null) {
                stringExtra3 = intent.getStringExtra("share_channel");
            }
            videoDetailInfo.k = stringExtra3;
            videoDetailInfo.w = intent.getIntExtra("width", 1920);
            videoDetailInfo.x = intent.getIntExtra("height", 1080);
            return videoDetailInfo;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
