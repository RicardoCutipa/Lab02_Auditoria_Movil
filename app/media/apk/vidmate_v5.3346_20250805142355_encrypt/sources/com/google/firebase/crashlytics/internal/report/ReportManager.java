package com.google.firebase.crashlytics.internal.report;

import c.b;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.report.ReportUploader;
import com.google.firebase.crashlytics.internal.report.model.NativeSessionReport;
import com.google.firebase.crashlytics.internal.report.model.Report;
import com.google.firebase.crashlytics.internal.report.model.SessionReport;
import java.io.File;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes.dex */
public class ReportManager {

    /* renamed from: a  reason: collision with root package name */
    public final ReportUploader.ReportFilesProvider f935a;

    public ReportManager(ReportUploader.ReportFilesProvider reportFilesProvider) {
        this.f935a = reportFilesProvider;
    }

    public boolean areReportsAvailable() {
        File[] completeSessionFiles = this.f935a.getCompleteSessionFiles();
        File[] nativeReportFiles = this.f935a.getNativeReportFiles();
        if (completeSessionFiles != null && completeSessionFiles.length > 0) {
            return true;
        }
        if (nativeReportFiles != null && nativeReportFiles.length > 0) {
            return true;
        }
        return false;
    }

    public void deleteReport(Report report) {
        report.remove();
    }

    public void deleteReports(List<Report> list) {
        for (Report report : list) {
            deleteReport(report);
        }
    }

    public List<Report> findReports() {
        Logger.getLogger().d("Checking for crash reports...");
        File[] completeSessionFiles = this.f935a.getCompleteSessionFiles();
        File[] nativeReportFiles = this.f935a.getNativeReportFiles();
        LinkedList linkedList = new LinkedList();
        if (completeSessionFiles != null) {
            for (File file : completeSessionFiles) {
                Logger logger = Logger.getLogger();
                StringBuilder c6 = b.c("Found crash report ");
                c6.append(file.getPath());
                logger.d(c6.toString());
                linkedList.add(new SessionReport(file));
            }
        }
        if (nativeReportFiles != null) {
            for (File file2 : nativeReportFiles) {
                linkedList.add(new NativeSessionReport(file2));
            }
        }
        if (linkedList.isEmpty()) {
            Logger.getLogger().d("No reports found.");
        }
        return linkedList;
    }
}
