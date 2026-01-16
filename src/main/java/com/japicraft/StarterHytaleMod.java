package com.japicraft;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

import com.japicraft.command.ExampleCommand;
import com.japicraft.listener.WelcomePlayerListener;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class StarterHytaleMod extends JavaPlugin {
    private final HytaleLogger logger = HytaleLogger.getLogger();
    public StarterHytaleMod(@NonNullDecl JavaPluginInit init) {
        super(init);
    }
    @Override
    public void setup() {
        logger.atInfo().log("Hello World!");
        this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, WelcomePlayerListener::onPlayerReady);
        this.getCommandRegistry().registerCommand(new ExampleCommand());
    }
}
