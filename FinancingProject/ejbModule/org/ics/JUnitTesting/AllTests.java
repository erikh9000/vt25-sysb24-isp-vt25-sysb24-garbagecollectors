package org.ics.JUnitTesting;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({ CustomerTest.class, FinanceAgreementTest.class, PaymentTest.class })
public class AllTests {

}
