package n1;

import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public interface p7 extends IInterface {
    void beginAdUnitExposure(String str, long j6);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void endAdUnitExposure(String str, long j6);

    void generateEventId(za zaVar);

    void getAppInstanceId(za zaVar);

    void getCachedAppInstanceId(za zaVar);

    void getConditionalUserProperties(String str, String str2, za zaVar);

    void getCurrentScreenClass(za zaVar);

    void getCurrentScreenName(za zaVar);

    void getGmpAppId(za zaVar);

    void getMaxUserProperties(String str, za zaVar);

    void getTestFlag(za zaVar, int i6);

    void getUserProperties(String str, String str2, boolean z5, za zaVar);

    void initForTests(Map map);

    void initialize(h1.a aVar, hb hbVar, long j6);

    void isDataCollectionEnabled(za zaVar);

    void logEvent(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j6);

    void logEventAndBundle(String str, String str2, Bundle bundle, za zaVar, long j6);

    void logHealthData(int i6, String str, h1.a aVar, h1.a aVar2, h1.a aVar3);

    void onActivityCreated(h1.a aVar, Bundle bundle, long j6);

    void onActivityDestroyed(h1.a aVar, long j6);

    void onActivityPaused(h1.a aVar, long j6);

    void onActivityResumed(h1.a aVar, long j6);

    void onActivitySaveInstanceState(h1.a aVar, za zaVar, long j6);

    void onActivityStarted(h1.a aVar, long j6);

    void onActivityStopped(h1.a aVar, long j6);

    void performAction(Bundle bundle, za zaVar, long j6);

    void registerOnMeasurementEventListener(ab abVar);

    void resetAnalyticsData(long j6);

    void setConditionalUserProperty(Bundle bundle, long j6);

    void setCurrentScreen(h1.a aVar, String str, String str2, long j6);

    void setDataCollectionEnabled(boolean z5);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(ab abVar);

    void setInstanceIdProvider(fb fbVar);

    void setMeasurementEnabled(boolean z5, long j6);

    void setMinimumSessionDuration(long j6);

    void setSessionTimeoutDuration(long j6);

    void setUserId(String str, long j6);

    void setUserProperty(String str, String str2, h1.a aVar, boolean z5, long j6);

    void unregisterOnMeasurementEventListener(ab abVar);
}
