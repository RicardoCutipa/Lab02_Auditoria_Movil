package io.intercom.android.nexus;

import androidx.annotation.Nullable;
import com.intercom.twig.Twig;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import o.di6;
import o.ee5;
import o.gk6;
import o.xy8;
import o.zy8;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class NexusSocket {
    private static final xy8 CLOSED_SOCKET = new xy8() { // from class: io.intercom.android.nexus.NexusSocket.4
        public void cancel() {
        }

        @Override // o.xy8
        public boolean close(int i, String str) {
            return false;
        }

        public long queueSize() {
            return 0L;
        }

        public di6 request() {
            throw new NullPointerException("ClosedSocket has no request");
        }

        @Override // o.xy8
        public boolean send(String str) {
            return false;
        }

        public boolean send(ByteString byteString) {
            return false;
        }
    };
    private static final String HEADER = "?X-Nexus-Version=android.1.3.0";
    private static final int MAX_RECONNECT_TIME_SECONDS = 900;
    private static final int N_TIMEOUT_DISCONNECT = 4001;
    private static final int OK_CLIENT_DISCONNECT = 4000;
    private final ee5 client;
    private final long connectionTimeoutSeconds;
    private final NexusListener listener;
    @Nullable
    private ScheduledFuture reconnectFuture;
    private final boolean shouldSendPresence;
    private final ScheduledExecutorService timeoutExecutor;
    @Nullable
    private ScheduledFuture timeoutFuture;
    private final NexusTopicProvider topicProvider;
    private final Twig twig;
    private final String url;
    private xy8 socket = CLOSED_SOCKET;
    private final Runnable timeoutRunnable = new Runnable() { // from class: io.intercom.android.nexus.NexusSocket.1
        @Override // java.lang.Runnable
        public void run() {
            NexusSocket.this.timedOut();
        }
    };
    private long lastReconnectAt = 0;
    private int reconnectAttempts = 0;
    private final zy8 webSocketListener = new zy8() { // from class: io.intercom.android.nexus.NexusSocket.3
        private void parseJsonString(String str) {
            if (!str.isEmpty() && !str.equals(" ") && !str.endsWith("|")) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String optString = jSONObject.optString("eventName");
                    if (!optString.isEmpty() && !optString.equals("ACK")) {
                        Twig twig = NexusSocket.this.twig;
                        twig.internal("onMessage TEXT: " + str);
                        NexusSocket.this.listener.notifyEvent(new NexusEvent(jSONObject));
                    }
                    Twig twig2 = NexusSocket.this.twig;
                    twig2.internal("onMessage ACK: " + str);
                } catch (JSONException e) {
                    Twig twig3 = NexusSocket.this.twig;
                    twig3.internal("onMessage: json parse exception for message: '" + str + " " + e);
                }
            }
        }

        @Override // o.zy8
        public void onClosed(xy8 xy8Var, int i, String str) {
            if (i != 4000) {
                NexusSocket.this.scheduleReconnect();
            } else {
                NexusSocket.this.shutdown();
            }
            Twig twig = NexusSocket.this.twig;
            twig.internal("onClose code: " + i + " reason: " + str);
        }

        @Override // o.zy8
        public void onClosing(xy8 xy8Var, int i, String str) {
            Twig twig = NexusSocket.this.twig;
            twig.internal("Server requested close:  " + i + " - '" + str + "'");
            xy8Var.close(i, str);
        }

        @Override // o.zy8
        public void onFailure(xy8 xy8Var, Throwable th, gk6 gk6Var) {
            if (NexusSocket.shouldReconnectFromFailure(gk6Var)) {
                NexusSocket.this.scheduleReconnect();
            } else {
                NexusSocket.this.shutdown();
            }
            Twig twig = NexusSocket.this.twig;
            twig.internal("onFailure: " + th.getMessage());
            NexusSocket.this.listener.onConnectFailed();
        }

        @Override // o.zy8
        public void onMessage(xy8 xy8Var, String str) {
            NexusSocket.this.resetTimeout();
            parseJsonString(str);
        }

        @Override // o.zy8
        public void onOpen(xy8 xy8Var, gk6 gk6Var) {
            Twig twig = NexusSocket.this.twig;
            twig.internal("onOpen: " + gk6Var.v());
            NexusSocket.this.socket = xy8Var;
            NexusSocket.this.resetTimeout();
            List<String> topics = NexusSocket.this.topicProvider.getTopics();
            if (!topics.isEmpty()) {
                NexusSocket.this.fire(NexusEvent.getSubscribeEvent(topics).toStringEncodedJsonObject());
            }
            if (NexusSocket.this.shouldSendPresence) {
                NexusSocket.this.fire(NexusEvent.getUserPresenceEvent().toStringEncodedJsonObject());
            }
            NexusSocket.this.listener.onConnect();
        }

        @Override // o.zy8
        public void onMessage(xy8 xy8Var, ByteString byteString) {
            Twig twig = NexusSocket.this.twig;
            twig.internal("Received bytes message " + byteString + ", resetting timeout");
            NexusSocket.this.resetTimeout();
        }
    };

    public NexusSocket(String str, int i, boolean z, Twig twig, ScheduledExecutorService scheduledExecutorService, ee5 ee5Var, NexusListener nexusListener, NexusTopicProvider nexusTopicProvider) {
        this.url = str;
        this.connectionTimeoutSeconds = i;
        this.shouldSendPresence = z;
        this.twig = twig;
        this.listener = nexusListener;
        this.topicProvider = nexusTopicProvider;
        this.client = ee5Var;
        this.timeoutExecutor = scheduledExecutorService;
    }

    public static long calculateReconnectTimerInSeconds(int i) {
        int min = (int) Math.min(Math.pow(2.0d, i), 900.0d);
        return min + new Random().nextInt(min + 1);
    }

    private void modifyReconnectAttempts() {
        if (System.currentTimeMillis() - this.lastReconnectAt > TimeUnit.SECONDS.toMillis(900L) * 2) {
            this.twig.d("resetting reconnection attempts", new Object[0]);
            this.reconnectAttempts = 1;
        } else {
            this.twig.d("incrementing reconnection attempts", new Object[0]);
            this.reconnectAttempts++;
        }
        this.lastReconnectAt = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetTimeout() {
        ScheduledFuture scheduledFuture = this.timeoutFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.timeoutFuture = this.timeoutExecutor.schedule(this.timeoutRunnable, this.connectionTimeoutSeconds, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleReconnect() {
        if (this.reconnectFuture != null) {
            return;
        }
        modifyReconnectAttempts();
        long calculateReconnectTimerInSeconds = calculateReconnectTimerInSeconds(this.reconnectAttempts);
        Twig twig = this.twig;
        twig.internal("Scheduling reconnect in: " + calculateReconnectTimerInSeconds + " for attempt: " + this.reconnectAttempts);
        this.reconnectFuture = this.timeoutExecutor.schedule(new Runnable() { // from class: io.intercom.android.nexus.NexusSocket.2
            @Override // java.lang.Runnable
            public void run() {
                NexusSocket.this.connect();
                NexusSocket.this.reconnectFuture = null;
            }
        }, calculateReconnectTimerInSeconds, TimeUnit.SECONDS);
    }

    public static boolean shouldReconnectFromFailure(@Nullable gk6 gk6Var) {
        if (gk6Var == null) {
            return true;
        }
        int f = gk6Var.f();
        if (f >= 500 && f <= 599) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shutdown() {
        this.socket = CLOSED_SOCKET;
        ScheduledFuture scheduledFuture = this.timeoutFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.listener.onShutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void timedOut() {
        if (this.socket == CLOSED_SOCKET) {
            scheduleReconnect();
        } else {
            disconnect(N_TIMEOUT_DISCONNECT, "Socket timed out");
        }
        this.listener.onConnectFailed();
    }

    public void connect() {
        this.twig.d("connecting to a socket...", new Object[0]);
        di6.a aVar = new di6.a();
        this.client.z(aVar.s(this.url + HEADER).b(), this.webSocketListener);
        this.timeoutFuture = this.timeoutExecutor.schedule(this.timeoutRunnable, this.connectionTimeoutSeconds, TimeUnit.SECONDS);
    }

    public void disconnect() {
        disconnect(4000, "Disconnect called by client");
    }

    public void fire(String str) {
        if (str.isEmpty()) {
            return;
        }
        try {
            Twig twig = this.twig;
            twig.internal("firing: " + str);
            this.socket.send(str);
        } catch (IllegalStateException e) {
            Twig twig2 = this.twig;
            twig2.internal("Error when firing '" + str + "': " + e);
        }
    }

    public boolean isConnected() {
        if (this.socket != CLOSED_SOCKET) {
            return true;
        }
        return false;
    }

    private void disconnect(int i, String str) {
        if (this.socket.close(i, str)) {
            return;
        }
        this.twig.internal("Could not close socket while disconnecting, it may be already closed");
    }
}
