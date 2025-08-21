package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import c.b;
import com.bytedance.boost_multidex.Constants;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.log.LogFileManager;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.persistence.FileStoreImpl;
import com.google.firebase.crashlytics.internal.proto.ClsFileOutputStream;
import com.google.firebase.crashlytics.internal.proto.CodedOutputStream;
import com.google.firebase.crashlytics.internal.proto.SessionProtobufHelper;
import com.google.firebase.crashlytics.internal.report.ReportManager;
import com.google.firebase.crashlytics.internal.report.ReportUploader;
import com.google.firebase.crashlytics.internal.report.model.Report;
import com.google.firebase.crashlytics.internal.report.network.CompositeCreateReportSpiCall;
import com.google.firebase.crashlytics.internal.report.network.DefaultCreateReportSpiCall;
import com.google.firebase.crashlytics.internal.report.network.NativeCreateReportSpiCall;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.stacktrace.MiddleOutFallbackStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.RemoveRepeatsStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.TrimmedThrowableData;
import com.google.firebase.crashlytics.internal.unity.ResourceUnityVersionProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import k3.e;
import s1.g;
import s1.h;
import s1.i;
import s1.k;
import s1.u;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class CrashlyticsController {
    public static final FilenameFilter A;
    public static final FilenameFilter B;
    public static final Comparator<File> C;
    public static final Comparator<File> D;
    public static final Pattern E;
    public static final Map<String, String> F;
    public static final String[] G;

    /* renamed from: z  reason: collision with root package name */
    public static final FilenameFilter f515z = new FileNameContainsFilter() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.1
        @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.FileNameContainsFilter, java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (super.accept(file, str) && str.endsWith(ClsFileOutputStream.SESSION_FILE_EXTENSION)) {
                return true;
            }
            return false;
        }
    };

    /* renamed from: b  reason: collision with root package name */
    public final Context f517b;

    /* renamed from: c  reason: collision with root package name */
    public final DataCollectionArbiter f518c;

    /* renamed from: d  reason: collision with root package name */
    public final CrashlyticsFileMarker f519d;
    public final UserMetadata e;

    /* renamed from: f  reason: collision with root package name */
    public final CrashlyticsBackgroundWorker f520f;

    /* renamed from: g  reason: collision with root package name */
    public final HttpRequestFactory f521g;

    /* renamed from: h  reason: collision with root package name */
    public final IdManager f522h;

    /* renamed from: i  reason: collision with root package name */
    public final FileStore f523i;

    /* renamed from: j  reason: collision with root package name */
    public final AppData f524j;

    /* renamed from: l  reason: collision with root package name */
    public final LogFileDirectoryProvider f526l;

    /* renamed from: m  reason: collision with root package name */
    public final LogFileManager f527m;

    /* renamed from: n  reason: collision with root package name */
    public final ReportManager f528n;

    /* renamed from: o  reason: collision with root package name */
    public final ReportUploader.HandlingExceptionCheck f529o;

    /* renamed from: p  reason: collision with root package name */
    public final CrashlyticsNativeComponent f530p;

    /* renamed from: q  reason: collision with root package name */
    public final MiddleOutFallbackStrategy f531q;

    /* renamed from: r  reason: collision with root package name */
    public final String f532r;

    /* renamed from: s  reason: collision with root package name */
    public final AnalyticsEventLogger f533s;

    /* renamed from: t  reason: collision with root package name */
    public final SessionReportingCoordinator f534t;

    /* renamed from: u  reason: collision with root package name */
    public CrashlyticsUncaughtExceptionHandler f535u;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f516a = new AtomicInteger(0);

    /* renamed from: v  reason: collision with root package name */
    public i<Boolean> f536v = new i<>();

    /* renamed from: w  reason: collision with root package name */
    public i<Boolean> f537w = new i<>();

    /* renamed from: x  reason: collision with root package name */
    public i<Void> f538x = new i<>();

    /* renamed from: y  reason: collision with root package name */
    public AtomicBoolean f539y = new AtomicBoolean(false);

    /* renamed from: k  reason: collision with root package name */
    public final ReportUploader.Provider f525k = new ReportUploader.Provider() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.9
        @Override // com.google.firebase.crashlytics.internal.report.ReportUploader.Provider
        public ReportUploader createReportUploader(AppSettingsData appSettingsData) {
            String str = appSettingsData.reportsUrl;
            String str2 = appSettingsData.ndkReportsUrl;
            String str3 = appSettingsData.organizationId;
            CrashlyticsController crashlyticsController = CrashlyticsController.this;
            String stringsFileValue = CommonUtils.getStringsFileValue(crashlyticsController.f517b, "com.crashlytics.ApiEndpoint");
            CompositeCreateReportSpiCall compositeCreateReportSpiCall = new CompositeCreateReportSpiCall(new DefaultCreateReportSpiCall(stringsFileValue, str, crashlyticsController.f521g, CrashlyticsCore.getVersion()), new NativeCreateReportSpiCall(stringsFileValue, str2, crashlyticsController.f521g, CrashlyticsCore.getVersion()));
            String str4 = CrashlyticsController.this.f524j.googleAppId;
            DataTransportState f6 = DataTransportState.f(appSettingsData);
            CrashlyticsController crashlyticsController2 = CrashlyticsController.this;
            return new ReportUploader(str3, str4, f6, crashlyticsController2.f528n, compositeCreateReportSpiCall, crashlyticsController2.f529o);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.firebase.crashlytics.internal.common.CrashlyticsController$8  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass8 implements g<Boolean, Void> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f585a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ float f586b = 1.0f;

        public AnonymousClass8(h hVar) {
            this.f585a = hVar;
        }

        @Override // s1.g
        public h<Void> then(final Boolean bool) {
            return CrashlyticsController.this.f520f.submitTask(new Callable<h<Void>>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.8.1
                @Override // java.util.concurrent.Callable
                public h<Void> call() {
                    final List<Report> findReports = CrashlyticsController.this.f528n.findReports();
                    if (!bool.booleanValue()) {
                        Logger.getLogger().d("Reports are being deleted.");
                        for (File file : CrashlyticsController.this.l(CrashlyticsController.A)) {
                            file.delete();
                        }
                        CrashlyticsController.this.f528n.deleteReports(findReports);
                        CrashlyticsController.this.f534t.removeAllReports();
                        CrashlyticsController.this.f538x.c(null);
                        return k.e(null);
                    }
                    Logger.getLogger().d("Reports are being sent.");
                    final boolean booleanValue = bool.booleanValue();
                    CrashlyticsController.this.f518c.grantDataCollectionPermission(booleanValue);
                    final Executor executor = CrashlyticsController.this.f520f.getExecutor();
                    return AnonymousClass8.this.f585a.o(executor, new g<AppSettingsData, Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.8.1.1
                        @Override // s1.g
                        public h<Void> then(AppSettingsData appSettingsData) {
                            if (appSettingsData == null) {
                                Logger.getLogger().w("Received null app settings, cannot send reports during app startup.");
                                return k.e(null);
                            }
                            for (Report report : findReports) {
                                if (report.getType() == Report.Type.JAVA) {
                                    CrashlyticsController.c(report.getFile(), appSettingsData.organizationId);
                                }
                            }
                            CrashlyticsController.b(CrashlyticsController.this);
                            CrashlyticsController.this.f525k.createReportUploader(appSettingsData).uploadReportsAsync(findReports, booleanValue, AnonymousClass8.this.f586b);
                            CrashlyticsController.this.f534t.b(executor, DataTransportState.f(appSettingsData));
                            CrashlyticsController.this.f538x.c(null);
                            return k.e(null);
                        }
                    });
                }
            });
        }
    }

    /* loaded from: classes.dex */
    public static class AnySessionPartFileFilter implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (!CrashlyticsController.B.accept(file, str) && CrashlyticsController.E.matcher(str).matches()) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public interface CodedOutputStreamWriteAction {
        void writeTo(CodedOutputStream codedOutputStream);
    }

    /* loaded from: classes.dex */
    public static class FileNameContainsFilter implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        public final String f595a;

        public FileNameContainsFilter(String str) {
            this.f595a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (str.contains(this.f595a) && !str.endsWith(ClsFileOutputStream.IN_PROGRESS_SESSION_FILE_EXTENSION)) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class InvalidPartFileFilter implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (!ClsFileOutputStream.TEMP_FILENAME_FILTER.accept(file, str) && !str.contains("SessionMissingBinaryImages")) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static final class LogFileDirectoryProvider implements LogFileManager.DirectoryProvider {

        /* renamed from: a  reason: collision with root package name */
        public final FileStore f596a;

        public LogFileDirectoryProvider(FileStore fileStore) {
            this.f596a = fileStore;
        }

        @Override // com.google.firebase.crashlytics.internal.log.LogFileManager.DirectoryProvider
        public File getLogFileDir() {
            File file = new File(this.f596a.getFilesDir(), "log-files");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }
    }

    /* loaded from: classes.dex */
    public final class ReportUploaderFilesProvider implements ReportUploader.ReportFilesProvider {
        public ReportUploaderFilesProvider() {
        }

        @Override // com.google.firebase.crashlytics.internal.report.ReportUploader.ReportFilesProvider
        public File[] getCompleteSessionFiles() {
            return CrashlyticsController.this.k();
        }

        @Override // com.google.firebase.crashlytics.internal.report.ReportUploader.ReportFilesProvider
        public File[] getNativeReportFiles() {
            CrashlyticsController crashlyticsController = CrashlyticsController.this;
            crashlyticsController.getClass();
            File[] listFiles = new File(crashlyticsController.h(), "native-sessions").listFiles();
            if (listFiles == null) {
                return new File[0];
            }
            return listFiles;
        }
    }

    /* loaded from: classes.dex */
    public final class ReportUploaderHandlingExceptionCheck implements ReportUploader.HandlingExceptionCheck {
        public ReportUploaderHandlingExceptionCheck() {
        }

        @Override // com.google.firebase.crashlytics.internal.report.ReportUploader.HandlingExceptionCheck
        public boolean isHandlingException() {
            return CrashlyticsController.this.j();
        }
    }

    /* loaded from: classes.dex */
    public static final class SendReportRunnable implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final Context f599a;

        /* renamed from: b  reason: collision with root package name */
        public final Report f600b;

        /* renamed from: c  reason: collision with root package name */
        public final ReportUploader f601c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f602d;

        public SendReportRunnable(Context context, Report report, ReportUploader reportUploader, boolean z5) {
            this.f599a = context;
            this.f600b = report;
            this.f601c = reportUploader;
            this.f602d = z5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!CommonUtils.canTryConnection(this.f599a)) {
                return;
            }
            Logger.getLogger().d("Attempting to send crash report at time of crash...");
            this.f601c.uploadReport(this.f600b, this.f602d);
        }
    }

    /* loaded from: classes.dex */
    public static class SessionPartFileFilter implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        public final String f603a;

        public SessionPartFileFilter(String str) {
            this.f603a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (str.equals(this.f603a + ClsFileOutputStream.SESSION_FILE_EXTENSION) || !str.contains(this.f603a) || str.endsWith(ClsFileOutputStream.IN_PROGRESS_SESSION_FILE_EXTENSION)) {
                return false;
            }
            return true;
        }
    }

    static {
        FilenameFilter filenameFilter;
        filenameFilter = CrashlyticsController$$Lambda$1.f540a;
        A = filenameFilter;
        B = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                if (str.length() == 39 && str.endsWith(ClsFileOutputStream.SESSION_FILE_EXTENSION)) {
                    return true;
                }
                return false;
            }
        };
        C = new Comparator<File>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.3
            @Override // java.util.Comparator
            public int compare(File file, File file2) {
                return file2.getName().compareTo(file.getName());
            }
        };
        D = new Comparator<File>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.4
            @Override // java.util.Comparator
            public int compare(File file, File file2) {
                return file.getName().compareTo(file2.getName());
            }
        };
        E = Pattern.compile("([\\d|A-Z|a-z]{12}\\-[\\d|A-Z|a-z]{4}\\-[\\d|A-Z|a-z]{4}\\-[\\d|A-Z|a-z]{12}).+");
        F = Collections.singletonMap("X-CRASHLYTICS-SEND-FLAGS", "1");
        G = new String[]{"SessionUser", "SessionApp", "SessionOS", "SessionDevice"};
    }

    public CrashlyticsController(Context context, CrashlyticsBackgroundWorker crashlyticsBackgroundWorker, HttpRequestFactory httpRequestFactory, IdManager idManager, DataCollectionArbiter dataCollectionArbiter, FileStoreImpl fileStoreImpl, CrashlyticsFileMarker crashlyticsFileMarker, AppData appData, CrashlyticsNativeComponent crashlyticsNativeComponent, ResourceUnityVersionProvider resourceUnityVersionProvider, AnalyticsEventLogger analyticsEventLogger, SettingsDataProvider settingsDataProvider) {
        this.f517b = context;
        this.f520f = crashlyticsBackgroundWorker;
        this.f521g = httpRequestFactory;
        this.f522h = idManager;
        this.f518c = dataCollectionArbiter;
        this.f523i = fileStoreImpl;
        this.f519d = crashlyticsFileMarker;
        this.f524j = appData;
        this.f530p = crashlyticsNativeComponent;
        this.f532r = resourceUnityVersionProvider.getUnityVersion();
        this.f533s = analyticsEventLogger;
        UserMetadata userMetadata = new UserMetadata();
        this.e = userMetadata;
        LogFileDirectoryProvider logFileDirectoryProvider = new LogFileDirectoryProvider(fileStoreImpl);
        this.f526l = logFileDirectoryProvider;
        LogFileManager logFileManager = new LogFileManager(context, logFileDirectoryProvider);
        this.f527m = logFileManager;
        this.f528n = new ReportManager(new ReportUploaderFilesProvider());
        this.f529o = new ReportUploaderHandlingExceptionCheck();
        MiddleOutFallbackStrategy middleOutFallbackStrategy = new MiddleOutFallbackStrategy(1024, new RemoveRepeatsStrategy(10));
        this.f531q = middleOutFallbackStrategy;
        this.f534t = SessionReportingCoordinator.create(context, idManager, fileStoreImpl, appData, logFileManager, userMetadata, middleOutFallbackStrategy, settingsDataProvider);
    }

    public static void a(CrashlyticsController crashlyticsController) {
        crashlyticsController.getClass();
        final long time = new Date().getTime() / 1000;
        final String clsuuid = new CLSUUID(crashlyticsController.f522h).toString();
        Logger logger = Logger.getLogger();
        logger.d("Opening a new session with ID " + clsuuid);
        crashlyticsController.f530p.openSession(clsuuid);
        final String format = String.format(Locale.US, "Crashlytics Android SDK/%s", CrashlyticsCore.getVersion());
        crashlyticsController.r(clsuuid, "BeginSession", new CodedOutputStreamWriteAction() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.17
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.CodedOutputStreamWriteAction
            public void writeTo(CodedOutputStream codedOutputStream) {
                SessionProtobufHelper.writeBeginSession(codedOutputStream, clsuuid, format, time);
            }
        });
        crashlyticsController.f530p.writeBeginSession(clsuuid, format, time);
        final String appIdentifier = crashlyticsController.f522h.getAppIdentifier();
        AppData appData = crashlyticsController.f524j;
        final String str = appData.versionCode;
        final String str2 = appData.versionName;
        final String crashlyticsInstallId = crashlyticsController.f522h.getCrashlyticsInstallId();
        final int id = DeliveryMechanism.determineFrom(crashlyticsController.f524j.installerPackageName).getId();
        crashlyticsController.r(clsuuid, "SessionApp", new CodedOutputStreamWriteAction() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.18
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.CodedOutputStreamWriteAction
            public void writeTo(CodedOutputStream codedOutputStream) {
                SessionProtobufHelper.writeSessionApp(codedOutputStream, appIdentifier, str, str2, crashlyticsInstallId, id, CrashlyticsController.this.f532r);
            }
        });
        crashlyticsController.f530p.writeSessionApp(clsuuid, appIdentifier, str, str2, crashlyticsInstallId, id, crashlyticsController.f532r);
        final String str3 = Build.VERSION.RELEASE;
        final String str4 = Build.VERSION.CODENAME;
        final boolean isRooted = CommonUtils.isRooted(crashlyticsController.f517b);
        crashlyticsController.r(clsuuid, "SessionOS", new CodedOutputStreamWriteAction() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.19
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.CodedOutputStreamWriteAction
            public void writeTo(CodedOutputStream codedOutputStream) {
                SessionProtobufHelper.writeSessionOS(codedOutputStream, str3, str4, isRooted);
            }
        });
        crashlyticsController.f530p.writeSessionOs(clsuuid, str3, str4, isRooted);
        Context context = crashlyticsController.f517b;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        final int cpuArchitectureInt = CommonUtils.getCpuArchitectureInt();
        final String str5 = Build.MODEL;
        final int availableProcessors = Runtime.getRuntime().availableProcessors();
        final long totalRamInBytes = CommonUtils.getTotalRamInBytes();
        final long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        final boolean isEmulator = CommonUtils.isEmulator(context);
        final int deviceState = CommonUtils.getDeviceState(context);
        final String str6 = Build.MANUFACTURER;
        final String str7 = Build.PRODUCT;
        crashlyticsController.r(clsuuid, "SessionDevice", new CodedOutputStreamWriteAction() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.20
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.CodedOutputStreamWriteAction
            public void writeTo(CodedOutputStream codedOutputStream) {
                SessionProtobufHelper.writeSessionDevice(codedOutputStream, cpuArchitectureInt, str5, availableProcessors, totalRamInBytes, blockCount, isEmulator, deviceState, str6, str7);
            }
        });
        crashlyticsController.f530p.writeSessionDevice(clsuuid, cpuArchitectureInt, str5, availableProcessors, totalRamInBytes, blockCount, isEmulator, deviceState, str6, str7);
        crashlyticsController.f527m.setCurrentSession(clsuuid);
        crashlyticsController.f534t.onBeginSession(clsuuid.replaceAll("-", ""), time);
    }

    public static u b(CrashlyticsController crashlyticsController) {
        File[] l6;
        boolean z5;
        u c6;
        crashlyticsController.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : crashlyticsController.l(A)) {
            try {
                final long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    z5 = true;
                } catch (ClassNotFoundException unused) {
                    z5 = false;
                }
                if (z5) {
                    Logger.getLogger().d("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
                    c6 = k.e(null);
                } else {
                    c6 = k.c(new ScheduledThreadPoolExecutor(1), new Callable<Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.23
                        @Override // java.util.concurrent.Callable
                        public Void call() {
                            Bundle bundle = new Bundle();
                            bundle.putInt("fatal", 1);
                            bundle.putLong(Constants.KEY_TIME_STAMP, parseLong);
                            CrashlyticsController.this.f533s.logEvent("_ae", bundle);
                            return null;
                        }
                    });
                }
                arrayList.add(c6);
            } catch (NumberFormatException unused2) {
                Logger logger = Logger.getLogger();
                StringBuilder c7 = b.c("Could not parse timestamp from file ");
                c7.append(file.getName());
                logger.d(c7.toString());
            }
            file.delete();
        }
        return k.f(arrayList);
    }

    public static void c(File file, final String str) {
        FileOutputStream fileOutputStream;
        if (str == null) {
            return;
        }
        CodedOutputStreamWriteAction codedOutputStreamWriteAction = new CodedOutputStreamWriteAction() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.22
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.CodedOutputStreamWriteAction
            public void writeTo(CodedOutputStream codedOutputStream) {
                SessionProtobufHelper.writeSessionAppClsId(codedOutputStream, str);
            }
        };
        CodedOutputStream codedOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file, true);
            try {
                codedOutputStream = CodedOutputStream.newInstance(fileOutputStream);
                codedOutputStreamWriteAction.writeTo(codedOutputStream);
                StringBuilder c6 = b.c("Failed to flush to append to ");
                c6.append(file.getPath());
                CommonUtils.flushOrLog(codedOutputStream, c6.toString());
                CommonUtils.closeOrLog(fileOutputStream, "Failed to close " + file.getPath());
            } catch (Throwable th) {
                th = th;
                StringBuilder c7 = b.c("Failed to flush to append to ");
                c7.append(file.getPath());
                CommonUtils.flushOrLog(codedOutputStream, c7.toString());
                CommonUtils.closeOrLog(fileOutputStream, "Failed to close " + file.getPath());
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
    }

    public static String i(File file) {
        return file.getName().substring(0, 35);
    }

    public static void p(CodedOutputStream codedOutputStream, File[] fileArr, String str) {
        Arrays.sort(fileArr, CommonUtils.FILE_MODIFIED_COMPARATOR);
        for (File file : fileArr) {
            try {
                Logger.getLogger().d(String.format(Locale.US, "Found Non Fatal for session ID %s in %s ", str, file.getName()));
                s(codedOutputStream, file);
            } catch (Exception e) {
                Logger.getLogger().e("Error writting non-fatal to session.", e);
            }
        }
    }

    public static void s(CodedOutputStream codedOutputStream, File file) {
        if (!file.exists()) {
            Logger logger = Logger.getLogger();
            StringBuilder c6 = b.c("Tried to include a file that doesn't exist: ");
            c6.append(file.getName());
            logger.e(c6.toString());
            return;
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                int i6 = 0;
                while (i6 < length) {
                    int read = fileInputStream2.read(bArr, i6, length - i6);
                    if (read < 0) {
                        break;
                    }
                    i6 += read;
                }
                codedOutputStream.writeRawBytes(bArr);
                CommonUtils.closeOrLog(fileInputStream2, "Failed to close file input stream.");
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                CommonUtils.closeOrLog(fileInputStream, "Failed to close file input stream.");
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0455 A[LOOP:4: B:124:0x0453->B:125:0x0455, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0421 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(int r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 1172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.common.CrashlyticsController.d(int, boolean):void");
    }

    public final void e(long j6) {
        try {
            File h6 = h();
            new File(h6, ".ae" + j6).createNewFile();
        } catch (IOException unused) {
            Logger.getLogger().d("Could not write app exception marker.");
        }
    }

    public final boolean f(int i6) {
        this.f520f.checkRunningOnThread();
        if (j()) {
            Logger.getLogger().d("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        Logger.getLogger().d("Finalizing previously open sessions.");
        try {
            d(i6, true);
            Logger.getLogger().d("Closed all previously open sessions");
            return true;
        } catch (Exception e) {
            Logger.getLogger().e("Unable to finalize previously open sessions.", e);
            return false;
        }
    }

    public final String g() {
        File[] l6 = l(f515z);
        Arrays.sort(l6, C);
        if (l6.length > 0) {
            return i(l6[0]);
        }
        return null;
    }

    public final File h() {
        return this.f523i.getFilesDir();
    }

    public final boolean j() {
        CrashlyticsUncaughtExceptionHandler crashlyticsUncaughtExceptionHandler = this.f535u;
        if (crashlyticsUncaughtExceptionHandler != null && crashlyticsUncaughtExceptionHandler.f634d.get()) {
            return true;
        }
        return false;
    }

    public final File[] k() {
        LinkedList linkedList = new LinkedList();
        File file = new File(h(), "fatal-sessions");
        FilenameFilter filenameFilter = B;
        File[] listFiles = file.listFiles(filenameFilter);
        if (listFiles == null) {
            listFiles = new File[0];
        }
        Collections.addAll(linkedList, listFiles);
        File[] listFiles2 = new File(h(), "nonfatal-sessions").listFiles(filenameFilter);
        if (listFiles2 == null) {
            listFiles2 = new File[0];
        }
        Collections.addAll(linkedList, listFiles2);
        File[] listFiles3 = h().listFiles(filenameFilter);
        if (listFiles3 == null) {
            listFiles3 = new File[0];
        }
        Collections.addAll(linkedList, listFiles3);
        return (File[]) linkedList.toArray(new File[linkedList.size()]);
    }

    public final File[] l(FilenameFilter filenameFilter) {
        File[] listFiles = h().listFiles(filenameFilter);
        if (listFiles == null) {
            return new File[0];
        }
        return listFiles;
    }

    public final h m(h hVar) {
        h race;
        if (!this.f528n.areReportsAvailable()) {
            Logger.getLogger().d("No reports are available.");
            this.f536v.c(Boolean.FALSE);
            return k.e(null);
        }
        Logger.getLogger().d("Unsent reports are available.");
        if (this.f518c.isAutomaticDataCollectionEnabled()) {
            Logger.getLogger().d("Automatic data collection is enabled. Allowing upload.");
            this.f536v.c(Boolean.FALSE);
            race = k.e(Boolean.TRUE);
        } else {
            Logger.getLogger().d("Automatic data collection is disabled.");
            Logger.getLogger().d("Notifying that unsent reports are available.");
            this.f536v.c(Boolean.TRUE);
            h<TContinuationResult> p2 = this.f518c.waitForAutomaticDataCollectionEnabled().p(new g<Void, Boolean>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.7
                @Override // s1.g
                public h<Boolean> then(Void r12) {
                    return k.e(Boolean.TRUE);
                }
            });
            Logger.getLogger().d("Waiting for send/deleteUnsentReports to be called.");
            race = Utils.race(p2, this.f537w.f4360a);
        }
        return race.p(new AnonymousClass8(hVar));
    }

    public final void n(int i6, String str) {
        Utils.a(h(), new FileNameContainsFilter(e.e(str, "SessionEvent")), i6, D);
    }

    public final void o(CodedOutputStream codedOutputStream, String str) {
        String[] strArr;
        for (String str2 : G) {
            File[] l6 = l(new FileNameContainsFilter(b.b(str, str2, ClsFileOutputStream.SESSION_FILE_EXTENSION)));
            if (l6.length == 0) {
                Logger.getLogger().d("Can't find " + str2 + " data for session ID " + str);
            } else {
                Logger.getLogger().d("Collecting " + str2 + " data for session ID " + str);
                s(codedOutputStream, l6[0]);
            }
        }
    }

    public final void q(CodedOutputStream codedOutputStream, Thread thread, Throwable th, long j6, String str, boolean z5) {
        Thread[] threadArr;
        Map<String, String> customKeys;
        TreeMap treeMap;
        TrimmedThrowableData trimmedThrowableData = new TrimmedThrowableData(th, this.f531q);
        Context context = this.f517b;
        BatteryState batteryState = BatteryState.get(context);
        Float batteryLevel = batteryState.getBatteryLevel();
        int batteryVelocity = batteryState.getBatteryVelocity();
        boolean proximitySensorEnabled = CommonUtils.getProximitySensorEnabled(context);
        int i6 = context.getResources().getConfiguration().orientation;
        long totalRamInBytes = CommonUtils.getTotalRamInBytes() - CommonUtils.calculateFreeRamInBytes(context);
        long calculateUsedDiskSpaceInBytes = CommonUtils.calculateUsedDiskSpaceInBytes(Environment.getDataDirectory().getPath());
        ActivityManager.RunningAppProcessInfo appProcessInfo = CommonUtils.getAppProcessInfo(context.getPackageName(), context);
        LinkedList linkedList = new LinkedList();
        StackTraceElement[] stackTraceElementArr = trimmedThrowableData.stacktrace;
        String str2 = this.f524j.buildId;
        String appIdentifier = this.f522h.getAppIdentifier();
        int i7 = 0;
        if (z5) {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            Thread[] threadArr2 = new Thread[allStackTraces.size()];
            for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                threadArr2[i7] = entry.getKey();
                linkedList.add(this.f531q.getTrimmedStackTrace(entry.getValue()));
                i7++;
            }
            threadArr = threadArr2;
        } else {
            threadArr = new Thread[0];
        }
        if (!CommonUtils.getBooleanResourceValue(context, "com.crashlytics.CollectCustomKeys", true)) {
            customKeys = new TreeMap<>();
        } else {
            customKeys = this.e.getCustomKeys();
            if (customKeys != null && customKeys.size() > 1) {
                treeMap = new TreeMap(customKeys);
                SessionProtobufHelper.writeSessionEvent(codedOutputStream, j6, str, trimmedThrowableData, thread, stackTraceElementArr, threadArr, linkedList, 8, treeMap, this.f527m.getBytesForLog(), appProcessInfo, i6, appIdentifier, str2, batteryLevel, batteryVelocity, proximitySensorEnabled, totalRamInBytes, calculateUsedDiskSpaceInBytes);
                this.f527m.clearLog();
            }
        }
        treeMap = customKeys;
        SessionProtobufHelper.writeSessionEvent(codedOutputStream, j6, str, trimmedThrowableData, thread, stackTraceElementArr, threadArr, linkedList, 8, treeMap, this.f527m.getBytesForLog(), appProcessInfo, i6, appIdentifier, str2, batteryLevel, batteryVelocity, proximitySensorEnabled, totalRamInBytes, calculateUsedDiskSpaceInBytes);
        this.f527m.clearLog();
    }

    public final void r(String str, String str2, CodedOutputStreamWriteAction codedOutputStreamWriteAction) {
        Throwable th;
        ClsFileOutputStream clsFileOutputStream;
        CodedOutputStream codedOutputStream = null;
        try {
            clsFileOutputStream = new ClsFileOutputStream(h(), str + str2);
            try {
                CodedOutputStream newInstance = CodedOutputStream.newInstance(clsFileOutputStream);
                try {
                    codedOutputStreamWriteAction.writeTo(newInstance);
                    CommonUtils.flushOrLog(newInstance, "Failed to flush to session " + str2 + " file.");
                    CommonUtils.closeOrLog(clsFileOutputStream, "Failed to close session " + str2 + " file.");
                } catch (Throwable th2) {
                    th = th2;
                    codedOutputStream = newInstance;
                    CommonUtils.flushOrLog(codedOutputStream, "Failed to flush to session " + str2 + " file.");
                    CommonUtils.closeOrLog(clsFileOutputStream, "Failed to close session " + str2 + " file.");
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            clsFileOutputStream = null;
        }
    }
}
