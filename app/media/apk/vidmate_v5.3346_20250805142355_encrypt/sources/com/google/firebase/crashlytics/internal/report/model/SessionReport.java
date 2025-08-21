package com.google.firebase.crashlytics.internal.report.model;

import c.b;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.report.model.Report;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class SessionReport implements Report {

    /* renamed from: a  reason: collision with root package name */
    public final File f949a;

    /* renamed from: b  reason: collision with root package name */
    public final File[] f950b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f951c;

    public SessionReport(File file) {
        this(file, Collections.emptyMap());
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public Map<String, String> getCustomHeaders() {
        return Collections.unmodifiableMap(this.f951c);
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public File getFile() {
        return this.f949a;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public String getFileName() {
        return getFile().getName();
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public File[] getFiles() {
        return this.f950b;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public String getIdentifier() {
        String fileName = getFileName();
        return fileName.substring(0, fileName.lastIndexOf(46));
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public Report.Type getType() {
        return Report.Type.JAVA;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public void remove() {
        Logger logger = Logger.getLogger();
        StringBuilder c6 = b.c("Removing report at ");
        c6.append(this.f949a.getPath());
        logger.d(c6.toString());
        this.f949a.delete();
    }

    public SessionReport(File file, Map<String, String> map) {
        this.f949a = file;
        this.f950b = new File[]{file};
        this.f951c = new HashMap(map);
    }
}
