package io.intercom.android.nexus;

import android.util.LruCache;
import androidx.annotation.NonNull;
import com.intercom.twig.Twig;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes5.dex */
class NexusEventPropagator implements NexusListener {
    private final LruCache<String, Boolean> cache = new LruCache<>(100);
    private final List<NexusListener> listeners = new CopyOnWriteArrayList();
    private final Twig twig;

    public NexusEventPropagator(Twig twig) {
        this.twig = twig;
    }

    public void addListener(@NonNull NexusListener nexusListener) {
        this.listeners.add(nexusListener);
    }

    public void cacheEvent(NexusEvent nexusEvent) {
        this.cache.put(nexusEvent.getGuid(), Boolean.TRUE);
    }

    @Override // io.intercom.android.nexus.NexusListener
    public void notifyEvent(@NonNull NexusEvent nexusEvent) {
        if (nexusEvent.getEventType() != NexusEventType.UNKNOWN) {
            synchronized (this.cache) {
                try {
                    if (this.cache.get(nexusEvent.getGuid()) == null) {
                        this.cache.put(nexusEvent.getGuid(), Boolean.TRUE);
                        Twig twig = this.twig;
                        twig.internal("notifying listeners of event: " + nexusEvent.getEventType());
                        for (NexusListener nexusListener : this.listeners) {
                            nexusListener.notifyEvent(nexusEvent);
                        }
                    } else {
                        Twig twig2 = this.twig;
                        twig2.internal("dropping event, already in cache: " + nexusEvent.toStringEncodedJsonObject());
                    }
                } finally {
                }
            }
        }
    }

    @Override // io.intercom.android.nexus.NexusListener
    public void onConnect() {
        this.twig.d("notifying listeners that a connection opened", new Object[0]);
        for (NexusListener nexusListener : this.listeners) {
            nexusListener.onConnect();
        }
    }

    @Override // io.intercom.android.nexus.NexusListener
    public void onConnectFailed() {
        this.twig.d("notifying listeners that a connection failed to open", new Object[0]);
        for (NexusListener nexusListener : this.listeners) {
            nexusListener.onConnectFailed();
        }
    }

    @Override // io.intercom.android.nexus.NexusListener
    public void onShutdown() {
        this.twig.d("notifying listeners that a connection has shutdown", new Object[0]);
        for (NexusListener nexusListener : this.listeners) {
            nexusListener.onShutdown();
        }
    }

    public void removeListener(@NonNull NexusListener nexusListener) {
        this.listeners.remove(nexusListener);
    }
}
