/*******************************************************************************
 * Copyright (C) 2026, malikov-pro and others.
 *
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *     malikov-pro - initial API and implementation
 *******************************************************************************/
package com.e1c.v8codestyle.bsl.check.itests;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.e1c.v8codestyle.bsl.check.ApkLogEventLocalizationCheck;

/**
 * Tests for {@link ApkLogEventLocalizationCheck}.
 */
public class ApkLogEventLocalizationCheckTest
    extends AbstractSingleModuleTestBase
{
    private static final String RESOURCE_VIOLATIONS = FOLDER_RESOURCE + "apk-00310-log-event-localization.bsl"; //$NON-NLS-1$
    private static final String RESOURCE_CLEAN = FOLDER_RESOURCE + "apk-00310-log-event-localization-clean.bsl"; //$NON-NLS-1$

    public ApkLogEventLocalizationCheckTest()
    {
        super(ApkLogEventLocalizationCheck.class);
    }

    @Test
    public void testViolationsReported() throws Exception
    {
        updateModule(RESOURCE_VIOLATIONS);
        // Bad call: event not localized + dot space + comment not localized (3),
        // third call: event not localized (1), fourth call: comment not localized (1).
        assertEquals(5, getModuleMarkers().size());
    }

    @Test
    public void testCleanModuleHasNoIssues() throws Exception
    {
        updateModule(RESOURCE_CLEAN);
        assertEquals(0, getModuleMarkers().size());
    }
}
