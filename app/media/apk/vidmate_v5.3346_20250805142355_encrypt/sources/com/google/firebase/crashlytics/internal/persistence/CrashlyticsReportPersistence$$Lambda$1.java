package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$1 implements FilenameFilter {

    /* renamed from: a  reason: collision with root package name */
    public final String f910a;

    public CrashlyticsReportPersistence$$Lambda$1(String str) {
        this.f910a = str;
    }

    public static FilenameFilter lambdaFactory$(String str) {
        return new CrashlyticsReportPersistence$$Lambda$1(str);
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        String str2 = this.f910a;
        Charset charset = CrashlyticsReportPersistence.f900g;
        return str.startsWith(str2);
    }
}
