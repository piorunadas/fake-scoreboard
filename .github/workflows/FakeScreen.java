package pl.mirage;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import java.util.function.Consumer;

public class FakeScreen extends Screen {
    public FakeScreen() { super(Text.literal("Mirage")); }

    @Override
    protected void init() {
        int left = width / 2 - 130, top = height / 2 - 80;
        field(left + 90, top, 170, Fake.fps, v -> Fake.fps = v);
        field(left + 90, top + 24, 170, Fake.nick, v -> Fake.nick = v);
        for (int i = 0; i < Fake.from.length; i++) {
            int n = i, y = top + 62 + i * 24;
            field(left, y, 125, Fake.from[i], v -> Fake.from[n] = v);
            field(left + 135, y, 125, Fake.to[i], v -> Fake.to[n] = v);
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Gotowe"), b -> close())
                .dimensions(width / 2 - 50, top + 162, 100, 20).build());
    }

    private void field(int x, int y, int w, String value, Consumer<String> save) {
        TextFieldWidget f = new TextFieldWidget(textRenderer, x, y, w, 18, Text.literal(""));
        f.setMaxLength(32);
        f.setText(value);
        f.setChangedListener(save);
        addDrawableChild(f);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int left = width / 2 - 130, top = height / 2 - 80;
        ctx.fill(left - 10, top - 22, left + 270, top + 188, 0xE0101018);
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, top - 15, 0xFFB388FF);
        ctx.drawTextWithShadow(textRenderer, "Fake FPS", left, top + 5, 0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer, "Fake nick", left, top + 29, 0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer, "Widzisz teraz", left, top + 50, 0xFFAAAAAA);
        ctx.drawTextWithShadow(textRenderer, "Pokaż zamiast", left + 135, top + 50, 0xFFAAAAAA);
    }

    @Override
    public boolean shouldPause() { return false; }
}
