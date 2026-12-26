// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Why a login failed, or why an interactive login with {@link NGLoginStatus#LIMITED_ACCESS} has
 * limited access.
 * <p>
 * Betfair lists the same codes for the interactive and the non-interactive login; some apply only
 * to some jurisdictions.
 *
 * @since 6.0.8
 */
public enum NGLoginError {
    /**
     * The username or the password is invalid.
     */
    INVALID_USERNAME_OR_PASSWORD,
    @SuppressWarnings("doclint:missing")
    INVALID_PIN,
    @SuppressWarnings("doclint:missing")
    INVALID_PIN_LOGIN_REQUEST,
    @SuppressWarnings("doclint:missing")
    PIN_DELETED_ON_FAILED_COUNT_EXCEEDED,
    @SuppressWarnings("doclint:missing")
    UNRECOGNIZED_DEVICE,
    /**
     * The account has just been locked.
     */
    ACCOUNT_NOW_LOCKED,
    /**
     * The account is already locked.
     */
    ACCOUNT_ALREADY_LOCKED,
    /**
     * Authentication is pending.
     */
    PENDING_AUTH,
    /**
     * The Telbet terms and conditions were rejected.
     */
    TELBET_TERMS_CONDITIONS_NA,
    /**
     * Duplicate cards.
     */
    DUPLICATE_CARDS,
    /**
     * The wrong security answer was entered three times.
     */
    SECURITY_QUESTION_WRONG_3X,
    /**
     * The account is suspended by KYC checks.
     */
    KYC_SUSPEND,
    /**
     * The account is suspended.
     */
    SUSPENDED,
    /**
     * The account is closed.
     */
    CLOSED,
    /**
     * The account is self-excluded.
     */
    SELF_EXCLUDED,
    @SuppressWarnings("doclint:missing")
    INVALID_CONNECTIVITY_TO_REGULATOR,
    @SuppressWarnings("doclint:missing")
    NOT_AUTHORIZED_BY_REGULATOR,
    /**
     * The Danish regulator cannot be reached.
     */
    INVALID_CONNECTIVITY_TO_REGULATOR_DK,
    /**
     * The user is not authorised in Denmark under the regulator's policies.
     */
    NOT_AUTHORIZED_BY_REGULATOR_DK,
    /**
     * The Italian regulator cannot be reached.
     */
    INVALID_CONNECTIVITY_TO_REGULATOR_IT,
    /**
     * The user is not authorised in Italy under the regulator's policies.
     */
    NOT_AUTHORIZED_BY_REGULATOR_IT,
    /**
     * The account is restricted because of security concerns.
     */
    SECURITY_RESTRICTED_LOCATION,
    /**
     * The account is used from a location where betting is restricted.
     */
    BETTING_RESTRICTED_LOCATION,
    /**
     * A Trading Master account.
     */
    TRADING_MASTER,
    /**
     * A suspended Trading Master account.
     */
    TRADING_MASTER_SUSPENDED,
    /**
     * An Agent Client Master account.
     */
    AGENT_CLIENT_MASTER,
    /**
     * A suspended Agent Client Master account.
     */
    AGENT_CLIENT_MASTER_SUSPENDED,
    /**
     * Danish authorisation is required.
     */
    DANISH_AUTHORIZATION_REQUIRED,
    /**
     * Spain migration is required.
     */
    SPAIN_MIGRATION_REQUIRED,
    @SuppressWarnings("doclint:missing")
    ITALY_MIGRATION_REQUIRED,
    /**
     * The latest Spanish terms and conditions must be accepted on the website.
     */
    SPANISH_TERMS_ACCEPTANCE_REQUIRED,
    /**
     * The latest Italian contract must be accepted on the website.
     */
    ITALIAN_CONTRACT_ACCEPTANCE_REQUIRED,
    /**
     * A certificate is required, or the certificate could not be authenticated.
     */
    CERT_AUTH_REQUIRED,
    /**
     * A password change is required.
     */
    CHANGE_PASSWORD_REQUIRED,
    /**
     * A personal message is required for the user.
     */
    PERSONAL_MESSAGE_REQUIRED,
    /**
     * The latest international terms and conditions must be accepted before logging in.
     */
    INTERNATIONAL_TERMS_ACCEPTANCE_REQUIRED,
    /**
     * The account has not opted in to log in with an email address.
     */
    EMAIL_LOGIN_NOT_ALLOWED,
    /**
     * More than one account has the same credential.
     */
    MULTIPLE_USERS_WITH_SAME_CREDENTIAL,
    /**
     * The account must go through password recovery to be reactivated.
     */
    ACCOUNT_PENDING_PASSWORD_CHANGE,
    /**
     * Too many successful logins per minute. Logins are banned for 20 minutes.
     */
    TEMPORARY_BAN_TOO_MANY_REQUESTS,
    /**
     * The new conditions must be accepted on the website.
     */
    ITALIAN_PROFILING_ACCEPTANCE_REQUIRED,
    @SuppressWarnings("doclint:missing")
    NOT_AUTHORIZED_FOR_DOMAIN_ES,
    @SuppressWarnings("doclint:missing")
    NOT_AUTHORIZED_FOR_DOMAIN_IT,
    @SuppressWarnings("doclint:missing")
    NOT_AUTHORIZED_FOR_DOMAIN_COM,
    @SuppressWarnings("doclint:missing")
    AUTHORIZED_ONLY_FOR_DOMAIN_ES,
    /**
     * A login to the Betfair Romania domain with an account that is not a .ro account.
     */
    AUTHORIZED_ONLY_FOR_DOMAIN_RO,
    /**
     * A login to the Betfair Sweden domain with an account that is not a .se account.
     */
    AUTHORIZED_ONLY_FOR_DOMAIN_SE,
    /**
     * The Swedish national identifier must be provided on betfair.se.
     */
    SWEDEN_NATIONAL_IDENTIFIER_REQUIRED,
    /**
     * The Swedish BankID must be provided on betfair.se.
     */
    SWEDEN_BANK_ID_VERIFICATION_REQUIRED,
    /**
     * Missing information must be provided on the website.
     */
    ACTIONS_REQUIRED,
    /**
     * The data of the request is invalid: check that it, the required headers included, is in the
     * correct format.
     */
    INPUT_VALIDATION_ERROR,
    /**
     * Brazil only: the account must be migrated on the website.
     */
    MIGRATION_REQUIRED,
    /**
     * Brazil only: the new terms and conditions must be accepted on the website.
     */
    TERMS_AND_CONDITIONS,
    /**
     * The contact details must be verified on the Betfair website. Betfair may ask to verify them
     * again every 12 months.
     */
    CONTACT_VERIFICATION_REQUIRED,
    /**
     * Brazil only: the last successful login with multi-factor authentication was more than 7 days
     * ago.
     */
    MULTI_FACTOR_AUTHENTICATION_REQUIRED,
    /**
     * Brazil only: the account must be migrated to the domain it is authorised for.
     */
    AUTHORIZED_ONLY_FOR_DOMAIN,
    /**
     * A 2-Step Authentication code is required: append it to the password.
     */
    STRONG_AUTH_CODE_REQUIRED,
    /**
     * The login requires a 2-Step Authentication code, and the code given was already used or is
     * incorrect.
     */
    STRONG_CODE_FAIL,
    @SuppressWarnings("doclint:missing")
    FORBIDDEN,
    @SuppressWarnings("doclint:missing")
    NO_SESSION,
    @SuppressWarnings("doclint:missing")
    INVALID_PASSWORD;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     */
    public static NGLoginError safeValueOf(String s) {
        return SafeEnum.valueOf(NGLoginError.class, s);
    }
}
