package net.pubnative.mediation.adapter.network;

import android.content.Context;
import android.content.SharedPreferences;
import com.mbridge.msdk.foundation.entity.b;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.ui.AdActivity;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.adapter.model.FallbackNativeAdModel;
import net.pubnative.mediation.adapter.network.FallbackNetworkAdapter;
import net.pubnative.mediation.exception.AdErrorLogger;
import net.pubnative.mediation.exception.AdException;
import net.pubnative.mediation.test.TestConstants;
import o.b03;
import o.c61;
import o.cr3;
import o.d61;
import o.f8;
import o.go3;
import o.h57;
import o.i14;
import o.lv2;
import o.m26;
import o.md2;
import o.nf1;
import o.ng7;
import o.nn1;
import o.o26;
import o.rx3;
import o.tu2;
import o.ve6;
import o.vu2;
import o.w52;
import o.wu0;
import o.ys7;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0002LMB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013Jl\u0010$\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001e0\u00032\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\t0 ¢\u0006\u0002\b\"H\u0016¢\u0006\u0004\b$\u0010%J)\u0010*\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010&2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0016¢\u0006\u0004\b*\u0010+J#\u0010.\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010&2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010:\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b9\u0010\u000eR[\u0010@\u001aB\u0012\f\u0012\n <*\u0004\u0018\u00010\f0\f\u0012\f\u0012\n <*\u0004\u0018\u00010\u001e0\u001e <* \u0012\f\u0012\n <*\u0004\u0018\u00010\f0\f\u0012\f\u0012\n <*\u0004\u0018\u00010\u001e0\u001e\u0018\u00010\u00030;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00104\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010FR\u001f\u0010K\u001a\u00060GR\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u00104\u001a\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter;", "Lnet/pubnative/mediation/adapter/PubnativeNetworkAdapter;", "Lo/ng7$e;", "", "map", "<init>", "(Ljava/util/Map;)V", "Landroid/content/Context;", "context", "Lo/dd8;", "executeRequest", "(Landroid/content/Context;)V", "", "getNetworkName", "()Ljava/lang/String;", AdActivity.REQUEST_KEY_EXTRA, "getProvider", "Lcom/snaptube/ads_log_v2/AdForm;", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "Lo/md2;", "ad", "placementId", AdFbPostKey.AD_POS, "", "requestTimeStamp", "", "filledOrder", "Lcom/snaptube/ads_log_v2/AdRequestType;", "requestType", "", "reportMap", "Lkotlin/Function1;", "Lnet/pubnative/mediation/adapter/model/FallbackNativeAdModel;", "Lkotlin/ExtensionFunctionType;", "build", "generateAdModel", "(Lo/md2;Ljava/lang/String;Ljava/lang/String;JILcom/snaptube/ads_log_v2/AdRequestType;Ljava/util/Map;Lo/vu2;)Lnet/pubnative/mediation/adapter/model/FallbackNativeAdModel;", "Lo/ng7;", "", "Lcom/snaptube/ads/selfbuild/request/model/SnaptubeAdModel;", b.JSON_KEY_ADS, "onSnaptubeRequestSuccess", "(Lo/ng7;Ljava/util/List;)V", "Lnet/pubnative/mediation/exception/AdException;", "ex", "onSnaptubeRequestFailed", "(Lo/ng7;Lnet/pubnative/mediation/exception/AdException;)V", "TAG", "Ljava/lang/String;", "Lo/c61;", "ioScope$delegate", "Lo/i14;", "getIoScope", "()Lo/c61;", "ioScope", "expiredClientFillTime$delegate", "getExpiredClientFillTime", "expiredClientFillTime", "", "kotlin.jvm.PlatformType", "requestExtraMaps$delegate", "getRequestExtraMaps", "()Ljava/util/Map;", "requestExtraMaps", "thresholdToAllowRequest$delegate", "Lo/o26;", "getThresholdToAllowRequest", "()I", "thresholdToAllowRequest", "Landroid/content/Context;", "Lnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter$FallbackAdList;", "availableAd$delegate", "getAvailableAd", "()Lnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter$FallbackAdList;", "availableAd", "Companion", "FallbackAdList", "ads_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nFallbackNetworkAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallbackNetworkAdapter.kt\nnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter\n+ 2 PreferenceProperty.kt\ncom/snaptube/base/ktx/PreferenceDelegates\n+ 3 PreferenceProperty.kt\ncom/snaptube/base/ktx/PreferencePropertyKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,241:1\n77#2:242\n27#3,15:243\n59#3:258\n215#4,2:259\n*S KotlinDebug\n*F\n+ 1 FallbackNetworkAdapter.kt\nnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter\n*L\n55#1:242\n55#1:243,15\n55#1:258\n139#1:259,2\n*E\n"})
/* loaded from: classes5.dex */
public class FallbackNetworkAdapter extends PubnativeNetworkAdapter implements ng7.e {
    static final /* synthetic */ rx3[] $$delegatedProperties = {ve6.i(new PropertyReference1Impl(FallbackNetworkAdapter.class, "thresholdToAllowRequest", "getThresholdToAllowRequest()I", 0))};
    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_VALUE_THRESHOLD_REQUEST = 0;
    @NotNull
    private static final String KEY_THRESHOLD_REQUEST = "threshold_to_allow_request";
    @NotNull
    private final String TAG;
    @NotNull
    private final i14 availableAd$delegate;
    @Nullable
    private Context context;
    @NotNull
    private final i14 expiredClientFillTime$delegate;
    @NotNull
    private final i14 ioScope$delegate;
    @NotNull
    private final i14 requestExtraMaps$delegate;
    @NotNull
    private final o26 thresholdToAllowRequest$delegate;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter$Companion;", "", "()V", "DEFAULT_VALUE_THRESHOLD_REQUEST", "", "KEY_THRESHOLD_REQUEST", "", "ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\fR#\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter$FallbackAdList;", "Ljava/util/ArrayList;", "Lo/md2;", "Lkotlin/collections/ArrayList;", "<init>", "(Lnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter;)V", "Lo/dd8;", "update", "()V", "element", "", "add", "(Lo/md2;)Z", "remove", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "sharedPreferences$delegate", "Lo/i14;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "sharedPreferences", "ads_release"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nFallbackNetworkAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallbackNetworkAdapter.kt\nnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter$FallbackAdList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n1855#2:242\n1856#2:244\n1549#2:245\n1620#2,3:246\n1#3:243\n*S KotlinDebug\n*F\n+ 1 FallbackNetworkAdapter.kt\nnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter$FallbackAdList\n*L\n212#1:242\n212#1:244\n236#1:245\n236#1:246,3\n*E\n"})
    /* loaded from: classes5.dex */
    public final class FallbackAdList extends ArrayList<md2> {
        @NotNull
        private final i14 sharedPreferences$delegate;

