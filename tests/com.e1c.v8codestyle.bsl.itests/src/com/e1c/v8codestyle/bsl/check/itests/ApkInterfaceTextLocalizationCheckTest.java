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

import com.e1c.v8codestyle.bsl.check.ApkInterfaceTextLocalizationCheck;

/**
 * Tests for {@link ApkInterfaceTextLocalizationCheck}.
 */
public class ApkInterfaceTextLocalizationCheckTest
    extends AbstractSingleModuleTestBase
{
    private static final String RESOURCE_VIOLATIONS = FOLDER_RESOURCE + "apk-00487-interface-text-localization.bsl"; //$NON-NLS-1$
    private static final String RESOURCE_CLEAN = FOLDER_RESOURCE + "apk-00487-interface-text-localization-clean.bsl"; //$NON-NLS-1$

    public ApkInterfaceTextLocalizationCheckTest()
    {
        super(ApkInterfaceTextLocalizationCheck.class);
    }

    @Test
    public void testViolationsReported() throws Exception
    {
        updateModule(RESOURCE_VIOLATIONS);
        assertEquals(2, getModuleMarkers().size());
    }

    @Test
    public void testCleanModuleHasNoIssues() throws Exception
    {
        updateModule(RESOURCE_CLEAN);
        assertEquals(0, getModuleMarkers().size());
    }
}
