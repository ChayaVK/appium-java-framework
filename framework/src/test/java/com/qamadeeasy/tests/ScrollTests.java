package com.qamadeeasy.tests;

import com.qamadeeasy.pages.LongListPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ScrollTests extends BaseTest {

    @Test(
        groups = { "regression" },
        description = "Swipe until the last row of a long list is visible"
    )
    public void scrollToEndBySwiping() {
        LongListPage list = loginAsQaUser().openMenu().openLongList();
        Assert.assertTrue(list.isOpen());
        Assert.assertEquals(list.endOfListMessage(), "You reached the end of the list");
    }

    @Test(
        groups = { "regression" },
        description = "Scroll to a row with the platform's own scroll command"
    )
    public void scrollToItemNatively() {
        LongListPage list = loginAsQaUser().openMenu().openLongList();
        Assert.assertEquals(list.scrollToItemNatively(40), "Item 40");
    }
}
