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
package com.e1c.v8codestyle.md.scheduledjob.check.itests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.util.Set;

import org.junit.Test;

import com._1c.g5.v8.bm.core.IBmObject;
import com.e1c.g5.v8.dt.testing.check.SingleProjectReadOnlyCheckTestBase;
import com.e1c.v8codestyle.md.scheduledjob.check.ScheduledJobStartCallCheck;

/**
 * Tests for {@link ScheduledJobStartCallCheck}.
 */
public class ScheduledJobStartCallCheckTest
    extends SingleProjectReadOnlyCheckTestBase
{
    private static final String CHECK_ID = ScheduledJobStartCallCheck.CHECK_ID;

    @Override
    protected String getTestConfigurationName()
    {
        return "ScheduledJobs"; //$NON-NLS-1$
    }

    @Test
    public void testStartCall()
    {
        assertCount("ScheduledJob.StartCallValid", 0); //$NON-NLS-1$
        assertCount("ScheduledJob.StartCallMissing", 1); //$NON-NLS-1$
        assertCount("ScheduledJob.StartCallNoArgument", 1); //$NON-NLS-1$
    }

    private void assertCount(String fqn, int expected)
    {
        IBmObject job = getTopObjectByFqn(fqn, getProject());
        assertNotNull(job);
        assertEquals(expected, getMarkersByCheckIds(Set.of(CHECK_ID), job, getProject()).size());
    }
}
