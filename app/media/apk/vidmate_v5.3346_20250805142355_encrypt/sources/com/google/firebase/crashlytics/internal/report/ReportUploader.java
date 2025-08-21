package com.google.firebase.crashlytics.internal.report;

import c.b;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.BackgroundPriorityRunnable;
import com.google.firebase.crashlytics.internal.common.DataTransportState;
import com.google.firebase.crashlytics.internal.report.model.Report;
import com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class ReportUploader {

    /* renamed from: h  reason: collision with root package name */
    public static final short[] f936h = {10, 20, 30, 60, 120, 300};

    /* renamed from: a  reason: collision with root package name */
    public final CreateReportSpiCall f937a;

    /* renamed from: b  reason: collision with root package name */
    public final String f938b;

    /* renamed from: c  reason: collision with root package name */
    public final String f939c;

    /* renamed from: d  reason: collision with root package name */
    public final DataTransportState f940d;
    public final ReportManager e;

    /* renamed from: f  reason: collision with root package name */
    public final HandlingExceptionCheck f941f;

    /* renamed from: g  reason: collision with root package name */
    public Thread f942g;

    /* loaded from: classes.dex */
    public interface HandlingExceptionCheck {
        boolean isHandlingException();
    }

    /* loaded from: classes.dex */
    public interface Provider {
        ReportUploader createReportUploader(AppSettingsData appSettingsData);
    }

    /* loaded from: classes.dex */
    public interface ReportFilesProvider {
        File[] getCompleteSessionFiles();

        File[] getNativeReportFiles();
    }

    /* loaded from: classes.dex */
    public class Worker extends BackgroundPriorityRunnable {

        /* renamed from: a  reason: collision with root package name */
        public final List<Report> f943a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f944b;

        /* renamed from: c  reason: collision with root package name */
        public final float f945c;

        public Worker(List<Report> list, boolean z5, float f6) {
            this.f943a = list;
            this.f944b = z5;
            this.f945c = f6;
        }

        public final void a(List<Report> list, boolean z5) {
            float f6;
            Logger logger = Logger.getLogger();
            StringBuilder c6 = b.c("Starting report processing in ");
            c6.append(this.f945c);
            c6.append(" second(s)...");
            logger.d(c6.toString());
            if (this.f945c > 0.0f) {
                try {
                    Thread.sleep(f6 * 1000.0f);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (ReportUploader.this.f941f.isHandlingException()) {
                return;
            }
            int i6 = 0;
            while (list.size() > 0 && !ReportUploader.this.f941f.isHandlingException()) {
                Logger logger2 = Logger.getLogger();
                StringBuilder c7 = b.c("Attempting to send ");
                c7.append(list.size());
                c7.append(" report(s)");
                logger2.d(c7.toString());
                ArrayList arrayList = new ArrayList();
                for (Report report : list) {
                    if (!ReportUploader.this.uploadReport(report, z5)) {
                        arrayList.add(report);
                    }
                }
                if (arrayList.size() > 0) {
                    int i7 = i6 + 1;
                    long j6 = ReportUploader.f936h[Math.min(i6, 5)];
                    Logger.getLogger().d("Report submission: scheduling delayed retry in " + j6 + " seconds");
                    try {
                        Thread.sleep(j6 * 1000);
                        i6 = i7;
                    } catch (InterruptedException unused2) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                list = arrayList;
            }
        }

        @Override // com.google.firebase.crashlytics.internal.common.BackgroundPriorityRunnable
        public void onRun() {
            try {
                a(this.f943a, this.f944b);
            } catch (Exception e) {
                Logger.getLogger().e("An unexpected error occurred while attempting to upload crash reports.", e);
            }
            ReportUploader.this.f942g = null;
        }
    }

    public ReportUploader(String str, String str2, DataTransportState dataTransportState, ReportManager reportManager, CreateReportSpiCall createReportSpiCall, HandlingExceptionCheck handlingExceptionCheck) {
        if (createReportSpiCall != null) {
            this.f937a = createReportSpiCall;
            this.f938b = str;
            this.f939c = str2;
            this.f940d = dataTransportState;
            this.e = reportManager;
            this.f941f = handlingExceptionCheck;
            return;
        }
        throw new IllegalArgumentException("createReportCall must not be null.");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0060 A[Catch: Exception -> 0x0067, TRY_LEAVE, TryCatch #0 {Exception -> 0x0067, blocks: (B:3:0x0001, B:5:0x0011, B:18:0x0060, B:6:0x001b, B:8:0x001f, B:10:0x0027, B:12:0x0032, B:16:0x004d), top: B:23:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean uploadReport(com.google.firebase.crashlytics.internal.report.model.Report r6, boolean r7) {
        /*
            r5 = this;
            r0 = 0
            com.google.firebase.crashlytics.internal.report.model.CreateReportRequest r1 = new com.google.firebase.crashlytics.internal.report.model.CreateReportRequest     // Catch: java.lang.Exception -> L67
            java.lang.String r2 = r5.f938b     // Catch: java.lang.Exception -> L67
            java.lang.String r3 = r5.f939c     // Catch: java.lang.Exception -> L67
            r1.<init>(r2, r3, r6)     // Catch: java.lang.Exception -> L67
            com.google.firebase.crashlytics.internal.common.DataTransportState r2 = r5.f940d     // Catch: java.lang.Exception -> L67
            com.google.firebase.crashlytics.internal.common.DataTransportState r3 = com.google.firebase.crashlytics.internal.common.DataTransportState.ALL     // Catch: java.lang.Exception -> L67
            r4 = 1
            if (r2 != r3) goto L1b
            com.google.firebase.crashlytics.internal.Logger r7 = com.google.firebase.crashlytics.internal.Logger.getLogger()     // Catch: java.lang.Exception -> L67
            java.lang.String r1 = "Send to Reports Endpoint disabled. Removing Reports Endpoint report."
            r7.d(r1)     // Catch: java.lang.Exception -> L67
            goto L30
        L1b:
            com.google.firebase.crashlytics.internal.common.DataTransportState r3 = com.google.firebase.crashlytics.internal.common.DataTransportState.JAVA_ONLY     // Catch: java.lang.Exception -> L67
            if (r2 != r3) goto L32
            com.google.firebase.crashlytics.internal.report.model.Report$Type r2 = r6.getType()     // Catch: java.lang.Exception -> L67
            com.google.firebase.crashlytics.internal.report.model.Report$Type r3 = com.google.firebase.crashlytics.internal.report.model.Report.Type.JAVA     // Catch: java.lang.Exception -> L67
            if (r2 != r3) goto L32
            com.google.firebase.crashlytics.internal.Logger r7 = com.google.firebase.crashlytics.internal.Logger.getLogger()     // Catch: java.lang.Exception -> L67
            java.lang.String r1 = "Send to Reports Endpoint for non-native reports disabled. Removing Reports Uploader report."
            r7.d(r1)     // Catch: java.lang.Exception -> L67
        L30:
            r7 = 1
            goto L5e
        L32:
            com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall r2 = r5.f937a     // Catch: java.lang.Exception -> L67
            boolean r7 = r2.invoke(r1, r7)     // Catch: java.lang.Exception -> L67
            com.google.firebase.crashlytics.internal.Logger r1 = com.google.firebase.crashlytics.internal.Logger.getLogger()     // Catch: java.lang.Exception -> L67
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L67
            r2.<init>()     // Catch: java.lang.Exception -> L67
            java.lang.String r3 = "Crashlytics Reports Endpoint upload "
            r2.append(r3)     // Catch: java.lang.Exception -> L67
            if (r7 == 0) goto L4b
            java.lang.String r3 = "complete: "
            goto L4d
        L4b:
            java.lang.String r3 = "FAILED: "
        L4d:
            r2.append(r3)     // Catch: java.lang.Exception -> L67
            java.lang.String r3 = r6.getIdentifier()     // Catch: java.lang.Exception -> L67
            r2.append(r3)     // Catch: java.lang.Exception -> L67
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L67
            r1.i(r2)     // Catch: java.lang.Exception -> L67
        L5e:
            if (r7 == 0) goto L80
            com.google.firebase.crashlytics.internal.report.ReportManager r7 = r5.e     // Catch: java.lang.Exception -> L67
            r7.deleteReport(r6)     // Catch: java.lang.Exception -> L67
            r0 = 1
            goto L80
        L67:
            r7 = move-exception
            com.google.firebase.crashlytics.internal.Logger r1 = com.google.firebase.crashlytics.internal.Logger.getLogger()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Error occurred sending report "
            r2.append(r3)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r1.e(r6, r7)
        L80:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.report.ReportUploader.uploadReport(com.google.firebase.crashlytics.internal.report.model.Report, boolean):boolean");
    }

    public synchronized void uploadReportsAsync(List<Report> list, boolean z5, float f6) {
        if (this.f942g != null) {
            Logger.getLogger().d("Report upload has already been started.");
            return;
        }
        Thread thread = new Thread(new Worker(list, z5, f6), "Crashlytics Report Uploader");
        this.f942g = thread;
        thread.start();
    }
}
