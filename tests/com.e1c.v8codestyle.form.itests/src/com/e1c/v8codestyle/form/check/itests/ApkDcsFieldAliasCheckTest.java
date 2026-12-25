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
package com.e1c.v8codestyle.form.check.itests;

import static org.junit.Assert.assertEquals;

import java.util.Set;

import org.junit.Test;

import com._1c.g5.v8.dt.core.platform.IDtProject;
import com.e1c.g5.v8.dt.testing.check.CheckTestBase;
import com.e1c.v8codestyle.form.check.ApkDcsFieldAliasCheck;

/**
 * Tests for {@link ApkDcsFieldAliasCheck}.
 */
public class ApkDcsFieldAliasCheckTest
    extends CheckTestBase
{
    private static final String CHECK_ID = ApkDcsFieldAliasCheck.CHECK_ID;
    private static final String TEMPLATE = "Report.TestReport.Template.MainDataCompositionSchema.Template"; //$NON-NLS-1$

    @Test
    public void testDcsQueryAlias() throws Exception
    {
        IDtProject project = openProjectAndWaitForValidationFinish("ReportVariantName"); //$NON-NLS-1$
        long id = getTopObjectIdByFqn(TEMPLATE, project);
        var markers = getMarkersByCheckIds(Set.of(CHECK_ID), null, project,
            markerManager.getMarkers(project.getWorkspaceProject(), id));
        assertEquals(1, markers.size());
    }
}
