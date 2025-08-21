package com.intercom.commons.utilities;
/* loaded from: classes2.dex */
public interface TimeProvider {
    public static final TimeProvider SYSTEM = new TimeProvider() { // from class: com.intercom.commons.utilities.TimeProvider.1
        @Override // com.intercom.commons.utilities.TimeProvider
        public long currentTimeMillis() {
            return System.currentTimeMillis();
        }
    };

    long currentTimeMillis();
}
