/**
 * The MIT License (MIT)
 * <p>
 * Copyright (c) 2027 the original author or authors.
 * <p>
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 * <p>
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 * <p>
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package com.bernardomg.framework.audit.springframework;

import java.util.Objects;
import java.util.Optional;

import org.springframework.data.domain.AuditorAware;
import org.springframework.security.authentication.AuthenticationTrustResolver;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * Resolves the current auditor from a Spring Security principal.
 */
public final class SpringSecurityAuditorAware implements AuditorAware<Long> {

    private final AuthenticationTrustResolver trustResolver;

    public SpringSecurityAuditorAware(final AuthenticationTrustResolver trustResolv) {
        super();

        trustResolver = Objects.requireNonNull(trustResolv);
    }

    @Override
    public final Optional<Long> getCurrentAuditor() {
        final Authentication authentication;
        final Optional<Long> id;

        authentication = SecurityContextHolder.getContext()
            .getAuthentication();

        if ((trustResolver.isAuthenticated(authentication))
                && (authentication instanceof UsernamePasswordAuthenticationToken)
                && (authentication.getPrincipal() instanceof final AuditablePrincipal principal)) {
            id = Optional.ofNullable(principal.getId());
        } else {
            id = Optional.empty();
        }

        return id;
    }

}
