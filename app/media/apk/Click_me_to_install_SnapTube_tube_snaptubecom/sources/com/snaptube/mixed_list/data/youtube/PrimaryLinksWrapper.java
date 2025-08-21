package com.snaptube.mixed_list.data.youtube;

import com.snaptube.dataadapter.model.NavigationEndpoint;
import java.io.Serializable;
import java.util.List;
/* loaded from: classes3.dex */
public class PrimaryLinksWrapper implements Serializable {
    private List<NavigationEndpoint> primaryLinks;

    public PrimaryLinksWrapper(List<NavigationEndpoint> list) {
        this.primaryLinks = list;
    }

    public List<NavigationEndpoint> getPrimaryLinks() {
        return this.primaryLinks;
    }
}
