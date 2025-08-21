package c2;

import com.google.firebase.crashlytics.internal.NativeSessionFileProvider;
import java.io.File;
/* compiled from: SessionFilesProvider.java */
/* loaded from: classes.dex */
public final class e implements NativeSessionFileProvider {

    /* renamed from: a  reason: collision with root package name */
    public final d f392a;

    public e(d dVar) {
        this.f392a = dVar;
    }

    @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
    public final File getAppFile() {
        return this.f392a.e;
    }

    @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
    public final File getBinaryImagesFile() {
        return this.f392a.f381b;
    }

    @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
    public final File getDeviceFile() {
        return this.f392a.f384f;
    }

    @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
    public final File getMetadataFile() {
        return this.f392a.f382c;
    }

    @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
    public final File getMinidumpFile() {
        return this.f392a.f380a;
    }

    @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
    public final File getOsFile() {
        return this.f392a.f385g;
    }

    @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
    public final File getSessionFile() {
        return this.f392a.f383d;
    }
}
