package com.tencent.shadow.core.loader.blocs;

import android.content.pm.PackageInfo;
import android.content.pm.PackageParser;
import android.content.pm.PackageUserState;
import java.io.File;
import q4.d;
import r4.i;
/* compiled from: GetPackageInfoCompat.kt */
/* loaded from: classes.dex */
public final class GetPackageInfoCompatM {
    public static final GetPackageInfoCompatM INSTANCE = new GetPackageInfoCompatM();

    private GetPackageInfoCompatM() {
    }

    public final d<PackageInfo, PackageParser.Package> getPackageArchiveInfo(String str, int i6) {
        int i7;
        if ((i6 & 786432) == 0) {
            i7 = 786432 | i6;
        } else {
            i7 = i6;
        }
        try {
            PackageParser.Package parseMonolithicPackage = new PackageParser().parseMonolithicPackage(new File(str), i7);
            if ((i6 & 64) != 0) {
                PackageParser.collectCertificates(parseMonolithicPackage, false);
            }
            return new d<>(PackageParser.generatePackageInfo(parseMonolithicPackage, (int[]) null, i7, 0L, 0L, i.f4317a, new PackageUserState()), parseMonolithicPackage);
        } catch (PackageParser.PackageParserException unused) {
            return null;
        }
    }
}