        public FallbackAdList() {
            Object m508constructorimpl;
            Boolean bool;
            this.sharedPreferences$delegate = kotlin.b.b(new tu2() { // from class: net.pubnative.mediation.adapter.network.FallbackNetworkAdapter$FallbackAdList$sharedPreferences$2
                {
                    super(0);
                }

                @Override // o.tu2
                public final SharedPreferences invoke() {
                    return GlobalConfig.getAppContext().getSharedPreferences(FallbackNetworkAdapter.this.getPlacementAlias(), 0);
                }
            });
            Set<String> stringSet = getSharedPreferences().getStringSet(FallbackNetworkAdapter.this.getPlacementAlias(), h57.e());
            boolean z = false;
            if (stringSet != null) {
                for (String str : stringSet) {
                    try {
                        Result.a aVar = Result.Companion;
                        md2 md2Var = (md2) new b03().k(str, md2.class);
                        if (md2Var != null) {
                            bool = Boolean.valueOf(add(md2Var));
                        } else {
                            bool = null;
                        }
                        m508constructorimpl = Result.m508constructorimpl(bool);
                    } catch (Throwable th) {
                        Result.a aVar2 = Result.Companion;
                        m508constructorimpl = Result.m508constructorimpl(c.a(th));
                    }
                    Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
                    if (m511exceptionOrNullimpl != null) {
                        ProductionEnv.throwExceptForDebugging("ParseJsonException", m511exceptionOrNullimpl);
                        z = true;
                    }
                }
            }
            if (z) {
                update();
            }
        }

        private final SharedPreferences getSharedPreferences() {
            return (SharedPreferences) this.sharedPreferences$delegate.getValue();
        }

