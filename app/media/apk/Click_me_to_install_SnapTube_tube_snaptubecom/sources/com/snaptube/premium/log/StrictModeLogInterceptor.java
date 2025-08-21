package com.snaptube.premium.log;

import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.cr3;
import o.nf1;
import o.t57;
import o.zg3;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class StrictModeLogInterceptor implements zg3 {
    public static final a a = new a(null);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/snaptube/premium/log/StrictModeLogInterceptor$StrictModeEvent;", "", "eventName", "", "action", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getEventName", "VIDEO_PLAY", "PLAY_START", "PLAY_STOP", "VIDEO_EXPOSURE", "PUSH_SHOW", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum StrictModeEvent {
        VIDEO_PLAY("VideoPlay", "online_playback.play_video"),
        PLAY_START("VideoPlay", "online_playback.video_start"),
        PLAY_STOP("VideoPlay", "online_playback.play_stop"),
        VIDEO_EXPOSURE("Exposure", "video_exposure"),
        PUSH_SHOW("Push", "show");
        
        @NotNull
        private final String action;
        @NotNull
        private final String eventName;

        StrictModeEvent(String str, String str2) {
            this.eventName = str;
            this.action = str2;
        }

        @NotNull
        public final String getAction() {
            return this.action;
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.zg3
    public void onTrackEvent(String str, JSONObject jSONObject) {
        StrictModeEvent[] values;
        String str2;
        cr3.f(str, "eventName");
        cr3.f(jSONObject, "properties");
        for (StrictModeEvent strictModeEvent : StrictModeEvent.values()) {
            if (cr3.a(strictModeEvent.getEventName(), str) && cr3.a(strictModeEvent.getAction(), jSONObject.optString("action"))) {
                try {
                    if (t57.k()) {
                        str2 = "on";
                    } else {
                        str2 = "off";
                    }
                    jSONObject.put(SnaptubeNetworkAdapter.MODE, str2);
                    return;
                } catch (JSONException e) {
                    ProductionEnv.throwExceptForDebugging(new RuntimeException(e));
                    return;
                }
            }
        }
    }
}
