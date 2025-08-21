package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.nio.charset.Charset;
import java.util.Comparator;
/* loaded from: classes.dex */
final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$5 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public static final CrashlyticsReportPersistence$$Lambda$5 f914a = new CrashlyticsReportPersistence$$Lambda$5();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Charset charset = CrashlyticsReportPersistence.f900g;
        return ((File) obj2).getName().compareTo(((File) obj).getName());
    }
}
