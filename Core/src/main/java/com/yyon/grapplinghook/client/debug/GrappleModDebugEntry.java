package com.yyon.grapplinghook.client.debug;

import com.yyon.grapplinghook.client.GrappleModClient;
import com.yyon.grapplinghook.client.physics.ClientPhysicsControllerTracker;
import com.yyon.grapplinghook.client.physics.controller.GrapplingHookPhysicsController;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jspecify.annotations.Nullable;

/**
 * F3 debug lines for the client physics controller. Replaces the old
 * DebugScreenOverlay#getGameInformation mixin; toggle it from the debug options screen.
 */
@Environment(EnvType.CLIENT)
public class GrappleModDebugEntry implements DebugScreenEntry {

    private static final DebugGroup GROUP = DebugGroup.Builder.titled("GrappleMod").build();

    @Override
    public void display(DebugScreenDisplayer displayer, @Nullable Level level, @Nullable LevelChunk clientChunk, @Nullable LevelChunk serverChunk) {
        Player player = Minecraft.getInstance().player;
        int playerId = player != null
                ? player.getId()
                : -1;

        ClientPhysicsControllerTracker physManager = GrappleModClient.get().getClientControllerManager();
        int controllerCount = physManager.controllers.size();
        GrapplingHookPhysicsController ctx = physManager.controllers.get(playerId);

        if(ctx == null) {
            displayer.addToGroup(GROUP, "Controllers: c=%s".formatted(controllerCount));
            return;
        }

        String controllerID = ctx.getType().toString();
        String inactiveNotice = ctx.isControllerActive()
                ? ""
                : " (inactive)";

        displayer.addToGroup(GROUP, "Controller: c=%s, t=%s%s".formatted(controllerCount, controllerID, inactiveNotice));
        displayer.addToGroup(GROUP, "Duplicates: %s".formatted(ctx.getDuplicates()));
        displayer.addToGroup(GROUP, "Motion: %s".formatted(ctx.getCopyOfMotion()));
    }
}
