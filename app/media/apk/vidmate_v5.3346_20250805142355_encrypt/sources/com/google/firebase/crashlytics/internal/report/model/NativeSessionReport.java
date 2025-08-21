package com.google.firebase.crashlytics.internal.report.model;

import c.b;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.report.model.Report;
import java.io.File;
import java.util.Map;
/* loaded from: classes.dex */
public class NativeSessionReport implements Report {

    /* renamed from: a  reason: collision with root package name */
    public final File f947a;

    public NativeSessionReport(File file) {
        this.f947a = file;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public Map<String, String> getCustomHeaders() {
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public File getFile() {
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public String getFileName() {
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public File[] getFiles() {
        return this.f947a.listFiles();
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public String getIdentifier() {
        return this.f947a.getName();
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public Report.Type getType() {
        return Report.Type.NATIVE;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public void remove() {
        File[] files;
        for (File file : getFiles()) {
            Logger logger = Logger.getLogger();
            StringBuilder c6 = b.c("Removing native report file at ");
            c6.append(file.getPath());
            logger.d(c6.toString());
            file.delete();
        }
        Logger logger2 = Logger.getLogger();
        StringBuilder c7 = b.c("Removing native report directory at ");
        c7.append(this.f947a);
        logger2.d(c7.toString());
        this.f947a.delete();
    }
}
