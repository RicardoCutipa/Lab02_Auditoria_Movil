package com.intercom.commons.utilities;

import java.util.Collection;
/* loaded from: classes2.dex */
public class CollectionUtils {
    public static int capacityFor(Collection<?> collection) {
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }
}