        private final void update() {
            SharedPreferences.Editor edit = getSharedPreferences().edit();
            String placementAlias = FallbackNetworkAdapter.this.getPlacementAlias();
            ArrayList arrayList = new ArrayList(wu0.t(this, 10));
            Iterator<md2> it2 = iterator();
            while (it2.hasNext()) {
                arrayList.add(new b03().x(it2.next()));
            }
            edit.putStringSet(placementAlias, CollectionsKt___CollectionsKt.O0(arrayList)).apply();
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof md2) {
                return contains((md2) obj);
            }
            return false;
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof md2) {
                return indexOf((md2) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof md2) {
                return lastIndexOf((md2) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ md2 remove(int i) {
            return removeAt(i);
        }

        public /* bridge */ md2 removeAt(int i) {
            return (md2) super.remove(i);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(@NotNull md2 md2Var) {
            boolean add;
            cr3.f(md2Var, "element");
            synchronized (FallbackNetworkAdapter.this) {
                add = super.add((FallbackAdList) md2Var);
                update();
            }
            return add;
        }

        public /* bridge */ boolean contains(md2 md2Var) {
            return super.contains((Object) md2Var);
        }

        public /* bridge */ int indexOf(md2 md2Var) {
            return super.indexOf((Object) md2Var);
        }

        public /* bridge */ int lastIndexOf(md2 md2Var) {
            return super.lastIndexOf((Object) md2Var);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj instanceof md2) {
                return remove((md2) obj);
            }
            return false;
        }

        public boolean remove(@NotNull md2 md2Var) {
            boolean remove;
            cr3.f(md2Var, "element");
            synchronized (FallbackNetworkAdapter.this) {
                remove = super.remove((Object) md2Var);
                update();
            }
            return remove;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FallbackNetworkAdapter(@NotNull Map<?, ?> map) {
        super(map);
        cr3.f(map, "map");
        this.TAG = w52.a("FallbackNetworkAdapter");
        this.ioScope$delegate = kotlin.b.b(new tu2() { // from class: net.pubnative.mediation.adapter.network.FallbackNetworkAdapter$ioScope$2
            @Override // o.tu2
            @NotNull
            public final c61 invoke() {
                return d61.a(nn1.b().plus(ys7.b(null, 1, null)));
            }
        });
        this.expiredClientFillTime$delegate = kotlin.b.b(new tu2() { // from class: net.pubnative.mediation.adapter.network.FallbackNetworkAdapter$expiredClientFillTime$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final String invoke() {
                Map map2;
                map2 = ((PubnativeNetworkAdapter) FallbackNetworkAdapter.this).mExtras;
                String str = (String) map2.remove("expired_client_fill_time");
                return str == null ? "" : str;
            }
        });
        this.requestExtraMaps$delegate = kotlin.b.b(new tu2() { // from class: net.pubnative.mediation.adapter.network.FallbackNetworkAdapter$requestExtraMaps$2
            {
                super(0);
            }

            @Override // o.tu2
            public final Map<String, Object> invoke() {
                String str;
                AdRequestType adRequestType;
                String str2;
                String str3;
                String expiredClientFillTime;
                f8 y = f8.y();
                String placementAlias = FallbackNetworkAdapter.this.getPlacementAlias();
                str = ((PubnativeNetworkAdapter) FallbackNetworkAdapter.this).placementId;
                adRequestType = ((PubnativeNetworkAdapter) FallbackNetworkAdapter.this).requestType;
                String str4 = adRequestType.name;
                String valueOf = String.valueOf(FallbackNetworkAdapter.this.getPriority());
                str2 = ((PubnativeNetworkAdapter) FallbackNetworkAdapter.this).mConfigId;
                str3 = ((PubnativeNetworkAdapter) FallbackNetworkAdapter.this).waterfallConfig;
                expiredClientFillTime = FallbackNetworkAdapter.this.getExpiredClientFillTime();
                return y.p(placementAlias, str, str4, valueOf, str2, str3, expiredClientFillTime);
            }
        });
        m26 m26Var = m26.a;
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        cr3.e(sharedPreferences, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        this.thresholdToAllowRequest$delegate = new o26(sharedPreferences, KEY_THRESHOLD_REQUEST, 0, new lv2() { // from class: net.pubnative.mediation.adapter.network.FallbackNetworkAdapter$special$$inlined$property$1
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences) obj, (String) obj2, (Integer) obj3);
            }

            public final Integer invoke(@NotNull SharedPreferences sharedPreferences2, @NotNull String str, Integer num) {
                cr3.f(sharedPreferences2, "sp");
                cr3.f(str, "key");
                if (cr3.a(Integer.class, Boolean.class) ? true : cr3.a(Integer.class, Boolean.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Boolean");
                    return (Integer) Boolean.valueOf(sharedPreferences2.getBoolean(str, ((Boolean) num).booleanValue()));
                }
                if (cr3.a(Integer.class, Integer.class) ? true : cr3.a(Integer.class, Integer.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Int");
                    return Integer.valueOf(sharedPreferences2.getInt(str, num.intValue()));
                }
                if (cr3.a(Integer.class, String.class) ? true : cr3.a(Integer.class, String.class)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.String");
                    String string = sharedPreferences2.getString(str, (String) num);
                    if (string != null) {
                        return (Integer) string;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                if (cr3.a(Integer.class, Float.class) ? true : cr3.a(Integer.class, Float.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Float");
                    return (Integer) Float.valueOf(sharedPreferences2.getFloat(str, ((Float) num).floatValue()));
                }
                if (cr3.a(Integer.class, Long.class) ? true : cr3.a(Integer.class, Long.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Long");
                    return (Integer) Long.valueOf(sharedPreferences2.getLong(str, ((Long) num).longValue()));
                }
                if (cr3.a(Integer.class, Long.class) ? true : cr3.a(Integer.class, Long.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Long");
                    return (Integer) Long.valueOf(sharedPreferences2.getLong(str, ((Long) num).longValue()));
                }
                return num;
            }
        }, new lv2() { // from class: net.pubnative.mediation.adapter.network.FallbackNetworkAdapter$special$$inlined$property$2
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences.Editor) obj, (String) obj2, (Integer) obj3);
            }

            @NotNull
            public final SharedPreferences.Editor invoke(@NotNull SharedPreferences.Editor editor, @NotNull String str, Integer num) {
                cr3.f(editor, "editor");
                cr3.f(str, "key");
                if (cr3.a(Integer.class, Boolean.class) ? true : cr3.a(Integer.class, Boolean.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Boolean");
                    SharedPreferences.Editor putBoolean = editor.putBoolean(str, ((Boolean) num).booleanValue());
                    cr3.e(putBoolean, "editor::putBoolean.invoke(key, value as Boolean)");
                    return putBoolean;
                }
                if (cr3.a(Integer.class, Integer.class) ? true : cr3.a(Integer.class, Integer.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Int");
                    SharedPreferences.Editor putInt = editor.putInt(str, num.intValue());
                    cr3.e(putInt, "editor::putInt.invoke(key, value as Int)");
                    return putInt;
                }
                if (cr3.a(Integer.class, String.class) ? true : cr3.a(Integer.class, String.class)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.String");
                    SharedPreferences.Editor putString = editor.putString(str, (String) num);
                    cr3.e(putString, "editor::putString.invoke(key, value as String)");
                    return putString;
                }
                if (cr3.a(Integer.class, Float.class) ? true : cr3.a(Integer.class, Float.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Float");
                    SharedPreferences.Editor putFloat = editor.putFloat(str, ((Float) num).floatValue());
                    cr3.e(putFloat, "editor::putFloat.invoke(key, value as Float)");
                    return putFloat;
                }
                if (cr3.a(Integer.class, Long.class) ? true : cr3.a(Integer.class, Long.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Long");
                    SharedPreferences.Editor putLong = editor.putLong(str, ((Long) num).longValue());
                    cr3.e(putLong, "editor::putLong.invoke(key, value as Long)");
                    return putLong;
                }
                return editor;
            }
        });
        this.availableAd$delegate = kotlin.b.b(new tu2() { // from class: net.pubnative.mediation.adapter.network.FallbackNetworkAdapter$availableAd$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final FallbackNetworkAdapter.FallbackAdList invoke() {
                return new FallbackNetworkAdapter.FallbackAdList();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeRequest(Context context) {
        String str = this.TAG;
        String str2 = this.placementId;
        ProductionEnv.d(str, "executeRequest: " + str2);
        ng7 ng7Var = new ng7(context, SnaptubeNetworkAdapter.getBaseUrl());
        ng7Var.j("placement", this.placementId);
        ng7Var.j(SnaptubeNetworkAdapter.AD_POS, getPlacementAlias());
        ng7Var.j(SnaptubeNetworkAdapter.TIME_SINCE_FIRST_LAUNCH, String.valueOf(GlobalConfig.getFirstLaunchAppSecond()));
        ng7Var.j(SnaptubeNetworkAdapter.IS_INSTALLED_LP, String.valueOf(go3.d(context, go3.a)));
        ng7Var.j(SnaptubeNetworkAdapter.IS_INSTALLED_LV, String.valueOf(go3.d(context, go3.b)));
        Map<String, String> map = this.mExtras;
        cr3.e(map, "mExtras");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            ng7Var.j(entry.getKey(), entry.getValue());
        }
        if (GlobalConfig.getGenericSharedPrefs().getBoolean(GlobalConfig.GENERAL_KEY_ENABLE_AD_PREVIEW_MODE, false)) {
            ng7Var.j(SnaptubeNetworkAdapter.MODE, SnaptubeNetworkAdapter.PREVIEW_MODE);
        } else if (GlobalConfig.getPrefContent().getBoolean(TestConstants.IS_TEST_MODE_ON, false)) {
            ng7Var.j(SnaptubeNetworkAdapter.MODE, SnaptubeNetworkAdapter.DEBUG_MODE);
        }
        ng7Var.k(context, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FallbackAdList getAvailableAd() {
        return (FallbackAdList) this.availableAd$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getExpiredClientFillTime() {
        return (String) this.expiredClientFillTime$delegate.getValue();
    }

    private final c61 getIoScope() {
        return (c61) this.ioScope$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> getRequestExtraMaps() {
        return (Map) this.requestExtraMaps$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getThresholdToAllowRequest() {
        return ((Number) this.thresholdToAllowRequest$delegate.a(this, $$delegatedProperties[0])).intValue();
    }

    @NotNull
    public FallbackNativeAdModel generateAdModel(@NotNull md2 md2Var, @NotNull String str, @NotNull String str2, long j, int i, @NotNull AdRequestType adRequestType, @NotNull Map<String, ? extends Object> map, @NotNull vu2 vu2Var) {
        cr3.f(md2Var, "ad");
        cr3.f(str, "placementId");
        cr3.f(str2, AdFbPostKey.AD_POS);
        cr3.f(adRequestType, "requestType");
        cr3.f(map, "reportMap");
        cr3.f(vu2Var, "build");
        return new FallbackNativeAdModel(md2Var, str, str2, j, i, adRequestType, map, vu2Var);
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public AdForm getAdForm() {
        return AdForm.NATIVE;
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public String getNetworkName() {
        return FallbackNativeAdModel.NETWORK_NAME_NATIVE;
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public String getProvider() {
        return FallbackNativeAdModel.NETWORK_NAME;
    }

    @Override // o.ng7.e
    public void onSnaptubeRequestFailed(@Nullable ng7 ng7Var, @Nullable AdException adException) {
        Integer num;
        String str = this.TAG;
        if (adException != null) {
            num = Integer.valueOf(adException.getCode());
        } else {
            num = null;
        }
        ProductionEnv.d(str, "onSnaptubeRequestFailed " + num);
        AdErrorLogger.logAdError(getPlacementAlias(), adException);
    }

    @Override // o.ng7.e
    public void onSnaptubeRequestSuccess(@Nullable ng7 ng7Var, @Nullable List<SnaptubeAdModel> list) {
        Integer num;
        String str = this.TAG;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        ProductionEnv.d(str, "onSnaptubeRequestSuccess size = " + num);
        zd0.d(getIoScope(), null, null, new FallbackNetworkAdapter$onSnaptubeRequestSuccess$1(list, this, null), 3, null);
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public void request(@NotNull Context context) {
        cr3.f(context, "context");
        this.context = context;
        if (this.mData == null) {
            invokeFailed(getRequestException("pos_info_illegal", 3));
            return;
        }
        String str = this.placementId;
        if (str != null && str.length() != 0) {
            zd0.d(getIoScope(), null, null, new FallbackNetworkAdapter$request$1(this, context, null), 3, null);
        } else {
            invokeFailed(getRequestException("pos_no_config", 3));
        }
    }
}
