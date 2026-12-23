/*
 * Added by trvny in 2026.
 * See NOTICE for upstream attribution and a summary of fork changes.
 */
package de.j4velin.wifiAutoOff;

/**
 * Non-exported receiver for the app's own timer intents. Only this subclass acts on the
 * "timer" and "changeWiFi" extras; the exported {@link Receiver} ignores them, so other
 * apps cannot toggle Wi-Fi with an explicit intent.
 */
public class InternalReceiver extends Receiver {
}
