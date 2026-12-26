// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import static com.ukrainetechlabs.betfair.engine.exchange.ng.types.EngineJson.read;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.ukrainetechlabs.betfair.engine.exchange.ng.BetfairAPINGClient;
import com.ukrainetechlabs.betfair.engine.exchange.ng.ExchangeJurisdiction;
import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LoginException;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginInteractiveDesktopResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginInteractiveResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginNonInteractiveResponse;

import org.junit.jupiter.api.Test;

/**
 * Login answers read as the Betfair documentation describes them.
 */
class LoginResponsesTest {

    @Test
    void interactiveSuccessHasTokenAndNoError() {
        NGLoginInteractiveResponse r = read("{'token':'T','product':'K','status':'SUCCESS','error':''}",
                NGLoginInteractiveResponse.class);

        assertEquals(NGLoginStatus.SUCCESS, r.getStatus());
        assertEquals("T", r.getToken());
        assertEquals("K", r.getProduct());
        assertNull(r.getError());
        assertNull(r.getLastLoginDate());
    }

    @Test
    void interactiveLimitedAccessHasTokenAndReason() {
        NGLoginInteractiveResponse r = read("{'token':'T','product':'K','status':'LIMITED_ACCESS',"
                + "'error':'SUSPENDED','lastLoginDate':'01/02/2026 10:20:30'}", NGLoginInteractiveResponse.class);

        assertEquals("T", r.getToken());
        assertEquals(NGLoginError.SUSPENDED, r.getError());
        assertEquals("01/02/2026 10:20:30", r.getLastLoginDate());
    }

    @Test
    void interactiveRestrictedHasNoToken() {
        NGLoginInteractiveResponse r = read("{'token':'','product':'K','status':'LOGIN_RESTRICTED',"
                + "'error':'STRONG_AUTH_CODE_REQUIRED'}", NGLoginInteractiveResponse.class);

        assertEquals("", r.getToken());
        assertEquals(NGLoginError.STRONG_AUTH_CODE_REQUIRED, r.getError());
    }

    @Test
    void nonInteractiveSuccessHasTokenAndNoError() {
        NGLoginNonInteractiveResponse r = read("{'sessionToken':'T','loginStatus':'SUCCESS'}",
                NGLoginNonInteractiveResponse.class);

        assertEquals("T", r.getSessionToken());
        assertEquals("SUCCESS", r.getLoginStatus());
    }

    @Test
    void nonInteractiveFailureGivesTheReasonAsError() {
        NGLoginNonInteractiveResponse r = read("{'loginStatus':'INVALID_USERNAME_OR_PASSWORD'}",
                NGLoginNonInteractiveResponse.class);

        assertNull(r.getSessionToken());
        assertEquals("INVALID_USERNAME_OR_PASSWORD", r.getLoginStatus());
    }

    @Test
    void desktopFormWithTokenGivesAClient() throws LoginException {
        BetfairAPINGClient client = BetfairAPINGClient.loginInteractiveDesktop(ExchangeJurisdiction.INTERNATIONAL, "K",
                "ssoid=Zx8i%2B4o%3D&lastLoginDate=01%2F02%2F2026+10%3A20%3A30&other=x");
        NGLoginInteractiveDesktopResponse login = (NGLoginInteractiveDesktopResponse) client.getLoginResponse();

        assertEquals("Zx8i+4o=", client.getSessionToken());
        assertEquals("Zx8i+4o=", login.getSsoid());
        assertNull(login.getErrorCode());
        assertEquals("01/02/2026 10:20:30", login.getLastLoginDate());
    }

    @Test
    void desktopFormWithErrorIsRefused() {
        LoginException e = assertThrows(LoginException.class, () -> BetfairAPINGClient.loginInteractiveDesktop(
                ExchangeJurisdiction.INTERNATIONAL, "K", "errorCode=INVALID_USERNAME_OR_PASSWORD"));

        NGLoginInteractiveDesktopResponse login = (NGLoginInteractiveDesktopResponse) e.getResponse();
        assertNull(login.getSsoid());
        assertEquals(NGLoginError.INVALID_USERNAME_OR_PASSWORD, login.getErrorCode());
        // The exception tells the reason, and never a token
        assertEquals("LoginException{message=Interactive desktop login has failed, "
                + "response=NGLoginInteractiveDesktopResponse{errorCode=INVALID_USERNAME_OR_PASSWORD}}", e.toString());
    }

    @Test
    void desktopLoginUrlEncodesItsParameters() {
        assertEquals("https://identitysso.betfair.com.au/view/login?product=K&url=https%3A%2F%2Fwww.betfair.com.au",
                ExchangeJurisdiction.AUSTRALIAN.getInteractiveDesktopLoginUrl("K",
                        ExchangeJurisdiction.AUSTRALIAN.getInteractiveDesktopLoginRedirectEndPoint()));
    }
}
