package net.sf.rails.game.specific._18Chesapeake;

import net.sf.rails.game.GameManager;
import net.sf.rails.game.PublicCompany;
import net.sf.rails.game.financial.ShareSellingRound;

public class ShareSellingRound_18Chesapeake extends ShareSellingRound {

    public ShareSellingRound_18Chesapeake(GameManager parent, String id) {
        super(parent, id);
    }

    /** As in the stock round: each sale is paid at the current share price (rule 10.2). */
    @Override
    protected int getCurrentSellPrice(PublicCompany company) {
        return company.getCurrentSpace().getPrice() / company.getShareUnitsForSharePrice();
    }
}
