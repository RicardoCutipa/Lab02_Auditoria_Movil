package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$3 implements FilenameFilter {

    /* renamed from: a  reason: collision with root package name */
    public static final CrashlyticsReportPersistence$$Lambda$3 f912a = new CrashlyticsReportPersistence$$Lambda$3();

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        Charset charset = CrashlyticsReportPersistence.f900g;
        if (str.startsWith("event") && !str.endsWith("_")) {
            return true;
        }
        return false;
    }
}
