package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.FilenameFilter;
/* loaded from: classes.dex */
final /* synthetic */ class CrashlyticsController$$Lambda$1 implements FilenameFilter {

    /* renamed from: a  reason: collision with root package name */
    public static final CrashlyticsController$$Lambda$1 f540a = new CrashlyticsController$$Lambda$1();

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        FilenameFilter filenameFilter = CrashlyticsController.f515z;
        return str.startsWith(".ae");
    }
}
