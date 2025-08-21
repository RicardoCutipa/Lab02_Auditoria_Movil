package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.io.FileFilter;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$2 implements FileFilter {

    /* renamed from: a  reason: collision with root package name */
    public final String f911a;

    public CrashlyticsReportPersistence$$Lambda$2(String str) {
        this.f911a = str;
    }

    public static FileFilter lambdaFactory$(String str) {
        return new CrashlyticsReportPersistence$$Lambda$2(str);
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        String str = this.f911a;
        Charset charset = CrashlyticsReportPersistence.f900g;
        if (file.isDirectory() && !file.getName().equals(str)) {
            return true;
        }
        return false;
    }
}
