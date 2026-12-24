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

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com._1c.g5.v8.bm.core.IBmObject;
import com._1c.g5.v8.dt.form.model.Form;
import com._1c.g5.v8.dt.form.model.FormField;
import com._1c.g5.v8.dt.form.model.FormGroup;
import com._1c.g5.v8.dt.form.model.FormItem;
import com._1c.g5.v8.dt.form.model.Table;
import com.e1c.g5.v8.dt.testing.check.SingleProjectReadOnlyCheckTestBase;
import com.e1c.v8codestyle.form.check.WrongDataPathForFormElementsCheck;

/**
 * Tests for {@link WrongDataPathForFormElementsCheck}.
 */
public class WrongDataPathForFormElementsCheckTest
    extends SingleProjectReadOnlyCheckTestBase
{
    private static final String CHECK_ID = "wrong-data-path-for-form-elements"; //$NON-NLS-1$
    private static final String PROJECT_NAME = "WrongDataPathForFormElements"; //$NON-NLS-1$
    private static final String FQN_BROKEN = "CommonForm.BrokenForm.Form"; //$NON-NLS-1$
    private static final String FQN_CLEAN = "CommonForm.CleanForm.Form"; //$NON-NLS-1$

    @Override
    protected String getTestConfigurationName()
    {
        return PROJECT_NAME;
    }

    /** A field without a data path is reported. */
    @Test
    public void testFieldWithoutDataPath()
    {
        Form form = getForm(FQN_BROKEN);
        FormField field = (FormField)find(form, "ПолеБезПути"); //$NON-NLS-1$
        assertNotNull(getFirstMarker(CHECK_ID, field, getProject()));
    }

    /** A field nested in a group without a data path is reported. */
    @Test
    public void testNestedFieldWithoutDataPath()
    {
        Form form = getForm(FQN_BROKEN);
        FormField field = (FormField)find(form, "ПолеВГруппе"); //$NON-NLS-1$
        assertNotNull(getFirstMarker(CHECK_ID, field, getProject()));
    }

    /** A table without a data path is reported. */
    @Test
    public void testTableWithoutDataPath()
    {
        Form form = getForm(FQN_BROKEN);
        Table table = (Table)find(form, "ТаблицаБезПути"); //$NON-NLS-1$
        assertNotNull(getFirstMarker(CHECK_ID, table, getProject()));
    }

    /** A valid path is not reported. */
    @Test
    public void testValidPathNotReported()
    {
        Form form = getForm(FQN_BROKEN);
        FormField field = (FormField)find(form, "ПолеСВалиднымПутем"); //$NON-NLS-1$
        assertNull(getFirstMarker(CHECK_ID, field, getProject()));
    }

    /** An unresolved path is the built-in form-data-path check's responsibility, not ours. */
    @Test
    public void testUnresolvedPathNotReported()
    {
        Form form = getForm(FQN_BROKEN);
        FormField field = (FormField)find(form, "ПолеСНеразрешимымПутем"); //$NON-NLS-1$
        assertNull(getFirstMarker(CHECK_ID, field, getProject()));
    }

    /** A command button has no data path by design and is not reported. */
    @Test
    public void testButtonWithoutDataPathNotReported()
    {
        Form form = getForm(FQN_BROKEN);
        FormItem button = find(form, "КнопкаБезПути"); //$NON-NLS-1$
        assertNotNull(button);
        assertNull(getFirstMarker(CHECK_ID, button, getProject()));
    }

    /** A form with only valid paths (and a command button) has no markers of this check. */
    @Test
    public void testCleanFormHasNoMarkers()
    {
        Form form = getForm(FQN_CLEAN);
        for (FormItem item : form.getItems())
        {
            assertNull(getFirstMarker(CHECK_ID, item, getProject()));
        }
    }

    private Form getForm(String fqn)
    {
        IBmObject object = getTopObjectByFqn(fqn, getProject());
        assertTrue(object instanceof Form);
        return (Form)object;
    }

    private static FormItem find(Form form, String name)
    {
        FormItem item = findIn(form.getItems(), name);
        return item;
    }

    private static FormItem findIn(Iterable<FormItem> items, String name)
    {
        for (FormItem item : items)
        {
            if (name.equals(item.getName()))
            {
                return item;
            }
            if (item instanceof FormGroup group)
            {
                FormItem nested = findIn(group.getItems(), name);
                if (nested != null)
                {
                    return nested;
                }
            }
        }
        return null;
    }
}
