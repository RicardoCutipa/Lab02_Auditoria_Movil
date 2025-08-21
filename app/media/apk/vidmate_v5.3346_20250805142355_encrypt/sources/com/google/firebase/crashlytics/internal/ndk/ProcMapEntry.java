package com.google.firebase.crashlytics.internal.ndk;
/* loaded from: classes.dex */
class ProcMapEntry {
    public final long address;
    public final String path;
    public final String perms;
    public final long size;

    public ProcMapEntry(long j6, long j7, String str, String str2) {
        this.address = j6;
        this.size = j7;
        this.perms = str;
        this.path = str2;
    }
}
