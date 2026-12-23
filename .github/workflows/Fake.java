package pl.mirage;

import net.minecraft.client.MinecraftClient;

/** Zmiany tylko na Twoim ekranie. Serwer i inni gracze widzą prawdziwe dane. */
public final class Fake {
    public static String fps = "", nick = "";
    public static final String[] from = {"", "", "", ""};
    public static final String[] to = {"", "", "", ""};

    public static int fps() {
        try {
            return Integer.parseInt(fps.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static String apply(String text) {
        MinecraftClient mc = MinecraftClient.getInstance();
        // W oknie ustawień pokazujemy to, co naprawdę wpisano.
        if (mc == null || mc.currentScreen instanceof FakeScreen) return text;
        if (!nick.isEmpty() && mc.getSession() != null) {
            text = text.replace(mc.getSession().getUsername(), nick);
        }
        for (int i = 0; i < from.length; i++) {
            if (!from[i].isEmpty()) text = text.replace(from[i], to[i]);
        }
        return text;
    }
}
