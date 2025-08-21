package com.google.firebase.crashlytics.internal.ndk;

import java.util.regex.Pattern;
/* loaded from: classes.dex */
final class ProcMapEntryParser {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f890a = Pattern.compile("\\s*(\\p{XDigit}+)-\\s*(\\p{XDigit}+)\\s+(.{4})\\s+\\p{XDigit}+\\s+.+\\s+\\d+\\s+(.*)");

    public ProcMapEntryParser() {
        throw null;
    }
}
