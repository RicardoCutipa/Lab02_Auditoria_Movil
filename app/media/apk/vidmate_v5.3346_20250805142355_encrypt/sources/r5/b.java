package r5;

import java.io.File;
import java.io.FileFilter;
/* compiled from: FileUtils.java */
/* loaded from: classes.dex */
public final class b implements FileFilter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ File f4318a;

    public b(File file) {
        this.f4318a = file;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return file.equals(this.f4318a);
    }
}
