package net.sf.rails.game.specific._18Chesapeake;

import net.sf.rails.game.GameManager;
import net.sf.rails.game.financial.StockRound;

public class StockRound_18Chesapeake extends StockRound {

    public StockRound_18Chesapeake(GameManager parent, String id) {
        super(parent, id);
    }

    /**
     * Sales to get under the certificate limit are part of the player's turn
     * (rule 10.1). The player may not buy shares of a company sold earlier in
     * the same stock round (rule 10.4), and ends the turn with Done.
     * <p>
     * The generic stock round starts a new turn once the player is under the
     * limit again, which forgets these sales. Ending the forced sale here, before
     * the generic code sees it, keeps them.
     */
    @Override
    public boolean setPossibleActions() {
        if (playerWasInForcedSell.value()
                && !isPlayerOverLimits(playerManager.getCurrentPlayer())) {
            playerWasInForcedSell.set(false);
        }
        return super.setPossibleActions();
    }
}
