package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.ImmutableList;
import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.TrimmedThrowableData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
/* loaded from: classes.dex */
public class CrashlyticsReportDataCapture {
    public static final String e = String.format(Locale.US, "Crashlytics Android SDK/%s", "17.2.2");

    /* renamed from: f  reason: collision with root package name */
    public static final HashMap f626f;

    /* renamed from: a  reason: collision with root package name */
    public final Context f627a;

    /* renamed from: b  reason: collision with root package name */
    public final IdManager f628b;

    /* renamed from: c  reason: collision with root package name */
    public final AppData f629c;

    /* renamed from: d  reason: collision with root package name */
    public final StackTraceTrimmingStrategy f630d;

    static {
        HashMap hashMap = new HashMap();
        f626f = hashMap;
        hashMap.put("armeabi", 5);
        hashMap.put("armeabi-v7a", 6);
        hashMap.put("arm64-v8a", 9);
        hashMap.put("x86", 0);
        hashMap.put("x86_64", 1);
    }

    public CrashlyticsReportDataCapture(Context context, IdManager idManager, AppData appData, StackTraceTrimmingStrategy stackTraceTrimmingStrategy) {
        this.f627a = context;
        this.f628b = idManager;
        this.f629c = appData;
        this.f630d = stackTraceTrimmingStrategy;
    }

    public static CrashlyticsReport.Session.Event.Application.Execution.Exception b(TrimmedThrowableData trimmedThrowableData, int i6, int i7, int i8) {
        String str = trimmedThrowableData.className;
        String str2 = trimmedThrowableData.localizedMessage;
        StackTraceElement[] stackTraceElementArr = trimmedThrowableData.stacktrace;
        int i9 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        TrimmedThrowableData trimmedThrowableData2 = trimmedThrowableData.cause;
        if (i8 >= i7) {
            TrimmedThrowableData trimmedThrowableData3 = trimmedThrowableData2;
            while (trimmedThrowableData3 != null) {
                trimmedThrowableData3 = trimmedThrowableData3.cause;
                i9++;
            }
        }
        CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder overflowCount = CrashlyticsReport.Session.Event.Application.Execution.Exception.builder().setType(str).setReason(str2).setFrames(ImmutableList.from(c(stackTraceElementArr, i6))).setOverflowCount(i9);
        if (trimmedThrowableData2 != null && i9 == 0) {
            overflowCount.setCausedBy(b(trimmedThrowableData2, i6, i7, i8 + 1));
        }
        return overflowCount.build();
    }

