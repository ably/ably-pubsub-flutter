package io.ably.flutter.plugin;

import androidx.annotation.NonNull;

import java.util.Map;

public class AblyFlutterMessage<T> {
    final Long handle;
    final T message;

    AblyFlutterMessage(final T message, final Long handle) {
        if (null == message) {
            throw new NullPointerException("message cannot be null.");
        }
        this.handle = handle;
        this.message = message;
    }

    Object getMessageValue(String key) {
        return ((Map<?, ?>) message).get(key);
    }

    @NonNull
    @Override
    public String toString() {
        return "{message=" + (message.toString()) + ", handle=" + (handle == null ? "" : handle.toString()) + "}";
    }

}
