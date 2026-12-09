package org.leavesmc.leaves.bot.agent.actions;

import org.jetbrains.annotations.NotNull;
import org.leavesmc.leaves.bot.ServerBot;
import org.leavesmc.leaves.entity.bot.actions.CraftBotAction;
import org.leavesmc.leaves.entity.bot.actions.CraftSwimAction;
import org.leavesmc.leaves.event.bot.BotActionStopEvent;

public class ServerSwimAction extends AbstractStateBotAction<ServerSwimAction> {

    public ServerSwimAction() {
        super("swim");
    }

    @Override
    public boolean doTick(@NotNull ServerBot bot) {
        bot.setJumping(bot.isInWater());
        return true;
    }

    @Override
    public void stop(@NotNull ServerBot bot, BotActionStopEvent.Reason reason) {
        super.stop(bot, reason);
        bot.setJumping(false);
    }

    @Override
    public CraftBotAction<?, ServerSwimAction> asCraft() {
        return new CraftSwimAction(this);
    }
}