    public static ImmutableList c(StackTraceElement[] stackTraceElementArr, int i6) {
        long j6;
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder importance = CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.builder().setImportance(i6);
            long j7 = 0;
            if (stackTraceElement.isNativeMethod()) {
                j6 = Math.max(stackTraceElement.getLineNumber(), 0L);
            } else {
                j6 = 0;
            }
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j7 = stackTraceElement.getLineNumber();
            }
            arrayList.add(importance.setPc(j6).setSymbol(str).setFile(fileName).setOffset(j7).build());
        }
        return ImmutableList.from(arrayList);
    }

    public static CrashlyticsReport.Session.Event.Application.Execution.Thread d(Thread thread, StackTraceElement[] stackTraceElementArr, int i6) {
        return CrashlyticsReport.Session.Event.Application.Execution.Thread.builder().setName(thread.getName()).setImportance(i6).setFrames(ImmutableList.from(c(stackTraceElementArr, i6))).build();
    }

    public final CrashlyticsReport.Builder a() {
        return CrashlyticsReport.builder().setSdkVersion("17.2.2").setGmpAppId(this.f629c.googleAppId).setInstallationUuid(this.f628b.getCrashlyticsInstallId()).setBuildVersion(this.f629c.versionCode).setDisplayVersion(this.f629c.versionName).setPlatform(4);
    }

    public CrashlyticsReport.Session.Event captureEventData(Throwable th, Thread thread, String str, long j6, int i6, int i7, boolean z5) {
        Boolean bool;
        boolean z6;
        int i8 = this.f627a.getResources().getConfiguration().orientation;
        TrimmedThrowableData trimmedThrowableData = new TrimmedThrowableData(th, this.f630d);
        CrashlyticsReport.Session.Event.Builder timestamp = CrashlyticsReport.Session.Event.builder().setType(str).setTimestamp(j6);
        ActivityManager.RunningAppProcessInfo appProcessInfo = CommonUtils.getAppProcessInfo(this.f629c.packageName, this.f627a);
        Double d2 = null;
        if (appProcessInfo != null) {
            if (appProcessInfo.importance != 100) {
                z6 = true;
            } else {
                z6 = false;
            }
            bool = Boolean.valueOf(z6);
        } else {
            bool = null;
        }
        CrashlyticsReport.Session.Event.Application.Builder uiOrientation = CrashlyticsReport.Session.Event.Application.builder().setBackground(bool).setUiOrientation(i8);
        CrashlyticsReport.Session.Event.Application.Execution.Builder builder = CrashlyticsReport.Session.Event.Application.Execution.builder();
        ArrayList arrayList = new ArrayList();
        arrayList.add(d(thread, trimmedThrowableData.stacktrace, i6));
        if (z5) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(d(key, this.f630d.getTrimmedStackTrace(entry.getValue()), 0));
                }
            }
        }
        CrashlyticsReport.Session.Event.Builder app = timestamp.setApp(uiOrientation.setExecution(builder.setThreads(ImmutableList.from(arrayList)).setException(b(trimmedThrowableData, i6, i7, 0)).setSignal(CrashlyticsReport.Session.Event.Application.Execution.Signal.builder().setName("0").setCode("0").setAddress(0L).build()).setBinaries(ImmutableList.from(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.builder().setBaseAddress(0L).setSize(0L).setName(this.f629c.packageName).setUuid(this.f629c.buildId).build())).build()).build());
        BatteryState batteryState = BatteryState.get(this.f627a);
        Float batteryLevel = batteryState.getBatteryLevel();
        if (batteryLevel != null) {
            d2 = Double.valueOf(batteryLevel.doubleValue());
        }
        int batteryVelocity = batteryState.getBatteryVelocity();
        return app.setDevice(CrashlyticsReport.Session.Event.Device.builder().setBatteryLevel(d2).setBatteryVelocity(batteryVelocity).setProximityOn(CommonUtils.getProximitySensorEnabled(this.f627a)).setOrientation(i8).setRamUsed(CommonUtils.getTotalRamInBytes() - CommonUtils.calculateFreeRamInBytes(this.f627a)).setDiskUsed(CommonUtils.calculateUsedDiskSpaceInBytes(Environment.getDataDirectory().getPath())).build()).build();
    }

    public CrashlyticsReport captureReportData(String str, long j6) {
        Integer num;
        CrashlyticsReport.Builder a6 = a();
        CrashlyticsReport.Session.Builder os = CrashlyticsReport.Session.builder().setStartedAt(j6).setIdentifier(str).setGenerator(e).setApp(CrashlyticsReport.Session.Application.builder().setIdentifier(this.f628b.getAppIdentifier()).setVersion(this.f629c.versionCode).setDisplayVersion(this.f629c.versionName).setInstallationUuid(this.f628b.getCrashlyticsInstallId()).build()).setOs(CrashlyticsReport.Session.OperatingSystem.builder().setPlatform(3).setVersion(Build.VERSION.RELEASE).setBuildVersion(Build.VERSION.CODENAME).setJailbroken(CommonUtils.isRooted(this.f627a)).build());
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        String str2 = Build.CPU_ABI;
        int intValue = (TextUtils.isEmpty(str2) || (num = (Integer) f626f.get(str2.toLowerCase(Locale.US))) == null) ? 7 : num.intValue();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long totalRamInBytes = CommonUtils.getTotalRamInBytes();
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        boolean isEmulator = CommonUtils.isEmulator(this.f627a);
        return a6.setSession(os.setDevice(CrashlyticsReport.Session.Device.builder().setArch(intValue).setModel(Build.MODEL).setCores(availableProcessors).setRam(totalRamInBytes).setDiskSpace(blockCount).setSimulator(isEmulator).setState(CommonUtils.getDeviceState(this.f627a)).setManufacturer(Build.MANUFACTURER).setModelClass(Build.PRODUCT).build()).setGeneratorType(3).build()).build();
    }

    public CrashlyticsReport captureReportData() {
        return a().build();
    }
}
