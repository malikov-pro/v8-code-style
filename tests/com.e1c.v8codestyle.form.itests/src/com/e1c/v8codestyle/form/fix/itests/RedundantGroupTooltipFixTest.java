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
package com.e1c.v8codestyle.form.fix.itests;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.eclipse.core.runtime.IProgressMonitor;
import org.junit.Test;

import com._1c.g5.v8.bm.core.IBmTransaction;
import com._1c.g5.v8.bm.integration.AbstractBmTask;
import com._1c.g5.v8.dt.core.platform.IDtProject;
import com._1c.g5.v8.dt.form.model.Form;
import com._1c.g5.v8.dt.form.model.FormFactory;
import com._1c.g5.v8.dt.form.model.FormGroup;
import com._1c.g5.v8.dt.form.model.ManagedFormGroupType;
import com._1c.g5.v8.dt.validation.marker.Marker;
import com.e1c.v8codestyle.form.fix.RedundantGroupTooltipFix;

/**
 * Tests for {@link RedundantGroupTooltipFix}.
 */
public class RedundantGroupTooltipFixTest
    extends FormFixTestBase
{
    private static final String CHECK_ID = "apk-00136-redundant-group-tooltip"; //$NON-NLS-1$
    private static final String PROJECT_NAME = "FormFrenchQuotes"; //$NON-NLS-1$
    private static final String FQN_FORM = "CommonForm.FrenchQuotesForm.Form"; //$NON-NLS-1$

    public RedundantGroupTooltipFixTest()
    {
        super(Messages.RedundantGroupTooltipFix_description);
    }

    @Test
    public void testApplyFix() throws Exception
    {
        IDtProject project = openProjectAndWaitForValidationFinish(PROJECT_NAME);
        assertNotNull(project);
        long id = getTopObjectIdByFqn(FQN_FORM, project);
        bmModelManager.getModel(project).execute(new AbstractBmTask<Void>("Create group with redundant tooltip") //$NON-NLS-1$
        {
            @Override
            public Void execute(IBmTransaction transaction, IProgressMonitor monitor)
            {
                Form form = (Form)transaction.getObjectById(id);
                FormGroup group = FormFactory.eINSTANCE.createFormGroup();
                group.setName("ГруппаТовары"); //$NON-NLS-1$
                group.setType(ManagedFormGroupType.USUAL_GROUP);
                group.getToolTip().put("ru", "Товары!"); //$NON-NLS-1$ //$NON-NLS-2$
                form.getItems().add(group);
                return null;
            }
        });
        waitForDD(project);

        Form form = (Form)getTopObjectByFqn(FQN_FORM, project);
        FormGroup group = (FormGroup)form.getItems().stream()
            .filter(item -> "ГруппаТовары".equals(item.getName())).findFirst().orElseThrow(); //$NON-NLS-1$
        Marker marker = getFirstMarker(CHECK_ID, group, project);
        assertNotNull(marker);

        applyFix(marker, project);
        waitForDD(project);

        form = (Form)getTopObjectByFqn(FQN_FORM, project);
        group = (FormGroup)form.getItems().stream()
            .filter(item -> "ГруппаТовары".equals(item.getName())).findFirst().orElseThrow(); //$NON-NLS-1$
        assertTrue(group.getToolTip().isEmpty());
        assertFalse(group.getToolTip().containsKey("ru")); //$NON-NLS-1$
    }
}
