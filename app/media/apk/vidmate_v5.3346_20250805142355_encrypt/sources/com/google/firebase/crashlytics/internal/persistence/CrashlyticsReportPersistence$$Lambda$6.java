package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$6 implements FilenameFilter {

    /* renamed from: a  reason: collision with root package name */
    public static final CrashlyticsReportPersistence$$Lambda$6 f915a = new CrashlyticsReportPersistence$$Lambda$6();

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        Charset charset = CrashlyticsReportPersistence.f900g;
        return str.startsWith("event");
    }
}
