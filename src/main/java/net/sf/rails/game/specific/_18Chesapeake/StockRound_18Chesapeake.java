package net.sf.rails.game.specific._18Chesapeake;

import net.sf.rails.game.GameManager;
import net.sf.rails.game.PublicCompany;
import net.sf.rails.game.financial.StockRound;

public class StockRound_18Chesapeake extends StockRound {

    public StockRound_18Chesapeake(GameManager parent, String id) {
        super(parent, id);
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
