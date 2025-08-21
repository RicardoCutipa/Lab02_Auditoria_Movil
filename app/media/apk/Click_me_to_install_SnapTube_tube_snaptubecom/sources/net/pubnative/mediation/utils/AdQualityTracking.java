package net.pubnative.mediation.utils;

import android.app.Activity;
import android.view.Window;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.d03;
import o.dd8;
import o.i14;
import o.jv2;
import o.nf1;
import o.tu2;
import o.vu0;
import o.vu2;
import o.wu0;
import o.x6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BC\u0012:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u0014J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!RT\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u000eR\u0014\u0010'\u001a\u00020&8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\u0016\u0010-\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010(R\u0016\u00104\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010.R!\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u0012¨\u0006:"}, d2 = {"Lnet/pubnative/mediation/utils/AdQualityTracking;", "Lnet/pubnative/mediation/utils/AdQualityTrackingListener;", "Lnet/pubnative/mediation/utils/CloseAdListener;", "Lnet/pubnative/mediation/utils/ScreenClickListener;", "Lnet/pubnative/mediation/utils/ActivityFrontBackListener;", "Lkotlin/Function2;", "Landroid/app/Activity;", "Lkotlin/ParameterName;", "name", "activity", "closeAdListener", "Lo/dd8;", "extraAdCloseTracking", "<init>", "(Lo/jv2;)V", "", "", "getScreenClickSequenceReportData", "()Ljava/util/List;", "onAdActivityStart", "()V", "", "stayBackgroundTimeInMs", "onActivityFront", "(J)V", "onClickAdClose", "Lnet/pubnative/mediation/utils/ScreenClickInfo;", "screenClickInfo", "onClickScreen", "(Lnet/pubnative/mediation/utils/ScreenClickInfo;)V", "onAdClickCallback", "Lorg/json/JSONObject;", "getAdQualityTrackingInfo", "()Lorg/json/JSONObject;", "Lo/jv2;", "getExtraAdCloseTracking", "()Lo/jv2;", "setExtraAdCloseTracking", "", Format.Fields.TAG, "Ljava/lang/String;", "", "closeCount", "I", "closeRealCount", "lastClickScreenViewTime", "J", "lastAdClickCallbackTime", "", "hasRegisterScreenClickListener", "Z", "activityName", "totalStayBackgroundTimeInMs", "", "screenClickSequence$delegate", "Lo/i14;", "getScreenClickSequence", "screenClickSequence", "mediation_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAdQualityTracking.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdQualityTracking.kt\nnet/pubnative/mediation/utils/AdQualityTracking\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,236:1\n1549#2:237\n1620#2,3:238\n*S KotlinDebug\n*F\n+ 1 AdQualityTracking.kt\nnet/pubnative/mediation/utils/AdQualityTracking\n*L\n94#1:237\n94#1:238,3\n*E\n"})
/* loaded from: classes5.dex */
public final class AdQualityTracking implements AdQualityTrackingListener, CloseAdListener, ScreenClickListener, ActivityFrontBackListener {
    @NotNull
    private String activityName;
    private int closeCount;
    private int closeRealCount;
    @Nullable
    private jv2 extraAdCloseTracking;
    private boolean hasRegisterScreenClickListener;
    private long lastAdClickCallbackTime;
    private long lastClickScreenViewTime;
    @NotNull
    private final i14 screenClickSequence$delegate;
    @NotNull
    private final String tag;
    private long totalStayBackgroundTimeInMs;

    public AdQualityTracking() {
        this(null, 1, null);
    }

    private final List<ScreenClickInfo> getScreenClickSequence() {
        return (List) this.screenClickSequence$delegate.getValue();
    }

    private final List<List<Object>> getScreenClickSequenceReportData() {
        List<ScreenClickInfo> screenClickSequence = getScreenClickSequence();
        ArrayList arrayList = new ArrayList(wu0.t(screenClickSequence, 10));
        for (ScreenClickInfo screenClickInfo : screenClickSequence) {
            arrayList.add(vu0.m(Long.valueOf(screenClickInfo.getClickTime()), Long.valueOf(screenClickInfo.getStayBackgroundTimeInMs()), Integer.valueOf(screenClickInfo.isClickCta() ? 1 : 0), Integer.valueOf(screenClickInfo.isLongPress() ? 1 : 0), Integer.valueOf(screenClickInfo.isDragging() ? 1 : 0), Float.valueOf(screenClickInfo.getX()), Float.valueOf(screenClickInfo.getY())));
        }
        return arrayList;
    }

