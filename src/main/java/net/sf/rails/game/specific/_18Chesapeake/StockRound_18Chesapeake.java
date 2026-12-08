package net.sf.rails.game.specific._18Chesapeake;

import net.sf.rails.game.GameManager;
import net.sf.rails.game.PublicCompany;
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

    /**
     * Rule 10.2: each sale is paid at the current share price, so a later sale
     * of the same company in the same turn gets the lower price ("each sale
     * depresses the stock price"). The generic stock round pays the price
     * before the turn's first sale.
     */
    @Override
    protected int getCurrentSellPrice(PublicCompany company) {
        return company.getCurrentSpace().getPrice() / company.getShareUnitsForSharePrice();
    }
}
