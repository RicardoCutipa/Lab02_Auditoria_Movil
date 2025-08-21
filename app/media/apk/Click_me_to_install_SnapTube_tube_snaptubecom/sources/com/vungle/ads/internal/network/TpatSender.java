package com.vungle.ads.internal.network;

import androidx.annotation.VisibleForTesting;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.Constants;
import com.vungle.ads.internal.model.ErrorInfo;
import com.vungle.ads.internal.network.TpatSender;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.ui.AdActivity;
import com.vungle.ads.internal.util.LogEntry;
import com.vungle.ads.internal.util.Logger;
import com.vungle.ads.internal.util.PathProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.c;
import kotlin.text.Regex;
import o.b47;
import o.cr3;
import o.dd8;
import o.e47;
import o.nf1;
import o.nu3;
import o.ux3;
import o.ve6;
import o.wx3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u001c\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 @2\u00020\u0001:\u0001@B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\u00020\u00162\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020\u00162\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0#2\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b(\u0010\"J-\u0010,\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u00132\u0006\u0010+\u001a\u00020*2\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0006H\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000fH\u0007¢\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010>¨\u0006A"}, d2 = {"Lcom/vungle/ads/internal/network/TpatSender;", "", "Lcom/vungle/ads/internal/network/VungleApiClient;", "vungleApiClient", "Lcom/vungle/ads/internal/util/LogEntry;", "logEntry", "Ljava/util/concurrent/Executor;", "ioExecutor", "Lcom/vungle/ads/internal/util/PathProvider;", "pathProvider", "Lcom/vungle/ads/internal/signals/SignalManager;", "signalManager", "<init>", "(Lcom/vungle/ads/internal/network/VungleApiClient;Lcom/vungle/ads/internal/util/LogEntry;Ljava/util/concurrent/Executor;Lcom/vungle/ads/internal/util/PathProvider;Lcom/vungle/ads/internal/signals/SignalManager;)V", "", "", "", "getStoredTpats", "()Ljava/util/Map;", "Lcom/vungle/ads/internal/network/GenericTpatRequest;", "getStoredGenericTpats", "tpats", "Lo/dd8;", "saveStoredTpats", "(Ljava/util/Map;)V", "saveStoredGenericTpats", "Lcom/vungle/ads/internal/model/ErrorInfo;", "error", "urlWithSessionId", "logTpatError", "(Lcom/vungle/ads/internal/model/ErrorInfo;Ljava/lang/String;)V", "urlString", "executor", "sendWinNotification", "(Ljava/lang/String;Ljava/util/concurrent/Executor;)V", "", "urls", "sendTpats", "(Ljava/lang/Iterable;Ljava/util/concurrent/Executor;)V", "url", "sendTpat", AdActivity.REQUEST_KEY_EXTRA, "", "retry", "sendGenericTpat", "(Ljava/lang/String;Lcom/vungle/ads/internal/network/GenericTpatRequest;ZLjava/util/concurrent/Executor;)V", "resendStoredTpats$vungle_ads_release", "(Ljava/util/concurrent/Executor;)V", "resendStoredTpats", "injectSessionIdToUrl", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/vungle/ads/internal/network/VungleApiClient;", "getVungleApiClient", "()Lcom/vungle/ads/internal/network/VungleApiClient;", "Lcom/vungle/ads/internal/util/LogEntry;", "getLogEntry", "()Lcom/vungle/ads/internal/util/LogEntry;", "Lcom/vungle/ads/internal/signals/SignalManager;", "getSignalManager", "()Lcom/vungle/ads/internal/signals/SignalManager;", "Lcom/vungle/ads/internal/persistence/FilePreferences;", "tpatFilePreferences", "Lcom/vungle/ads/internal/persistence/FilePreferences;", "genericTpatFilePreferences", "Companion", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class TpatSender {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final String FAILED_GENERIC_TPATS = "FAILED_GENERIC_TPATS";
    @NotNull
    private static final String FAILED_TPATS = "FAILED_TPATS";
    private static final int MAX_RETRIES = 5;
    @NotNull
    private static final String TAG = "TpatSender";
    @NotNull
    private final FilePreferences genericTpatFilePreferences;
    @Nullable
    private final LogEntry logEntry;
    @Nullable
    private final SignalManager signalManager;
    @NotNull
    private final FilePreferences tpatFilePreferences;
    @NotNull
    private final VungleApiClient vungleApiClient;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/vungle/ads/internal/network/TpatSender$Companion;", "", "()V", TpatSender.FAILED_GENERIC_TPATS, "", TpatSender.FAILED_TPATS, "MAX_RETRIES", "", "TAG", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes4.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HttpMethod.values().length];
            iArr[HttpMethod.GET.ordinal()] = 1;
            iArr[HttpMethod.POST.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TpatSender(@NotNull VungleApiClient vungleApiClient, @Nullable LogEntry logEntry, @NotNull Executor executor, @NotNull PathProvider pathProvider, @Nullable SignalManager signalManager) {
        cr3.f(vungleApiClient, "vungleApiClient");
        cr3.f(executor, "ioExecutor");
        cr3.f(pathProvider, "pathProvider");
        this.vungleApiClient = vungleApiClient;
        this.logEntry = logEntry;
        this.signalManager = signalManager;
        FilePreferences.Companion companion = FilePreferences.Companion;
        this.tpatFilePreferences = companion.get(executor, pathProvider, FilePreferences.TPAT_FAILED_FILENAME);
        this.genericTpatFilePreferences = companion.get(executor, pathProvider, FilePreferences.GENERIC_TPAT_FAILED_FILENAME);
    }

    private final Map<String, GenericTpatRequest> getStoredGenericTpats() {
        Object m508constructorimpl;
        String string = this.genericTpatFilePreferences.getString(FAILED_GENERIC_TPATS);
        if (string != null) {
            try {
                Result.a aVar = Result.Companion;
                nu3.a aVar2 = nu3.d;
                e47 a = aVar2.a();
                wx3.a aVar3 = wx3.c;
                ux3 c = b47.c(a, ve6.e(ve6.n(Map.class, aVar3.a(ve6.l(String.class)), aVar3.a(ve6.l(GenericTpatRequest.class)))));
                cr3.d(c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                m508constructorimpl = Result.m508constructorimpl((Map) aVar2.b(c, string));
            } catch (Throwable th) {
                Result.a aVar4 = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(c.a(th));
            }
            Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
            if (m511exceptionOrNullimpl != null) {
                Logger.Companion companion = Logger.Companion;
                companion.e(TAG, "Failed to decode stored generic tpats: " + m511exceptionOrNullimpl);
            }
            if (Result.m513isFailureimpl(m508constructorimpl)) {
                m508constructorimpl = null;
            }
            Map<String, GenericTpatRequest> map = (Map) m508constructorimpl;
            if (map == null) {
                return new LinkedHashMap();
            }
            return map;
        }
        return new LinkedHashMap();
    }

    private final Map<String, Integer> getStoredTpats() {
        Object m508constructorimpl;
        String string = this.tpatFilePreferences.getString(FAILED_TPATS);
        if (string != null) {
            try {
                Result.a aVar = Result.Companion;
                nu3.a aVar2 = nu3.d;
                e47 a = aVar2.a();
                wx3.a aVar3 = wx3.c;
                ux3 c = b47.c(a, ve6.e(ve6.n(Map.class, aVar3.a(ve6.l(String.class)), aVar3.a(ve6.l(Integer.TYPE)))));
                cr3.d(c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                m508constructorimpl = Result.m508constructorimpl((Map) aVar2.b(c, string));
            } catch (Throwable th) {
                Result.a aVar4 = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(c.a(th));
            }
            Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
            if (m511exceptionOrNullimpl != null) {
                Logger.Companion companion = Logger.Companion;
                companion.e(TAG, "Failed to decode stored tpats: " + m511exceptionOrNullimpl);
            }
            if (Result.m513isFailureimpl(m508constructorimpl)) {
                m508constructorimpl = null;
            }
            Map<String, Integer> map = (Map) m508constructorimpl;
            if (map == null) {
                return new LinkedHashMap();
            }
            return map;
        }
        return new LinkedHashMap();
    }

    private final void logTpatError(ErrorInfo errorInfo, String str) {
        Logger.Companion companion = Logger.Companion;
        companion.e(TAG, "Failed with " + errorInfo.getDescription() + ", url:" + str);
        Sdk.SDKError.Reason reason = errorInfo.getReason();
        new TpatError(reason, "Fail to send " + str + ", error: " + errorInfo.getDescription()).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
    }

    private final void saveStoredGenericTpats(Map<String, GenericTpatRequest> map) {
        Object m508constructorimpl;
        try {
            Result.a aVar = Result.Companion;
            FilePreferences filePreferences = this.genericTpatFilePreferences;
            nu3.a aVar2 = nu3.d;
            e47 a = aVar2.a();
            wx3.a aVar3 = wx3.c;
            ux3 c = b47.c(a, ve6.e(ve6.n(Map.class, aVar3.a(ve6.l(String.class)), aVar3.a(ve6.l(GenericTpatRequest.class)))));
            cr3.d(c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            filePreferences.put(FAILED_GENERIC_TPATS, aVar2.c(c, map)).apply();
            m508constructorimpl = Result.m508constructorimpl(dd8.a);
        } catch (Throwable th) {
            Result.a aVar4 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(c.a(th));
        }
        if (Result.m511exceptionOrNullimpl(m508constructorimpl) != null) {
            Logger.Companion companion = Logger.Companion;
            companion.e(TAG, "Failed to encode the about to storing generic tpats: " + map);
        }
    }

    private final void saveStoredTpats(Map<String, Integer> map) {
        Object m508constructorimpl;
        try {
            Result.a aVar = Result.Companion;
            FilePreferences filePreferences = this.tpatFilePreferences;
            nu3.a aVar2 = nu3.d;
            e47 a = aVar2.a();
            wx3.a aVar3 = wx3.c;
            ux3 c = b47.c(a, ve6.e(ve6.n(Map.class, aVar3.a(ve6.l(String.class)), aVar3.a(ve6.l(Integer.TYPE)))));
            cr3.d(c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            filePreferences.put(FAILED_TPATS, aVar2.c(c, map)).apply();
            m508constructorimpl = Result.m508constructorimpl(dd8.a);
        } catch (Throwable th) {
            Result.a aVar4 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(c.a(th));
        }
        if (Result.m511exceptionOrNullimpl(m508constructorimpl) != null) {
            Logger.Companion companion = Logger.Companion;
            companion.e(TAG, "Failed to encode the about to storing tpats: " + map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendGenericTpat$lambda-3  reason: not valid java name */
    public static final void m316sendGenericTpat$lambda3(TpatSender tpatSender, String str, GenericTpatRequest genericTpatRequest, String str2, boolean z) {
        int i;
        ErrorInfo pingTPAT$default;
        GenericTpatRequest genericTpatRequest2;
        cr3.f(tpatSender, "this$0");
        cr3.f(str, "$url");
        cr3.f(genericTpatRequest, "$request");
        cr3.f(str2, "$urlWithSessionId");
        Map<String, GenericTpatRequest> storedGenericTpats = tpatSender.getStoredGenericTpats();
        GenericTpatRequest genericTpatRequest3 = storedGenericTpats.get(str);
        if (genericTpatRequest3 != null) {
            i = genericTpatRequest3.getAttempt();
        } else {
            i = 0;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[genericTpatRequest.getMethod().ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                pingTPAT$default = tpatSender.vungleApiClient.pingTPAT(str2, genericTpatRequest.getHeaders(), genericTpatRequest.getBody(), HttpMethod.POST, tpatSender.logEntry);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            pingTPAT$default = VungleApiClient.pingTPAT$default(tpatSender.vungleApiClient, str2, genericTpatRequest.getHeaders(), null, null, tpatSender.logEntry, 12, null);
        }
        if (pingTPAT$default == null) {
            if (i != 0) {
                storedGenericTpats.remove(str);
                tpatSender.saveStoredGenericTpats(storedGenericTpats);
                return;
            }
            return;
        }
        if (!pingTPAT$default.getErrorIsTerminal() && z) {
            if (i >= 5) {
                storedGenericTpats.remove(str);
                tpatSender.saveStoredGenericTpats(storedGenericTpats);
                new TpatError(Sdk.SDKError.Reason.TPAT_RETRY_FAILED, str2).setLogEntry$vungle_ads_release(tpatSender.logEntry).logErrorNoReturnValue$vungle_ads_release();
            } else {
                GenericTpatRequest genericTpatRequest4 = storedGenericTpats.get(str);
                if (genericTpatRequest4 != null) {
                    genericTpatRequest2 = GenericTpatRequest.copy$default(genericTpatRequest4, null, null, null, i + 1, 7, null);
                } else {
                    genericTpatRequest2 = null;
                }
                if (genericTpatRequest2 == null) {
                    genericTpatRequest2 = new GenericTpatRequest(genericTpatRequest.getMethod(), genericTpatRequest.getHeaders(), genericTpatRequest.getBody(), i + 1);
                }
                storedGenericTpats.put(str, genericTpatRequest2);
                tpatSender.saveStoredGenericTpats(storedGenericTpats);
            }
        }
        tpatSender.logTpatError(pingTPAT$default, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendTpat$lambda-2  reason: not valid java name */
    public static final void m317sendTpat$lambda2(TpatSender tpatSender, String str, String str2) {
        int i;
        cr3.f(tpatSender, "this$0");
        cr3.f(str, "$url");
        cr3.f(str2, "$urlWithSessionId");
        Map<String, Integer> storedTpats = tpatSender.getStoredTpats();
        Integer num = storedTpats.get(str);
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        ErrorInfo pingTPAT$default = VungleApiClient.pingTPAT$default(tpatSender.vungleApiClient, str2, null, null, null, tpatSender.logEntry, 14, null);
        if (pingTPAT$default == null) {
            if (i != 0) {
                storedTpats.remove(str);
                tpatSender.saveStoredTpats(storedTpats);
                return;
            }
            return;
        }
        if (!pingTPAT$default.getErrorIsTerminal()) {
            if (i >= 5) {
                storedTpats.remove(str);
                tpatSender.saveStoredTpats(storedTpats);
                new TpatError(Sdk.SDKError.Reason.TPAT_RETRY_FAILED, str2).setLogEntry$vungle_ads_release(tpatSender.logEntry).logErrorNoReturnValue$vungle_ads_release();
            } else {
                storedTpats.put(str, Integer.valueOf(i + 1));
                tpatSender.saveStoredTpats(storedTpats);
            }
        }
        tpatSender.logTpatError(pingTPAT$default, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendWinNotification$lambda-0  reason: not valid java name */
    public static final void m318sendWinNotification$lambda0(TpatSender tpatSender, String str) {
        cr3.f(tpatSender, "this$0");
        cr3.f(str, "$url");
        ErrorInfo pingTPAT$default = VungleApiClient.pingTPAT$default(tpatSender.vungleApiClient, str, null, null, null, tpatSender.logEntry, 14, null);
        if (pingTPAT$default != null) {
            Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.AD_WIN_NOTIFICATION_ERROR;
            new TpatError(reason, "Fail to send " + str + ", error: " + pingTPAT$default.getDescription()).setLogEntry$vungle_ads_release(tpatSender.logEntry).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    @Nullable
    public final LogEntry getLogEntry() {
        return this.logEntry;
    }

    @Nullable
    public final SignalManager getSignalManager() {
        return this.signalManager;
    }

    @NotNull
    public final VungleApiClient getVungleApiClient() {
        return this.vungleApiClient;
    }

    @VisibleForTesting
    @NotNull
    public final String injectSessionIdToUrl(@NotNull String str) {
        cr3.f(str, "url");
        SignalManager signalManager = this.signalManager;
        String str2 = (signalManager == null || (str2 = signalManager.getUuid()) == null) ? "" : "";
        if (str2.length() > 0) {
            String quote = Pattern.quote(Constants.SESSION_ID);
            cr3.e(quote, "quote(Constants.SESSION_ID)");
            return new Regex(quote).replace(str, str2);
        }
        return str;
    }

    public final void resendStoredTpats$vungle_ads_release(@NotNull Executor executor) {
        cr3.f(executor, "executor");
        for (Map.Entry<String, Integer> entry : getStoredTpats().entrySet()) {
            sendTpat(entry.getKey(), executor);
        }
        for (Map.Entry<String, GenericTpatRequest> entry2 : getStoredGenericTpats().entrySet()) {
            GenericTpatRequest value = entry2.getValue();
            sendGenericTpat(entry2.getKey(), new GenericTpatRequest(value.getMethod(), value.getHeaders(), value.getBody(), 0, 8, (nf1) null), true, executor);
        }
    }

    public final void sendGenericTpat(@NotNull final String str, @NotNull final GenericTpatRequest genericTpatRequest, final boolean z, @NotNull Executor executor) {
        cr3.f(str, "url");
        cr3.f(genericTpatRequest, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(executor, "executor");
        final String injectSessionIdToUrl = injectSessionIdToUrl(str);
        executor.execute(new Runnable() { // from class: o.c68
            @Override // java.lang.Runnable
            public final void run() {
                TpatSender.m316sendGenericTpat$lambda3(TpatSender.this, str, genericTpatRequest, injectSessionIdToUrl, z);
            }
        });
    }

    public final void sendTpat(@NotNull final String str, @NotNull Executor executor) {
        cr3.f(str, "url");
        cr3.f(executor, "executor");
        final String injectSessionIdToUrl = injectSessionIdToUrl(str);
        executor.execute(new Runnable() { // from class: o.d68
            @Override // java.lang.Runnable
            public final void run() {
                TpatSender.m317sendTpat$lambda2(TpatSender.this, str, injectSessionIdToUrl);
            }
        });
    }

    public final void sendTpats(@NotNull Iterable<String> iterable, @NotNull Executor executor) {
        cr3.f(iterable, "urls");
        cr3.f(executor, "executor");
        for (String str : iterable) {
            sendTpat(str, executor);
        }
    }

    public final void sendWinNotification(@NotNull String str, @NotNull Executor executor) {
        cr3.f(str, "urlString");
        cr3.f(executor, "executor");
        final String injectSessionIdToUrl = injectSessionIdToUrl(str);
        executor.execute(new Runnable() { // from class: o.b68
            @Override // java.lang.Runnable
            public final void run() {
                TpatSender.m318sendWinNotification$lambda0(TpatSender.this, injectSessionIdToUrl);
            }
        });
    }

    public /* synthetic */ TpatSender(VungleApiClient vungleApiClient, LogEntry logEntry, Executor executor, PathProvider pathProvider, SignalManager signalManager, int i, nf1 nf1Var) {
        this(vungleApiClient, (i & 2) != 0 ? null : logEntry, executor, pathProvider, (i & 16) != 0 ? null : signalManager);
    }
}