    @Override // net.pubnative.mediation.utils.AdQualityTrackingListener
    @NotNull
    public JSONObject getAdQualityTrackingInfo() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("close_count", this.closeCount);
        jSONObject.put("close_count_real", this.closeRealCount);
        jSONObject.put("click_screen_sequence", d03.h(getScreenClickSequenceReportData()));
        jSONObject.put("activity_name", this.activityName);
        return jSONObject;
    }

    @Nullable
    public final jv2 getExtraAdCloseTracking() {
        return this.extraAdCloseTracking;
    }

    @Override // net.pubnative.mediation.utils.ActivityFrontBackListener
    public void onActivityFront(long j) {
        this.totalStayBackgroundTimeInMs += j;
    }

    @Override // net.pubnative.mediation.utils.AdQualityTrackingListener
    public void onAdActivityStart() {
        Activity c = x6.c();
        if (c == null || this.hasRegisterScreenClickListener) {
            return;
        }
        if (c.getWindow().getCallback() != null && (c.getWindow().getCallback() instanceof WindowCallbackWrapper)) {
            Window.Callback callback = c.getWindow().getCallback();
            ProductionEnv.logException("AdCommonCloseException", new Exception("callback is " + callback));
            return;
        }
        String name = c.getClass().getName();
        cr3.e(name, "activity.javaClass.name");
        this.activityName = name;
        c.getWindow().setCallback(new WindowCallbackWrapper(c.getWindow().getCallback(), this, this));
        jv2 jv2Var = this.extraAdCloseTracking;
        if (jv2Var != null) {
            jv2Var.invoke(c, this);
        }
        this.hasRegisterScreenClickListener = true;
    }

    @Override // net.pubnative.mediation.utils.AdQualityTrackingListener
    public void onAdClickCallback() {
        AdQualityTrackingKt.updateLast(getScreenClickSequence(), new vu2() { // from class: net.pubnative.mediation.utils.AdQualityTracking$onAdClickCallback$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ScreenClickInfo) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull ScreenClickInfo screenClickInfo) {
                cr3.f(screenClickInfo, "$this$updateLast");
                screenClickInfo.setClickCta(true);
            }
        });
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastAdClickCallbackTime > 500) {
            this.lastAdClickCallbackTime = currentTimeMillis;
            int i = this.closeCount - 1;
            this.closeCount = i;
            ProductionEnv.debugLog(this.tag, "onAdClickCallback " + i);
        }
    }

    @Override // net.pubnative.mediation.utils.CloseAdListener
    public void onClickAdClose() {
        int i = this.closeRealCount + 1;
        this.closeRealCount = i;
        String str = this.tag;
        ProductionEnv.debugLog(str, "onClickAdClose " + i);
    }

    @Override // net.pubnative.mediation.utils.ScreenClickListener
    public void onClickScreen(@NotNull ScreenClickInfo screenClickInfo) {
        cr3.f(screenClickInfo, "screenClickInfo");
        screenClickInfo.setStayBackgroundTimeInMs(this.totalStayBackgroundTimeInMs);
        getScreenClickSequence().add(screenClickInfo);
        if (screenClickInfo.getClickTime() - this.lastClickScreenViewTime > 500) {
            this.lastClickScreenViewTime = screenClickInfo.getClickTime();
            int i = this.closeCount + 1;
            this.closeCount = i;
            String str = this.tag;
            ProductionEnv.debugLog(str, "onClickScreenView " + i);
        }
    }

    public final void setExtraAdCloseTracking(@Nullable jv2 jv2Var) {
        this.extraAdCloseTracking = jv2Var;
    }

    public AdQualityTracking(@Nullable jv2 jv2Var) {
        this.extraAdCloseTracking = jv2Var;
        this.tag = "AdQualityTracking";
        this.activityName = "";
        this.screenClickSequence$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.utils.AdQualityTracking$screenClickSequence$2
            @Override // o.tu2
            @NotNull
            public final List<ScreenClickInfo> invoke() {
                return new ArrayList();
            }
        });
    }

    public /* synthetic */ AdQualityTracking(jv2 jv2Var, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : jv2Var);
    }
}
