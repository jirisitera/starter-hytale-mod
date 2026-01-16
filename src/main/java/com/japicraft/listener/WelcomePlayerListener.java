package com.japicraft.listener;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.util.EventTitleUtil;

public class WelcomePlayerListener {
    public static void onPlayerReady(PlayerReadyEvent event) {
        Player player = event.getPlayer();
        player.sendMessage(Message.raw("Hello, %s!".formatted(player.getDisplayName())));
        World world = player.getWorld();
        if (world == null) {
            return;
        }
        world.execute(() -> EventTitleUtil.showEventTitleToPlayer(
            player.getPlayerRef(), Message.raw("to your new server!"), Message.raw("Welcome new player"), true
        ));
    }
}
