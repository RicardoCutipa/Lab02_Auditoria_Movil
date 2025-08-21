package com.snaptube.premium.search.plugin;

import java.io.Serializable;
/* loaded from: classes4.dex */
public class YouTubeProtocol$SearchResponse implements Serializable {
    public Content content;
    public String result;

    /* loaded from: classes4.dex */
    public class Content implements Serializable {
        public YouTubeProtocol$SearchResults continuation_contents;
        public YouTubeProtocol$SearchResults search_results;
        public String search_type;

        public Content() {
        }
    }
}
