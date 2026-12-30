// Modified for Fabric 1.20.1 by JustHari01, 2026-12-31.
package io.github.thevoidblock.idontwannascrollagain.mixin;

import net.minecraft.client.gui.screen.Screen;
import io.github.thevoidblock.idontwannascrollagain.ScrollRestore;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiplayerScreen.class)
public abstract class MultiplayerScreenMixin extends Screen {

    @Shadow public abstract net.minecraft.client.option.ServerList getServerList();
    @Shadow protected MultiplayerServerListWidget serverListWidget;

    protected MultiplayerScreenMixin(Text title) {
        super(title);
    }

    @Inject(method="refresh", at=@At("TAIL"))
    private void scrollAgain$restore(CallbackInfo ci) {
        if (client == null || client.currentScreen == this || !(client.currentScreen instanceof MultiplayerScreen screen) || !(screen instanceof MultiplayerScreenAccessor target)) return;
        ScrollRestore.apply(serverListWidget, target.getServerListWidget(), getServerList(), screen.getServerList());
    }
}
