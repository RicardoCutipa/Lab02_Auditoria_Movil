package net.pubnative.mediation.config;

import android.content.Context;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.d03;
import o.eb8;
import o.i14;
import o.ke;
import o.n83;
import o.tu2;
import o.vv7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R#\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0007¨\u0006\u001b"}, d2 = {"Lnet/pubnative/mediation/config/AdBlockManager;", "", "<init>", "()V", "", "Lnet/pubnative/mediation/config/BlockRule;", "getValidBlockRulesConfig", "()Ljava/util/List;", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "adModel", "", "checkAndNotifyIfAdBlocked", "(Lnet/pubnative/mediation/request/model/PubnativeAdModel;)Z", "", Format.Fields.TAG, "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "Lnet/pubnative/mediation/config/UserTag;", "defaultUserTag$delegate", "Lo/i14;", "getDefaultUserTag", "()Lnet/pubnative/mediation/config/UserTag;", "defaultUserTag", "validBlockRules$delegate", "getValidBlockRules", "validBlockRules", "mediation_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAdBlockManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdBlockManager.kt\nnet/pubnative/mediation/config/AdBlockManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1747#2,3:117\n1#3:120\n*S KotlinDebug\n*F\n+ 1 AdBlockManager.kt\nnet/pubnative/mediation/config/AdBlockManager\n*L\n29#1:117,3\n*E\n"})
/* loaded from: classes5.dex */
public final class AdBlockManager {
    @NotNull
    public static final AdBlockManager INSTANCE = new AdBlockManager();
    @NotNull
    private static final String tag = "AdBlockManager";
    @NotNull
    private static final i14 defaultUserTag$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.config.AdBlockManager$defaultUserTag$2
        @Override // o.tu2
        @NotNull
        public final UserTag invoke() {
            return new UserTag(3, "low_sensitivity", null);
        }
    });
    @NotNull
    private static final i14 validBlockRules$delegate = b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: net.pubnative.mediation.config.AdBlockManager$validBlockRules$2
        @Override // o.tu2
        @Nullable
        public final List<BlockRule> invoke() {
            List<BlockRule> validBlockRulesConfig;
            validBlockRulesConfig = AdBlockManager.INSTANCE.getValidBlockRulesConfig();
            return validBlockRulesConfig;
        }
    });

    private AdBlockManager() {
    }

    private final List<BlockRule> getValidBlockRules() {
        return (List) validBlockRules$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<BlockRule> getValidBlockRulesConfig() {
        UserTag validUserTag;
        Context appContext = GlobalConfig.getAppContext();
        String C = vv7.C(appContext);
        String g = eb8.g(appContext);
        n83 a = ke.a(appContext);
        List a2 = d03.a(a.y(), BlockRule.class);
        List a3 = d03.a(a.A(), UserTag.class);
        List a4 = d03.a(a.t(), UserAdAcceptance.class);
        cr3.e(g, "deviceId");
        cr3.e(C, "region");
        validUserTag = AdBlockManagerKt.getValidUserTag(a3, g, C);
        UserAdAcceptance userAcceptanceTag = AdBlockManagerKt.getUserAcceptanceTag(a4, validUserTag);
        if (userAcceptanceTag != null) {
            return AdBlockManagerKt.getValidBlockRules(a2, userAcceptanceTag);
        }
        return null;
    }

    public final boolean checkAndNotifyIfAdBlocked(@NotNull PubnativeAdModel pubnativeAdModel) {
        String str;
        boolean shouldBlockByDimension;
        cr3.f(pubnativeAdModel, "adModel");
        List<BlockRule> validBlockRules = getValidBlockRules();
        boolean z = false;
        if (validBlockRules != null && !validBlockRules.isEmpty()) {
            Iterator<T> it2 = validBlockRules.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                BlockRule blockRule = (BlockRule) it2.next();
                String dimension = blockRule.getDimension();
                if (cr3.a(dimension, Dimension.PACKAGE_NAME.getValue())) {
                    str = pubnativeAdModel.getPackageName();
                } else if (cr3.a(dimension, Dimension.CREATIVE_ID.getValue())) {
                    str = pubnativeAdModel.getCreativeId();
                } else if (cr3.a(dimension, Dimension.VIDEO_URL.getValue())) {
                    str = pubnativeAdModel.getVideoUrl();
                } else if (cr3.a(dimension, Dimension.IMAGE_URL.getValue())) {
                    str = pubnativeAdModel.getImageUrl();
                } else {
                    str = null;
                }
                shouldBlockByDimension = AdBlockManagerKt.shouldBlockByDimension(blockRule, str);
                if (shouldBlockByDimension) {
                    z = true;
                    break;
                }
            }
        }
        String str2 = tag;
        List<BlockRule> validBlockRules2 = getValidBlockRules();
        ProductionEnv.debugLog(str2, "shouldBlock " + z + " " + validBlockRules2);
        if (z) {
            pubnativeAdModel.invokeOnAdDroppedByAdBlock();
        }
        return z;
    }

    @NotNull
    public final UserTag getDefaultUserTag() {
        return (UserTag) defaultUserTag$delegate.getValue();
    }

    @NotNull
    public final String getTag() {
        return tag;
    }
}
